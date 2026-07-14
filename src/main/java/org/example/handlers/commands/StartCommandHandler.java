package org.example.handlers.commands;

import org.example.core.MessageSender;
import org.example.handlers.MessageBasedHandler;
import org.example.models.SessionManager;
import org.example.models.UserState;
import org.example.utils.BotMessages;
import org.telegram.telegrambots.meta.api.objects.Update;

public class StartCommandHandler extends MessageBasedHandler {
    public StartCommandHandler(SessionManager sessionManager, MessageSender messageSender) {
        super(sessionManager, messageSender, BotCommands.START);
    }

    @Override
    public void executeCommand(Update update, long chatId) {
        messageSender.sendText(chatId, BotMessages.WELCOME.value);

        sessionManager.getUserSession(chatId).setCurrentState(UserState.FREE);
    }
}
