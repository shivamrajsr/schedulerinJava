package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello world!");

        Scheduler scheduler = new Scheduler(3,new ArrayList<>());

        scheduler.addTask(1000, "washing");
        scheduler.addTask(2000, "drying");
        scheduler.addTask(1000, "pressing");
        scheduler.addTask(3000, "steamPress");
        scheduler.addTask(2000, "washing");
        scheduler.start();
        System.out.println("completed");


    }
}