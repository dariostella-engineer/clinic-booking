package io.github.dariostella_engineer.clinic_booking.api;

import io.github.dariostella_engineer.clinic_booking.api.dto.CreateDoctorRequest;
import io.github.dariostella_engineer.clinic_booking.api.dto.DoctorResponse;
import io.github.dariostella_engineer.clinic_booking.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

	private final DoctorService doctorService;

	public DoctorController(DoctorService doctorService) {
		this.doctorService = doctorService;
	}

	@GetMapping
	public List<DoctorResponse> findAll() {
		return doctorService.findAll();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public DoctorResponse create(@Valid @RequestBody CreateDoctorRequest request) {
		return doctorService.create(request);
	}
}
