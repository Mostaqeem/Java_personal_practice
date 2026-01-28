package com.Thread;

import java.util.Scanner;

public class Demo1 {
    //Threading = Allows a program to run multiple tasks simultaneously
    //             Helps improve performance for time-consuming operations
    //             (File I/O, Network communications or any background tasks)


    // How to create a thread:  1. extend Thread class, 2. implement runnable interface.
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        MyRunnable myRunnable = new MyRunnable();
        Thread thread = new Thread(myRunnable);
        thread.setDaemon(true);
        thread.start();

        System.out.println("You have 5 seconds to enter your name.");
        System.out.println("Type in your name: ");

        String name = scanner.nextLine();

        System.out.println("Hello " + name);
    }
}
