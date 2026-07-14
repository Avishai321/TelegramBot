package org.example.handlers.commands;

import org.example.core.MessageSender;
import org.example.handlers.MessageBasedHandler;
import org.example.models.SessionManager;
import org.example.models.UserState;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PollCommandHandler extends MessageBasedHandler {
    public PollCommandHandler(SessionManager sessionManager, MessageSender messageSender) {
        super(sessionManager, messageSender, BotCommands.POLL);
    }

    @Override
    public void executeCommand(Update update, long chatId) {
        // Send the message to LLM to analyze and provide the formatted question and options.
        // Use the services package for that, there could be sub packages for a complicated system.

        // Try using stream
        String[] lines = update.getMessage().getText().split("\\n");

        if (lines.length < 4) {
            messageSender.sendText(chatId, "Format:\n/poll\nQuestion\nOption 1\nOption 2");
            return;
        }

        if (lines.length > 12) {
            messageSender.sendText(chatId, "A poll can have up to 10 options...");
            return;
        }

        String question = lines[1];
        List<String> options = new ArrayList<>(Arrays.asList(lines).subList(2, lines.length));

        messageSender.sendPoll(chatId, question, options);

        sessionManager.getUserSession(chatId).setCurrentState(UserState.FREE);
    }
}
