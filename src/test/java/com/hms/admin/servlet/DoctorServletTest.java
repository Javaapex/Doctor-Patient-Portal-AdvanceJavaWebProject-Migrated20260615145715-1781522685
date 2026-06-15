package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.OngoingStubbing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorServlet doctorServlet;

    @BeforeEach
    public void setup() {
        when(dbConnection.getConn()).thenReturn(mock(java.sql.Connection.class));
    }

    @Test
    public void testDoPost_WithValidInput() throws ServletException, IOException {
        // Arrange
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password");
        when(request.getParameter("fullName")).thenReturn(doctor.getFullName());
        when(request.getParameter("dateOfBirth")).thenReturn(doctor.getDateOfBirth());
        when(request.getParameter("qualification")).thenReturn(doctor.getQualification());
        when(request.getParameter("specialist")).thenReturn(doctor.getSpecialist());
        when(request.getParameter("email")).thenReturn(doctor.getEmail());
        when(request.getParameter("phone")).thenReturn(doctor.getPhone());
        when(request.getParameter("password")).thenReturn(doctor.getPassword());
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act
        doctorServlet.doPost(request, response);

        // Assert
        verify(request).getSession();
        verify(response).setContentType("text/html");
        verify(response).sendRedirect("admin/doctor.jsp");
        verify(request).setAttribute("successMsg", "Doctor added Successfully");
    }

    @Test
    public void testDoPost_WithInvalidInput() throws ServletException, IOException {
        // Arrange
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password");
        when(request.getParameter("fullName")).thenReturn(doctor.getFullName());
        when(request.getParameter("dateOfBirth")).thenReturn(doctor.getDateOfBirth());
        when(request.getParameter("qualification")).thenReturn(doctor.getQualification());
        when(request.getParameter("specialist")).thenReturn(doctor.getSpecialist());
        when(request.getParameter("email")).thenReturn(doctor.getEmail());
        when(request.getParameter("phone")).thenReturn(doctor.getPhone());
        when(request.getParameter("password")).thenReturn(doctor.getPassword());
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(false);

        // Act
        doctorServlet.doPost(request, response);

        // Assert
        verify(request).getSession();
        verify(response).setContentType("text/html");
        verify(response).sendRedirect("admin/doctor.jsp");
        verify(request).setAttribute("errorMsg", "Something went wrong on server!");
    }

    @Test
    public void testDoPost_WithNullInput() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("fullName")).thenReturn(null);
        when(request.getParameter("dateOfBirth")).thenReturn(null);
        when(request.getParameter("qualification")).thenReturn(null);
        when(request.getParameter("specialist")).thenReturn(null);
        when(request.getParameter("email")).thenReturn(null);
        when(request.getParameter("phone")).thenReturn(null);
        when(request.getParameter("password")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_WithException() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiologist");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("password")).thenReturn("password");
        doThrow(new Exception()).when(doctorDAO).registerDoctor(any(Doctor.class));

        // Act and Assert
        assertThrows(Exception.class, () -> doctorServlet.doPost(request, response));
    }
}