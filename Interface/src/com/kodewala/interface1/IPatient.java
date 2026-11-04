package com.kodewala.interface1;

public interface IPatient {

	void registerPatient(String patientName, int age);

	String getPatientDetails(int patientId);

	boolean checkPatientAvailability(int patientId);
}