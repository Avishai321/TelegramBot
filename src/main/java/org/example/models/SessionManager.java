package org.example.models;

import java.util.HashMap;
import java.util.Map;

public class SessionManager {
    private final Map<String, UserSession> sessions = new HashMap<>();

    public UserSession getUserSession(String chatId) {
        return sessions.computeIfAbsent(chatId, UserSession::new);
    }
}
