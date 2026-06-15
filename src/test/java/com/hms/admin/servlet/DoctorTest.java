package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorTest {

    @Mock
    private Doctor doctor;

    @InjectMocks
    private Doctor doctorInstance;

    @BeforeEach
    void setup() {
        doctorInstance = new Doctor();
    }

    @Test
    void testDefaultConstructor() {
        Doctor doctor = new Doctor();
        assertEquals(0, doctor.getId());
        assertEquals(null, doctor.getFullName());
        assertEquals(null, doctor.getDateOfBirth());
        assertEquals(null, doctor.getQualification());
        assertEquals(null, doctor.getSpecialist());
        assertEquals(null, doctor.getEmail());
        assertEquals(null, doctor.getPhone());
        assertEquals(null, doctor.getPassword());
    }

    @Test
    void testParameterizedConstructor() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MBBS", "Cardiologist", "john.doe@example.com", "1234567890", "password");
        assertEquals(0, doctor.getId());
        assertEquals("John Doe", doctor.getFullName());
        assertEquals("1990-01-01", doctor.getDateOfBirth());
        assertEquals("MBBS", doctor.getQualification());
        assertEquals("Cardiologist", doctor.getSpecialist());
        assertEquals("john.doe@example.com", doctor.getEmail());
        assertEquals("1234567890", doctor.getPhone());
        assertEquals("password", doctor.getPassword());
    }

    @Test
    void testParameterizedConstructorWithId() {
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MBBS", "Cardiologist", "john.doe@example.com", "1234567890", "password");
        assertEquals(1, doctor.getId());
        assertEquals("John Doe", doctor.getFullName());
        assertEquals("1990-01-01", doctor.getDateOfBirth());
        assertEquals("MBBS", doctor.getQualification());
        assertEquals("Cardiologist", doctor.getSpecialist());
        assertEquals("john.doe@example.com", doctor.getEmail());
        assertEquals("1234567890", doctor.getPhone());
        assertEquals("password", doctor.getPassword());
    }

    @Test
    void testGetId() {
        Doctor doctor = new Doctor();
        assertEquals(0, doctor.getId());
    }

    @Test
    void testSetId() {
        Doctor doctor = new Doctor();
        doctor.setId(1);
        assertEquals(1, doctor.getId());
    }

    @Test
    void testGetFullName() {
        Doctor doctor = new Doctor();
        assertEquals(null, doctor.getFullName());
    }

    @Test
    void testSetFullName() {
        Doctor doctor = new Doctor();
        doctor.setFullName("John Doe");
        assertEquals("John Doe", doctor.getFullName());
    }

    @Test
    void testGetDateOfBirth() {
        Doctor doctor = new Doctor();
        assertEquals(null, doctor.getDateOfBirth());
    }

    @Test
    void testSetDateOfBirth() {
        Doctor doctor = new Doctor();
        doctor.setDateOfBirth("1990-01-01");
        assertEquals("1990-01-01", doctor.getDateOfBirth());
    }

    @Test
    void testGetQualification() {
        Doctor doctor = new Doctor();
        assertEquals(null, doctor.getQualification());
    }

    @Test
    void testSetQualification() {
        Doctor doctor = new Doctor();
        doctor.setQualification("MBBS");
        assertEquals("MBBS", doctor.getQualification());
    }

    @Test
    void testGetSpecialist() {
        Doctor doctor = new Doctor();
        assertEquals(null, doctor.getSpecialist());
    }

    @Test
    void testSetSpecialist() {
        Doctor doctor = new Doctor();
        doctor.setSpecialist("Cardiologist");
        assertEquals("Cardiologist", doctor.getSpecialist());
    }

    @Test
    void testGetEmail() {
        Doctor doctor = new Doctor();
        assertEquals(null, doctor.getEmail());
    }

    @Test
    void testSetEmail() {
        Doctor doctor = new Doctor();
        doctor.setEmail("john.doe@example.com");
        assertEquals("john.doe@example.com", doctor.getEmail());
    }

    @Test
    void testGetPhone() {
        Doctor doctor = new Doctor();
        assertEquals(null, doctor.getPhone());
    }

    @Test
    void testSetPhone() {
        Doctor doctor = new Doctor();
        doctor.setPhone("1234567890");
        assertEquals("1234567890", doctor.getPhone());
    }

    @Test
    void testGetPassword() {
        Doctor doctor = new Doctor();
        assertEquals(null, doctor.getPassword());
    }

    @Test
    void testSetPassword() {
        Doctor doctor = new Doctor();
        doctor.setPassword("password");
        assertEquals("password", doctor.getPassword());
    }

    @Test
    void testNullConstructor() {
        assertThrows(NullPointerException.class, () -> new Doctor(null, null, null, null, null, null, null));
    }
}