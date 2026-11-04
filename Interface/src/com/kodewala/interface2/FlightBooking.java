package com.kodewala.interface2;

public class FlightBooking implements IBooking {

	@Override
	public Booking book() {

		return null;
	}

	@Override
	public void cancelBooking() {

	}

	@Override
	public Booking checkStatus() {

		return null;
	}

	@Override
	public SearchResult search() {
		return null;
	}

	
	// static method, we don't need to implement(static method cannot be overridden and implemented) from IBooking interface. we can just call from IBooking interface 
	void printFlightTicket(String path, String contents) {

		// No need to write 200 lines here --> printing the ticket--> you just call
		// printTicket() method from IBooking interface
		IBooking.printTicket("", "");
	}

}