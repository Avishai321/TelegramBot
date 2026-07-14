package org.example.handlers.commands;

import org.example.handlers.UpdateMatcher;
import org.telegram.telegrambots.meta.api.objects.Update;

public enum BotCommands implements UpdateMatcher {
    START("/start"),
    POLL("/poll");

    private final String value;

    BotCommands(String value) {
        this.value = value;
    }

    @Override
    public String value() {
        return this.value;
    }

    public boolean matches(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) return false;

        String text = update.getMessage().getText();
        String commandWord = text.split("\\s+")[0];

        // /start@MyBot -> /start
        if (commandWord.contains("@"))
            commandWord = commandWord.substring(0, commandWord.indexOf("@"));

        return this.value.equals(commandWord);
    }
}
