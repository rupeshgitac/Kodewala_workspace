package com.kodewala.interface2;

public class TrainBooking implements IBooking {

	@Override
	public Booking book() {

		System.out.println("TrainBooking.book()");
		Booking booking = new Booking();

		booking.setBookingId("BK101");
		booking.setStatus("CONFIRMED");
		booking.setPassengerName("Rahul Sharma");
		booking.setSource("Bengaluru");
		booking.setDestination("Chennai");

		booking.setTicketPrice(1500.00);
		booking.setPaymentStatus("PAID");
		booking.setSeatNumber("A12");
		return booking;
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

	@Override
	public void autoUpgrade() {
		// code to do auto upgrade .. 100 lines
		System.out.println("TrainBooking.autoUpgrade()............");

	}

	
	// static method, we don't need to implement(static method cannot be overridden and implemented) from IBooking interface. we can just call from IBooking interface 
	void printTrainTicket(String path, String contents) {

		// No need to write 200 lines here --> printing the ticket--> you just call
		// printTicket() method from IBooking interface
		IBooking.printTicket("", "");
	}

}
