package org.example.handlers;

import org.telegram.telegrambots.meta.api.objects.Update;

public interface UpdateMatcher {
    String value();
    boolean matches(Update update);
}
