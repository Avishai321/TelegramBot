package org.example.handlers.states;

import org.example.core.MessageSender;
import org.example.models.UserSession;
import org.example.models.UserState;
import org.telegram.telegrambots.meta.api.objects.Update;

public class IdStateHandler implements StateHandler {
    @Override
    public UserState getStateSignature() {
        return UserState.WAITING_FOR_ID;
    }

    @Override
    public void handle(Update update, UserSession userSession, MessageSender messageSender) {
        String id = update.getMessage().getText();
        userSession.setId(id);
        userSession.setCurrentState(userSession.getCurrentState().next());
        messageSender.sendMessage(userSession.getChatId(), "You have registered successfully, enjoy!");
    }
}
