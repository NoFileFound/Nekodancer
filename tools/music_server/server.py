
import http.server

class MP3Handler(http.server.SimpleHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def end_headers(self):
        self.send_header("Cache-Control", "no-store, no-cache, must-revalidate")
        self.send_header("Pragma", "no-cache")
        self.send_header("Expires", "0")
        super().end_headers()

    def send_head(self):
        if "If-Modified-Since" in self.headers:
            del self.headers["If-Modified-Since"]

        if "If-None-Match" in self.headers:
            del self.headers["If-None-Match"]

        return super().send_head()


server = http.server.ThreadingHTTPServer(
    ("0.0.0.0", 8080),
    MP3Handler
)

print("HTTP/1.1 server running on port 8080")
server.serve_forever()
