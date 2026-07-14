package org.example.models;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserSession {
    private final long chatId;
    private UserState currentState = UserState.FREE;

    public UserSession(long chatId) {
        this.chatId = chatId;
    }
}
