package org.example.core;

import org.example.handlers.commands.CommandHandler;
import org.example.handlers.states.StateHandler;
import org.example.models.UserSession;
import org.example.models.UserState;
import org.example.models.SessionManager;
import org.example.utils.BotMessages;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.HashMap;
import java.util.Map;

public class UpdateRouter {
    private final SessionManager sessionManager;
    private final Map<UserState, StateHandler> stateRegistry;
    private final Map<String, CommandHandler> commandRegistry;

    public UpdateRouter() {
        this.sessionManager = new SessionManager();
        this.stateRegistry = new HashMap<>();
        this.commandRegistry = new HashMap<>();
    }

    public void registerCommand(CommandHandler handler) {
        this.commandRegistry.put(handler.getCommandSignature(), handler);
    }

    public void registerState(StateHandler handler) {
        this.stateRegistry.put(handler.getStateSignature(), handler);
    }

    public void route(Update update, MessageSender messageSender) {
        if (!update.hasMessage() || !update.getMessage().hasText()) return;

        String chatId = update.getMessage().getChatId().toString();
        UserSession userSession = sessionManager.getUserSession(chatId);
        UserState userState = userSession.getCurrentState();

        if (update.getMessage().getText().startsWith("/") || userState.equals(UserState.FREE)) {
            userSession.setCurrentState(UserState.FREE);
            String commandSignature = update.getMessage().getText().split(" ")[0];

            CommandHandler handler = commandRegistry.get(commandSignature);
            if (handler != null) handler.handle(update, userSession, messageSender);
            else handleUnknownCommand(userSession, messageSender);
        } else {
            StateHandler handler = stateRegistry.get(userState);
            if (handler != null) handler.handle(update, userSession, messageSender);
            else handleUnknownCommand(userSession, messageSender);
        }
    }

    private void handleUnknownCommand(UserSession userSession, MessageSender messageSender) {
        messageSender.sendMessage(userSession.getChatId(), BotMessages.UNKNOWN_COMMAND);
    }
}
