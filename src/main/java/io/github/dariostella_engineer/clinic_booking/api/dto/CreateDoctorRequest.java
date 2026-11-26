package io.github.dariostella_engineer.clinic_booking.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateDoctorRequest(
		@NotBlank String name,
		@NotBlank @Email String email
) {
}
