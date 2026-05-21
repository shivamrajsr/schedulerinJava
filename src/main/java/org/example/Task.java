package org.example;

public class Task implements Runnable {
    private final String name;
    private final int timeToComplete;

    public Task(String name, int timeToComplete) {
        this.name = name;
        this.timeToComplete = timeToComplete;
    }

    @Override
    public void run() {
        try{
            System.out.println(STR."\{name} started on thread:  \{Thread.currentThread().getName()}");
            Thread.sleep(timeToComplete);

            System.out.println(STR."\{name} completed");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
