package org.example.core;

import org.telegram.telegrambots.meta.api.objects.Update;
import org.example.handlers.Handler;

import java.util.ArrayList;
import java.util.List;

public class UpdateRouter {
    private final List<Handler> handlers;

    public UpdateRouter() {
        this.handlers = new ArrayList<>();
    }

    public void registerHandler(Handler handler) {
        this.handlers.add(handler);
    }

    public void route(Update update) {
        for (Handler handler : this.handlers) {
            if (handler.canHandle(update)) {
                handler.handle(update);
                return;
            }
        }
    }
}
