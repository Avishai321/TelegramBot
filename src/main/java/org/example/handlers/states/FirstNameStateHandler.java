package org.example.handlers.states;

import org.example.core.MessageSender;
import org.example.models.UserSession;
import org.example.models.UserState;
import org.telegram.telegrambots.meta.api.objects.Update;

public class FirstNameStateHandler implements StateHandler {
    @Override
    public UserState getStateSignature() {
        return UserState.WAITING_FOR_FIRST_NAME;
    }

    @Override
    public void handle(Update update, UserSession userSession, MessageSender messageSender) {
        String firstName = update.getMessage().getText();
        userSession.setFirstName(firstName);
        userSession.setCurrentState(userSession.getCurrentState().next());

        messageSender.sendMessage(userSession.getChatId(), "Hello " + firstName + "!\n" +
                "Please enter your id");
    }
}
