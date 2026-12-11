package org.nekodancer.command.commands.admin;

// Imports
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import org.psframework.utils.PSJson;
import org.nekodancer.GamePlayer;
import org.nekodancer.GameServer;
import org.nekodancer.command.Command;
import org.nekodancer.command.CommandHandler;
import org.nekodancer.database.data.MusicData;
import org.nekodancer.utils.Utils;

@Command(name = "request", usage = "[youtubeVideoId]", description = "Requests a song to be added to the server.", permission = Command.CommandPermission.ADMINISTRATOR, requiredArgs = 1)
@SuppressWarnings("unused")
public final class Request implements CommandHandler {
    private final HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();

    @Override
    public void execute(GamePlayer player, GameServer server, List<String> args) {
        String ytId = Utils.getYoutubeID(args.getFirst());
        if (ytId == null) {
            CommandHandler.sendServerMessage(player, "Error 1000: The music url is invalid.");
            return;
        }

        try {
            URI apiUri = URI.create("https://www.googleapis.com/youtube/v3/videos?id=" + ytId + "&key=" + server.getConfig().getGameConfig().getYoutubeApiKey() + "&part=snippet,contentDetails");
            HttpRequest request = HttpRequest.newBuilder(apiUri).timeout(Duration.ofSeconds(5)).GET().build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (response.statusCode() != 200) {
                CommandHandler.sendServerMessage(player, "Error 1001: The server's YouTube api key is not working.");
                return;
            }

            JsonNode jsonResponse = PSJson.read(response.body());
            JsonNode items = jsonResponse.path("items");
            if (!items.isArray() || items.isEmpty()) {
                CommandHandler.sendServerMessage(player, "Error 1002: The YouTube video is not found.");
                return;
            }

            JsonNode videoInfo = items.get(0);
            JsonNode snippet = videoInfo.path("snippet");
            JsonNode contentDetails = videoInfo.path("contentDetails");
            JsonNode status = videoInfo.path("status");
            JsonNode statistics = videoInfo.path("statistics");
            if (status.path("privacyStatus").asText().equals("private")) {
                CommandHandler.sendServerMessage(player, "Error 1003: The video is classified as private. You cannot play this video.");
                return;
            }

            String durationStr = contentDetails.path("duration").asText();
            String title = snippet.path("title").asText();
            if (durationStr.isEmpty() || title.isEmpty())
                return;

            Duration duration = Duration.parse(durationStr);
            long seconds = duration.getSeconds();

            MusicData musicInfo = server.getDatabase().getMusicDataById(ytId);
            if (musicInfo != null) {
                CommandHandler.sendServerMessage(player, "Error 1004: The music already exist.");
                return;
            }

            server.getDatabase().saveMusicData(new MusicData(server.getNextDatabaseCounterId("lastMusicId"), ytId, "https://youtube.com/watch?v=" + ytId, title, seconds, player.getPlayerName(), ""));
            CommandHandler.sendServerMessage(player, String.format("The music with youtube id [%s] was added to the database successfully.", ytId));
        } catch (IOException e) {
            CommandHandler.sendServerMessage(player, e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            CommandHandler.sendServerMessage(player, e.getMessage());
        }
    }
}

/// TODO: PARSE THE payload data here.