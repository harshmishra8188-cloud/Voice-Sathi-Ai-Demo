#!/usr/bin/env python3
"""
Voice Sathi AI — Lightweight Web Server (port 3000)
Serves the interactive Voice Sathi AI prototype with zero external dependencies
and starts cleanly without any .env file or API keys.
"""

from http.server import SimpleHTTPRequestHandler, ThreadingHTTPServer
import json
import os
import pathlib
import urllib.error
import urllib.request

PORT = int(os.environ.get("PORT", "3000") or "3000")
WEB_DIR = pathlib.Path(__file__).resolve().parent


def is_valid_gemini_key(value: str) -> bool:
    cleaned = (value or "").strip()
    if not cleaned:
        return False
    placeholders = {"my_gemini_api_key", "your_gemini_api_key_here", "changeme"}
    return cleaned.lower() not in placeholders


class VoiceSathiHandler(SimpleHTTPRequestHandler):
    def __init__(self, *args, **kwargs):
        super().__init__(*args, directory=str(WEB_DIR), **kwargs)

    def end_headers(self):
        self.send_header("Cache-Control", "no-store")
        super().end_headers()

    def _send_json(self, status: int, payload: dict):
        body = json.dumps(payload).encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def do_GET(self):
        if self.path == "/api/status":
            api_key = os.environ.get("GEMINI_API_KEY", "")
            key_set = is_valid_gemini_key(api_key)
            self._send_json(
                200,
                {
                    "app": "Voice Sathi AI",
                    "status": "running",
                    "port": PORT,
                    "geminiKeySet": key_set,
                    "message": (
                        "Cloud AI enabled"
                        if key_set
                        else "GEMINI_API_KEY key not set — running built-in offline scheme, form & privacy engine."
                    ),
                },
            )
            return

        if self.path in ("/", ""):
            self.path = "/index.html"
        super().do_GET()

    def do_POST(self):
        if self.path != "/api/ai-assist":
            self._send_json(404, {"error": "Not found"})
            return

        length = int(self.headers.get("Content-Length", "0") or "0")
        raw_body = self.rfile.read(length) if length > 0 else b"{}"
        try:
            data = json.loads(raw_body.decode("utf-8"))
        except json.JSONDecodeError:
            self._send_json(400, {"error": "Invalid JSON"})
            return

        prompt = (data.get("prompt") or "").strip()
        language = (data.get("language") or "English").strip()
        api_key = os.environ.get("GEMINI_API_KEY", "")

        if not is_valid_gemini_key(api_key):
            self._send_json(
                200,
                {
                    "keySet": False,
                    "status": "key_not_set",
                    "message": "GEMINI_API_KEY key not set. Using built-in offline multilingual scheme & form assistant.",
                },
            )
            return

        try:
            url = (
                "https://generativelanguage.googleapis.com/v1beta/models/"
                f"gemini-2.0-flash:generateContent?key={api_key}"
            )
            system_prompt = (
                f"You are Voice Sathi AI, an accessible Indian citizen helper. "
                f"Answer clearly and concisely in {language} for farmers, students, seniors, or citizens: {prompt}"
            )
            req_payload = json.dumps(
                {"contents": [{"parts": [{"text": system_prompt}]}]}
            ).encode("utf-8")
            req = urllib.request.Request(
                url,
                data=req_payload,
                headers={"Content-Type": "application/json"},
                method="POST",
            )
            with urllib.request.urlopen(req, timeout=12) as resp:
                result = json.loads(resp.read().decode("utf-8"))
                reply = (
                    result.get("candidates", [{}])[0]
                    .get("content", {})
                    .get("parts", [{}])[0]
                    .get("text", "")
                )
                self._send_json(200, {"keySet": True, "reply": reply})
        except (urllib.error.URLError, TimeoutError, KeyError, IndexError) as exc:
            self._send_json(
                200,
                {
                    "keySet": True,
                    "status": "fallback",
                    "message": f"Cloud AI unavailable ({exc}); using built-in offline assistant.",
                },
            )


def run():
    server = ThreadingHTTPServer(("0.0.0.0", PORT), VoiceSathiHandler)
    print(f"Voice Sathi AI web prototype running at http://0.0.0.0:{PORT}")
    server.serve_forever()


if __name__ == "__main__":
    run()
