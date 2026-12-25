package com.Multithreading;

class BookMyShow {
	int total_tickets = 10;

	synchronized void BookMyTicket(String name, int Tickets) {
		if (total_tickets >= Tickets) {
			System.out.println(Tickets + " Ticktes Booked Successfully by:" + name);
			total_tickets -= Tickets;
			System.out.println("The Remaining Tickets are available:" + total_tickets);
		} else {
			System.err.println("The tickets are sold out mr" + name);
			System.err.println("The Remaining Tickets are available:" + total_tickets);

		}
	}
}

class Customer extends Thread {
	String CustomerName;
	BookMyShow bms;
	int Tickets;

	public Customer(String customerName, BookMyShow bms, int tickets) {
		CustomerName = customerName;
		this.bms = bms;
		Tickets = tickets;
	}

	public void run() {

		bms.BookMyTicket(CustomerName, Tickets);

	}

}

public class TestDemoBookMyShow {

	static BookMyShow bms = new BookMyShow();

	public static void main(String[] args) {

		System.out.println("Welcome to BookMyShow!!Have Fun!!");
		Customer c1 = new Customer("guru", bms, 4);
		c1.start();
		Customer c2 = new Customer("ram", bms, 4);
		c2.start();
		Customer c3 = new Customer("ajay", bms, 4);
		c3.start();

	}

}
