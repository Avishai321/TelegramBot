package org.example.handlers;

import org.example.core.MessageSender;
import org.example.models.SessionManager;
import org.telegram.telegrambots.meta.api.objects.Update;

public abstract class Handler {
    protected final SessionManager sessionManager;
    protected final MessageSender messageSender;

    public Handler(SessionManager sessionManager, MessageSender messageSender) {
        this.sessionManager = sessionManager;
        this.messageSender = messageSender;
    }

    public abstract boolean canHandle(Update update);
    public abstract void handle(Update update);
    protected abstract long getChatId(Update update);
}
