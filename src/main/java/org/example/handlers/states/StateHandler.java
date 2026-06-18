package org.example.handlers.states;

import org.example.core.MessageSender;
import org.example.models.UserSession;
import org.example.models.UserState;
import org.telegram.telegrambots.meta.api.objects.Update;

public interface StateHandler {
    UserState getStateSignature();
    void handle(Update update, UserSession userSession, MessageSender messageSender);
}
