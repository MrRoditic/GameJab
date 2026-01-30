package com.gamejab.chat;

import java.util.List;

public interface ChatProvider {
  String reply(List<ChatMessage> history, String userMessage) throws Exception;
}


