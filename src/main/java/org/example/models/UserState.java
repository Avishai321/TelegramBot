package org.example.models;

public enum UserState {
    FREE {
        @Override
        public UserState next() {
            return UserState.FREE;
        }
    },
    WAITING_FOR_FIRST_NAME {
        @Override
        public UserState next() {
            return UserState.WAITING_FOR_ID;
        }
    },
    WAITING_FOR_ID {
        @Override
        public UserState next() {
            return UserState.FREE;
        }
    };

    public abstract UserState next();
}
