package com.gamejab.chat;

public final class Json {
  private Json() {}

  public static String q(String s) {
    if (s == null) return "null";
    StringBuilder out = new StringBuilder();
    out.append('\"');
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (c == '\"') out.append("\\\"");
      else if (c == '\\') out.append("\\\\");
      else if (c == '\n') out.append("\\n");
      else if (c == '\r') out.append("\\r");
      else if (c == '\t') out.append("\\t");
      else out.append(c);
    }
    out.append('\"');
    return out.toString();
  }

  public static String readJsonStringField(String json, String field) {
    if (json == null || field == null) return null;
    String key = "\"" + field + "\"";
    int k = json.indexOf(key);
    if (k < 0) return null;
    int colon = json.indexOf(':', k + key.length());
    if (colon < 0) return null;
    int i = colon + 1;
    while (i < json.length() && Character.isWhitespace(json.charAt(i))) i++;
    if (i >= json.length() || json.charAt(i) != '\"') return null;
    i++;
    StringBuilder out = new StringBuilder();
    boolean esc = false;
    for (; i < json.length(); i++) {
      char c = json.charAt(i);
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


