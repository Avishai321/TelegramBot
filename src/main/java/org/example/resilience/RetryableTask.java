package org.example.resilience;

public abstract class RetryableTask {
    private int attemptCount = 1;

    public final int getAttemptCount() {
        return this.attemptCount;
    }

    public final void incrementAttemptCount() {
        this.attemptCount++;
    }

    public final void execute() throws Exception {
        doWork();
    }

    protected abstract void doWork() throws Exception;
}
