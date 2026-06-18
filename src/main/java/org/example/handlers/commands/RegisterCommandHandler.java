package org.example.handlers.commands;

import org.example.core.MessageSender;
import org.example.models.UserSession;
import org.example.models.UserState;
import org.example.utils.BotMessages;
import org.telegram.telegrambots.meta.api.objects.Update;

public class RegisterCommandHandler implements CommandHandler {
    @Override
    public String getCommandSignature() {
        return BotCommands.REGISTER;
    }

    @Override
    public void handle(Update update, UserSession userSession, MessageSender messageSender) {
        if (userSession.registered()) {
            messageSender.sendMessage(userSession.getChatId(), BotMessages.ALREADY_REGISTERED);
            return;
        } else if (userSession.getFirstName() != null) {
            userSession.setCurrentState(UserState.WAITING_FOR_ID);
            messageSender.sendMessage(userSession.getChatId(), BotMessages.ENTER_ID);
            return;
        }

        userSession.setCurrentState(UserState.WAITING_FOR_FIRST_NAME);
        messageSender.sendMessage(userSession.getChatId(), BotMessages.ENTER_NAME);
    }
}
