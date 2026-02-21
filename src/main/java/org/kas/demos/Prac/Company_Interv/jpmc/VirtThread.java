package org.kas.demos.Prac.Company_Interv.jpmc;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtThread {
    public static void main(String[] args) throws InterruptedException {
        Thread virtualThread = Thread.ofVirtual().start(() -> {
            System.out.println("Running virtual Thread");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Virtual thread finished.");
        });

        virtualThread.join();

        Thread normalThread = new Thread(() -> {
            System.out.println("Running normal thread: " + Thread.currentThread().getName());
            // Simulate blocking I/O operation
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Normal thread finished.");
        });
        normalThread.start();
        normalThread.join();


        try (
                ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10; i++) {
                final int taskNumber = i;
                executor.submit(() -> {
                    try {
                        Thread currThread = Thread.currentThread();

                        // Simulate a blocking I/O operation (e.g., an HTTP request)
                        HttpClient client = HttpClient.newHttpClient();
                        HttpRequest request = HttpRequest.newBuilder()
                                .uri(URI.create("https://www.example.com/api/task/" + taskNumber))
                                .build();
                        // This call is blocking, but the virtual thread is unmounted, not blocking an OS thread
                        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                        System.out.println("Task " + taskNumber + " completed with status code: " + response.statusCode()+currThread.threadId()
                                +","+currThread.isVirtual()
                                +","+currThread.toString());
                    } catch (Exception e) {
                        System.err.println("Task " + taskNumber + " failed: " + e.getMessage());
                    }
                });
            }
        }
    }
}
