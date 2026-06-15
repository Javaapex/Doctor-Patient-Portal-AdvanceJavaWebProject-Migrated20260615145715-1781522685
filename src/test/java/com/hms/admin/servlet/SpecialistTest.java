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
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    public void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    public void testConstructor_NoArgs_ThrowsException() {
        assertThrows(NullPointerException.class, () -> new Specialist());
    }

    @Test
    public void testConstructor_TwoArgs_Valid() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals(1, specialist.getId());
        assertEquals("John Doe", specialist.getSpecialistName());
    }

    @Test
    public void testGetId_Valid() {
        specialistInstance.setId(1);
        assertEquals(1, specialistInstance.getId());
    }

    @Test
    public void testGetId_NullId_ThrowsException() {
        assertThrows(NullPointerException.class, () -> specialistInstance.getId());
    }

    @Test
    public void testSetId_Valid() {
        specialistInstance.setId(1);
        assertEquals(1, specialistInstance.getId());
    }

    @Test
    public void testSetId_NullId_ThrowsException() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setId(null));
    }

    @Test
    public void testGetSpecialistName_Valid() {
        specialistInstance.setSpecialistName("John Doe");
        assertEquals("John Doe", specialistInstance.getSpecialistName());
    }

    @Test
    public void testGetSpecialistName_NullName_ThrowsException() {
        assertThrows(NullPointerException.class, () -> specialistInstance.getSpecialistName());
    }

    @Test
    public void testSetSpecialistName_Valid() {
        specialistInstance.setSpecialistName("John Doe");
        assertEquals("John Doe", specialistInstance.getSpecialistName());
    }

    @Test
    public void testSetSpecialistName_NullName_ThrowsException() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setSpecialistName(null));
    }
}