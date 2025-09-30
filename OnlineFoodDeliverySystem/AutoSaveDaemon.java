package com.OnlineFoodDeliverySystem;

public class AutoSaveDaemon extends Thread {
    @Override
    public void run() {
        try {
            while (true) {
                System.out.println("[Daemon] Auto-saving system state...");
                Thread.sleep(10000); 
            }
        } catch (InterruptedException e) {
            System.out.println("[Daemon] Stopped");
        }
    }
}

