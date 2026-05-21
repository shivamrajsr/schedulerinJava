package org.example;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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

        executor.shutdown();
    }
}
