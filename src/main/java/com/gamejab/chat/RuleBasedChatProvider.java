package com.gamejab.chat;

import java.util.Locale;
import java.util.Random;

public class RuleBasedChatProvider implements ChatProvider {
  private final Random random = new Random();

  @Override
  public String reply(java.util.List<ChatMessage> history, String userMessage) {
    String msg = (userMessage == null ? "" : userMessage).toLowerCase(Locale.ROOT);

    if (msg.contains("recommend") || msg.contains("suggest") || msg.contains("what should i play") || msg.contains("what to play")) {
      if (msg.contains("rpg") || msg.contains("story")) {
        return "Try: The Witcher 3, Baldur's Gate 3, Elden Ring.";
      }
      if (msg.contains("cozy") || msg.contains("chill") || msg.contains("relax")) {
        return "Chill picks: Stardew Valley, Animal Crossing: New Horizons, Minecraft.";
      }
      if (msg.contains("hard") || msg.contains("challenge")) {
        return "Want pain (the good kind)? Elden Ring, Dark Souls III, Celeste.";
      }
      if (msg.contains("shooter") || msg.contains("fps")) {
        return "FPS energy: Counter-Strike 2, Apex Legends, Overwatch 2.";
      }
      String[] sets = new String[] {
          "Quick picks: Hades, Hollow Knight, Stardew Valley.",
          "Quick picks: Elden Ring, Red Dead Redemption 2, Hades.",
          "Quick picks: The Witcher 3, Minecraft, Celeste."
      };
      return sets[random.nextInt(sets.length)];
    }

    if (msg.contains("rate") || msg.contains("rating")) {
      return "For reviews: 1 = meh, 3 = solid, 5 = legendary.";
    }

    if (msg.contains("help") || msg.contains("how")) {
      return "I can suggest games, explain genres, or help you write a short review. Ask away.";
    }

    return "Got it. Want a recommendation (RPG, FPS, cozy, or hard-mode)?";
  }
}


