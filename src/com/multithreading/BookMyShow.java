package com.multithreading;

class BookMyTickets {
	int total_tickets = 20;

	synchronized void bookMovieTickets(int tickets, String name) {
		if (tickets <= total_tickets) {
			System.out.println("Congratulations Your " + tickets + " have been booked Successfully mr/mrs " + name);
			total_tickets = total_tickets - tickets;
			System.out.println("Available tickets: " + total_tickets);
		} else {
			System.err.println("Tickets sold out ");
			System.err.println("Available tickets: " + total_tickets);
		}
	}

}

class Customer extends Thread {
	int tickets;
	String name;
	BookMyTickets bmt;

	public Customer(int tickets, String name, BookMyTickets bmt) {
		this.tickets = tickets;
		this.name = name;
		this.bmt = bmt;
	}

	@Override
	public void run() {
		bmt.bookMovieTickets(tickets, name);
	}

}

public class BookMyShow {

	static BookMyTickets bts = new BookMyTickets();

	public static void main(String[] args) {

		Customer c1 = new Customer(6, "Mahammad", bts);
		c1.start();

		Customer c2 = new Customer(6, "Mahir", bts);
		c2.start();
		
		Customer c4 = new Customer(6, "Alice", bts);
		c4.start();
		
		Customer c3 = new Customer(6, "Naman", bts);
		c3.start();
	}

}
