package com.kodewala.interface2;


//Represents the result of searching for a flight, train, or bus.
public class SearchResult {

	private String source;
	private String destination;
	private String status;

	// Default constructor
	public SearchResult() {
	}

	// Getter and setter for source
	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	// Getter and setter for destination
	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	// Getter and setter for status
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
