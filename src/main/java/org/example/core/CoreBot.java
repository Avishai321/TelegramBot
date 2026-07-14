package org.example.core;

import lombok.Getter;
import lombok.Setter;
import org.example.resilience.RetryManager;
import org.example.resilience.RetryableTask;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.polls.SendPoll;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.List;

@Getter @Setter
public class CoreBot extends TelegramLongPollingBot implements MessageSender {
    private final String botUsername;
    private UpdateRouter updateRouter;
    private RetryManager retryManager;

    public CoreBot(String botUsername, String botToken) {
        super(botToken);
        this.botUsername = botUsername;
        updateRouter = null;
        retryManager = null;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (this.updateRouter != null) this.updateRouter.route(update);
    }

    @Override
    public void sendText(long chatId, String text) {
        if (retryManager == null) return;

        retryManager.executeWithRetry(new RetryableTask() {
            @Override
            protected void doWork() throws Exception {
                SendMessage message = new SendMessage();
                message.setChatId(chatId);
                message.setText(text);
                execute(message);
            }
        });
    }

    @Override
    public void sendPoll(long chatId, String question, List<String> options) {
        if (retryManager == null) return;

        retryManager.executeWithRetry(new RetryableTask() {
            @Override
            protected void doWork() throws Exception {
                SendPoll poll = new SendPoll();
                poll.setChatId(chatId);
                poll.setQuestion(question);
                poll.setOptions(options);
                execute(poll);
            }
        });
    }

    @Override
    public void sendImage(long chatId) {
        if (retryManager == null) return;

        retryManager.executeWithRetry(new RetryableTask() {
            @Override
            protected void doWork() throws Exception {

            }
        });
    }
}
