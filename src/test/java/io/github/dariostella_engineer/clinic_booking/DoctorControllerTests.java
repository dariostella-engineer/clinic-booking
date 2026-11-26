package io.github.dariostella_engineer.clinic_booking;

import io.github.dariostella_engineer.clinic_booking.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DoctorControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private DoctorService doctorService;

	@Test
	void getDoctorsReturnsList() throws Exception {
		mockMvc.perform(get("/api/doctors"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray());
	}

	@Test
	void validPostCreatesDoctorAndReturnsIt() throws Exception {
		String email = "doctor-" + UUID.randomUUID() + "@example.com";

		mockMvc.perform(post("/api/doctors")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"Ada Lovelace","email":"%s"}
								""".formatted(email)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.name").value("Ada Lovelace"))
				.andExpect(jsonPath("$.email").value(email));

		mockMvc.perform(get("/api/doctors"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[?(@.email == '%s')]", email).exists());
	}

	@Test
	void blankNameIsRejectedWithoutCreatingDoctor() throws Exception {
		String email = "doctor-" + UUID.randomUUID() + "@example.com";

		mockMvc.perform(post("/api/doctors")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"   ","email":"%s"}
								""".formatted(email)))
				.andExpect(status().isBadRequest());

		assertDoctorWasNotCreated(email);
	}

	@Test
	void malformedEmailIsRejectedWithoutCreatingDoctor() throws Exception {
		String email = "not-an-email-" + UUID.randomUUID();

		mockMvc.perform(post("/api/doctors")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"Ada Lovelace","email":"%s"}
								""".formatted(email)))
				.andExpect(status().isBadRequest());

		assertDoctorWasNotCreated(email);
	}

	private void assertDoctorWasNotCreated(String email) {
		assertFalse(doctorService.findAll().stream().anyMatch(doctor -> doctor.email().equals(email)));
	}
}
