package org.example.handlers;

import org.example.core.MessageSender;
import org.example.models.SessionManager;
import org.telegram.telegrambots.meta.api.objects.Update;

public abstract class MessageBasedHandler extends Handler {
    private final UpdateMatcher matcher;

    public MessageBasedHandler(SessionManager sessionManager,
                          MessageSender messageSender,
                          UpdateMatcher matcher) {
        super(sessionManager, messageSender);
        this.matcher = matcher;
    }

    @Override
    public final boolean canHandle(Update update) {
        return matcher.matches(update);
    }

    @Override
    protected long getChatId(Update update) {
        return update.getMessage().getChatId();
    }

    @Override
    public final void handle(Update update) {
        long chatId = getChatId(update);

        executeCommand(update, chatId);
    }

    protected abstract void executeCommand(Update update, long chatId);
}
