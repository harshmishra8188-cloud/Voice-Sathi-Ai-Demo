FROM python:3.12-alpine

WORKDIR /app

COPY web/ ./web/

ENV PORT=3000
EXPOSE 3000

CMD ["python3", "web/server.py"]
