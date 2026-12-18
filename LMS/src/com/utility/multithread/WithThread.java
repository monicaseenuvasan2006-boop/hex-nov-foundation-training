package com.utility.multithread;

public class WithThread {

    void main() throws InterruptedException {

        long startTime = System.currentTimeMillis();

        // Thread 1 - Upload Java videos
        Thread t1 = new Thread(() -> {
            try {
                uploadVideos("JAVA");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        // Thread 2 - Upload SQL videos
        Thread t2 = new Thread(() -> {
            try {
                uploadVideos("SQL");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        // Start both threads
        t1.start();
        t2.start();

        // Wait until both threads finish
        t1.join();
        t2.join();

        IO.println("All uploads took " +
                (System.currentTimeMillis() - startTime) + " ms");
    }

    static void uploadVideos(String course) throws InterruptedException {

        for (int i = 1; i <= 3; i++) {

            IO.println("Thread " + Thread.currentThread().getName()
                    + " is uploading " + course + " video " + i);

            Thread.sleep(1000);
        }
    }
}