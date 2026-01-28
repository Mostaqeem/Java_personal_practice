package com.Thread;

public class MyRunnable implements Runnable{
    @Override
    public void run(){
        int i;
        for (i =0; i<=5;i++){
            try {
                Thread.sleep(1000); //1000 millisecond = 1 sec.

            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted");
            }

            if(i == 5)
            {
                System.out.println("Times up!!");
                System.exit(0);
            }
        }
    }
}
