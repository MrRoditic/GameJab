package com.gamejab.chat;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class OpenAIChatProvider implements ChatProvider {
  private final String apiKey;

  public OpenAIChatProvider(String apiKey) {
    this.apiKey = apiKey;
  }

  @Override
  public String reply(List<ChatMessage> history, String userMessage) throws Exception {
    URL url = new URL("https://api.openai.com/v1/chat/completions");
    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
    conn.setRequestMethod("POST");
    conn.setConnectTimeout(8000);
    conn.setReadTimeout(12000);
    conn.setDoOutput(true);
    conn.setRequestProperty("Content-Type", "application/json");
    conn.setRequestProperty("Authorization", "Bearer " + apiKey);

    String system = "You are a friendly gamer buddy. Keep replies concise (1-3 short sentences). Suggest games from a small catalog. No long essays.";
    String payload = buildPayload(system, history, userMessage);

    try (OutputStream os = conn.getOutputStream()) {
      os.write(payload.getBytes(StandardCharsets.UTF_8));
    }

    int code = conn.getResponseCode();
    BufferedReader br = new BufferedReader(new InputStreamReader(
        code >= 200 && code < 300 ? conn.getInputStream() : conn.getErrorStream(),
        StandardCharsets.UTF_8
    ));
    StringBuilder sb = new StringBuilder();
    String line;
    while ((line = br.readLine()) != null) sb.append(line);
    String body = sb.toString();

    if (code < 200 || code >= 300) {
      throw new IllegalStateException("OpenAI error: " + code + " " + body);
    }

    String extracted = extractAssistantContent(body);
    if (extracted == null || extracted.trim().isEmpty()) return "I blanked. Try again?";
    return extracted.trim();
  }

  private String buildPayload(String system, List<ChatMessage> history, String userMessage) {
    StringBuilder m = new StringBuilder();
    m.append("[");
    m.append("{\"role\":\"system\",\"content\":").append(Json.q(system)).append("}");
    if (history != null) {
      for (ChatMessage msg : history) {
        if (msg == null) continue;
        String role = msg.getRole();
        String content = msg.getContent();
        if (role == null || content == null) continue;
        m.append(",{\"role\":").append(Json.q(role)).append(",\"content\":").append(Json.q(content)).append("}");
      }
    }
    m.append(",{\"role\":\"user\",\"content\":").append(Json.q(userMessage)).append("}");
    m.append("]");

    return "{"
        + "\"model\":\"gpt-4o-mini\","
        + "\"messages\":" + m + ","
        + "\"max_tokens\":120,"
        + "\"temperature\":0.7"
        + "}";
  }

  private String extractAssistantContent(String body) {
    String marker = "\"content\":";
    int idx = body.indexOf(marker);
    if (idx < 0) return null;
    int start = idx + marker.length();
    while (start < body.length() && Character.isWhitespace(body.charAt(start))) start++;
    if (start >= body.length() || body.charAt(start) != '\"') return null;
    start++;
    StringBuilder out = new StringBuilder();
    boolean esc = false;
    for (int i = start; i < body.length(); i++) {
      char c = body.charAt(i);
      if (esc) {
        if (c == 'n') out.append('\n');
        else if (c == 't') out.append('\t');
        else out.append(c);
        esc = false;
      } else if (c == '\\') {
        esc = true;
      } else if (c == '\"') {
        break;
      } else {
        out.append(c);
      }
    }
    return out.toString();
  }
}


