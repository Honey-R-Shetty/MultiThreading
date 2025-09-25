package com.BasicConcepts;

class NewThread extends Thread {
    public void run() {
        System.out.println(getName() + " is Running");
        try {
        	System.out.println(getName()+" is Waiting");
            Thread.sleep(5000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " has Finished");
    }
}

public class ThreadLifecycleExample {
    public static void main(String[] args) throws InterruptedException {

        NewThread t = new NewThread();
        System.out.println(t.getName() + " state: " + t.getState());

        t.start();
        System.out.println(t.getName() + " state after start(): " + t.getState());

        t.join();
        System.out.println(t.getName() + " state after completion: " + t.getState());
    }
}

