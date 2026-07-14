package org.example.resilience;

import org.example.config.Config;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class RetryManager {
    private final ScheduledExecutorService scheduler = new ScheduledThreadPoolExecutor(1);

    public void executeWithRetry(RetryableTask task) {
        try {
            task.execute();
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("429")) {
                long retryAfter = 5; // extract this from the Telegram exception
                scheduler.schedule(() -> executeWithRetry(task), retryAfter, TimeUnit.SECONDS);
                return;
            }

            task.incrementAttemptCount();
            if (task.getAttemptCount() <= Config.MAX_RETRIES) {
                // Exponential Backoff: 1s -> 2s -> 4s
                long delay = (long) Math.pow(2, task.getAttemptCount() - 1);
                scheduler.schedule(() -> executeWithRetry(task), delay, TimeUnit.SECONDS);
            } else {
                sendToDLQ(task, e);
            }
        }
    }

    private void sendToDLQ(RetryableTask task, Exception e) {
        System.err.println("DLQ: Task failed permanently after " +
                (task.getAttemptCount() - 1) + " retries. Error: " + e.getMessage());
    }

    public void shutdownGracefully() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
