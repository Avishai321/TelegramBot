package org.example.core;

import org.example.models.SessionManager;
import org.example.handlers.commands.StartCommandHandler;
import org.example.handlers.commands.PollCommandHandler;
import org.example.resilience.RetryManager;

public class BotFactory {
    public static CoreBot createBot(String botUsername, String botToken) {
        CoreBot bot = new CoreBot(botUsername, botToken);

        RetryManager retryManager = new RetryManager();
        bot.setRetryManager(retryManager);

        UpdateRouter router = new UpdateRouter();
        // Order matters, the first handler that can handle an update - will do it (check UpdateRouter.route).
        // Register the most specific handlers first.
        SessionManager sessionManager = new SessionManager();
        router.registerHandler(new StartCommandHandler(sessionManager, bot));
        router.registerHandler(new PollCommandHandler(sessionManager, bot));

        bot.setUpdateRouter(router);
        return bot;
    }
}
