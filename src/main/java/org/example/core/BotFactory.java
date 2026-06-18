package org.example.core;

import org.example.handlers.commands.StartCommandHandler;
import org.example.handlers.commands.RegisterCommandHandler;
import org.example.handlers.states.FirstNameStateHandler;
import org.example.handlers.states.IdStateHandler;

public class BotFactory {
    public static CoreBot createBot(String botUsername, String botToken) {
        UpdateRouter router = new UpdateRouter();
        router.registerCommand(new StartCommandHandler());
        router.registerCommand(new RegisterCommandHandler());

        router.registerState(new FirstNameStateHandler());
        router.registerState(new IdStateHandler());

        CoreBot bot = new CoreBot(botUsername, botToken);
        bot.setUpdateRouter(router);

        return bot;
    }
}
