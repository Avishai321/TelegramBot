package org.example.models;

public enum UserState {
    FREE {
        @Override
        public UserState next() {
            return UserState.FREE;
        }
    };

    public abstract UserState next();
}
