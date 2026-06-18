package org.example.handlers.commands;

import org.example.core.MessageSender;
import org.example.models.UserSession;
import org.telegram.telegrambots.meta.api.objects.Update;

public interface CommandHandler {
    String getCommandSignature();
    void handle(Update update, UserSession userSession, MessageSender messageSender);
}
