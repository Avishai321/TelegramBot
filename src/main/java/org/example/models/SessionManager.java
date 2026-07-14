package org.example.models;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SessionManager {
    private final Map<Long, UserSession> sessions = new ConcurrentHashMap<>();

    public UserSession getUserSession(long chatId) {
        return sessions.computeIfAbsent(chatId, UserSession::new);
    }
}
