package org.example.handlers.commands;

import org.example.core.MessageSender;
import org.example.models.UserSession;
import org.example.utils.BotMessages;
import org.telegram.telegrambots.meta.api.objects.Update;

public class StartCommandHandler implements CommandHandler {
    @Override
    public String getCommandSignature() {
        return BotCommands.START;
    }

    @Override
    public void handle(Update update, UserSession userSession, MessageSender messageSender) {
        String message;
        if (userSession.registered()) message = "Welcome back " +
                userSession.getFirstName() + ", " + userSession.getId() + "!";
        else message = BotMessages.WELCOME;
        messageSender.sendMessage(userSession.getChatId(), message);
    }
}
