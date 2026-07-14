package org.example.core;

import java.util.List;

public interface MessageSender {
    void sendText(long chatId, String text);
    void sendPoll(long chatId, String question, List<String> options);
    void sendImage(long chatId);
}
