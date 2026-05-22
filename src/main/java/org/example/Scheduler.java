package org.example;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Scheduler {
    private final int maxConcurrent;
    private final List<Task> tasks;
    private ExecutorService executor;

    public Scheduler(int maxConcurrent, List<Task> tasks) {
        this.maxConcurrent = maxConcurrent;
        this.tasks = tasks;
    }

    public void addTask(int duration, String name){
        tasks.add(new Task(name, duration));
        System.out.println("new task added");
    }

    public void start(){

        executor = Executors.newFixedThreadPool(maxConcurrent);

        for(Task task: tasks){
            executor.submit(task);
        }
        // do not wait for the tasks to finish so this is called
        // below awaitTermination is called once all tasks are done
        executor.shutdown();

        try {
            executor.awaitTermination(
                    Long.MAX_VALUE,
                    TimeUnit.MILLISECONDS
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
