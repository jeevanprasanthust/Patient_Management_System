package com.pm.patient_service;

import com.pm.patientservice.PatientServiceApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.kafka.listener.auto-startup=false"
})
class PatientServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
