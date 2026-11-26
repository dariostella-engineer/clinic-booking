package io.github.dariostella_engineer.clinic_booking.service;

import io.github.dariostella_engineer.clinic_booking.api.dto.CreateDoctorRequest;
import io.github.dariostella_engineer.clinic_booking.api.dto.DoctorResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {

	private final List<DoctorResponse> doctors = new ArrayList<>();
	private long nextId = 1;

	public synchronized List<DoctorResponse> findAll() {
		return List.copyOf(doctors);
	}

	public synchronized DoctorResponse create(CreateDoctorRequest request) {
		DoctorResponse doctor = new DoctorResponse(nextId++, request.name(), request.email());
		doctors.add(doctor);
		return doctor;
	}
}
