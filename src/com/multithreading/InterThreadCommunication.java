package com.multithreading;

//java.lang.IllegalMonitorStateException

class Resource {
	int i = 0;

	boolean status = false;

	public synchronized void put(int i) throws InterruptedException {

		while (status) {
			wait();
		}

		this.i = i;
		System.out.println("Put: " + i);
		status = true;
		notify();
	}

	public synchronized void get() throws InterruptedException {

		while (!status) {
			wait();
		}
		System.out.println("Get: " + i);
		status = false;
		notify();
	}
}

class Producer extends Thread {

	Resource r;

	public Producer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Producer");
		t.start();
	}

	public void run() {
		int i = 0;
		while (true) {

			try {
				r.put(i++);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

class Consumer extends Thread {
	Resource r;

	public Consumer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Producer");
		t.start();
	}

	@Override
	public void run() {
		while (true) {

			try {
				r.get();
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class InterThreadCommunication {

	public static void main(String[] args) {

		Resource r = new Resource();
		Producer p = new Producer(r);
		Consumer c = new Consumer(r);
	}

}
