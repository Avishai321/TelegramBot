package org.example.models;

public class UserSession {
    private final String chatId;
    private UserState currentState;
    private String firstName;
    private String id;

    public UserSession(String chatId) {
        this.chatId = chatId;
        currentState = UserState.FREE;
    }

    public String getChatId() {
        return chatId;
    }

    public UserState getCurrentState() {
        return currentState;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setCurrentState(UserState currentState) {
        this.currentState = currentState;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean registered() {
        return this.firstName != null && this.id != null;
    }
}
