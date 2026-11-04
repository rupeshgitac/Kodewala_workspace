package com.kodewala.interface1;

public class Patient implements IPatient {

	@Override
	public void registerPatient(String patientName, int age) {

		System.out.println("Patient registered: " + patientName);
	}

	@Override
	public String getPatientDetails(int patientId) {
		return "Patient ID: " + patientId + ", Name: Smith";
	}

	@Override
	public boolean checkPatientAvailability(int patientId) {
		return true;
	}

}
