package com.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class MyTask implements Runnable {

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " is executing the task");
	}

}

public class ExecutorServiceDemo {

	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(3);
		for (int i = 0; i < 10; i++) {
			service.execute(new MyTask());
		}
		service.shutdown();
	}

}
