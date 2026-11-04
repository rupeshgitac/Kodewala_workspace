package com.kodewala.interface1;

public class PatientMain {

	public static void main(String[] args) {

		IPatient patient = new Patient();

		patient.registerPatient("Smith", 30);

		String details = patient.getPatientDetails(101);

		boolean status = patient.checkPatientAvailability(101);

		System.out.println(details);

		System.out.println("Available: " + status);
	}
}