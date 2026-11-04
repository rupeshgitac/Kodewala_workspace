package com.kodewala.interface2;


/**
 * This class is implementing IBooking Interface and must implement all the
 * method of IBooking Interface.(100 % contract)
 */

public class BusBooking implements IBooking {

	@Override
	public Booking book() {
		System.out.println("BusBooking.book()");
		return null;
	}

	@Override
	public void cancelBooking() {

		System.out.println("BusBooking.cancelBooking()");
	}

	@Override
	public Booking checkStatus() 
	{
		Booking booking = new Booking();
		booking.setBookingId("MMTBB256");
		booking.setStatus("CONFIRMED");
		return booking;
	}

	@Override
	public SearchResult search() {
		
		SearchResult result = new SearchResult();
		return result;
	}
	
	// static method, we don't need to implement(static method cannot be overridden and implemented) from IBooking interface. we can just call from IBooking interface 
	void printTicket(String path, String contents) {

		//  No need to write 200 lines here --> printing the  ticket--> you just call printTicket() method from IBooking interface 
		IBooking.printTicket("", "");
	}

}


