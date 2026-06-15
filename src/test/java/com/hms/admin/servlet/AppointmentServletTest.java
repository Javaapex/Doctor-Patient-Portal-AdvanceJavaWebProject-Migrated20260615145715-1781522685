package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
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
public class AppointmentServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private AppointmentDAO appointmentDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private AppointmentServlet appointmentServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("userId")).thenReturn("1");
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("gender")).thenReturn("Male");
        when(request.getParameter("age")).thenReturn("30");
        when(request.getParameter("appointmentDate")).thenReturn("2022-01-01");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("diseases")).thenReturn("Disease 1");
        when(request.getParameter("doctorNameSelect")).thenReturn("1");
        when(request.getParameter("address")).thenReturn("Address 1");
        when(request.getSession()).thenReturn(session);
    }

    @Test
    public void testDoPost_SuccesfulAppointment() throws ServletException, IOException {
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(true);
        appointmentServlet.doPost(request, response);
        assertEquals("Appointment is recorded Successfully.", session.getAttribute("successMsg"));
        assertEquals("user_appointment.jsp", response.sendRedirect("user_appointment.jsp"));
    }

    @Test
    public void testDoPost_UnsuccessfulAppointment() throws ServletException, IOException {
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(false);
        appointmentServlet.doPost(request, response);
        assertEquals("Something went wrong on server!", session.getAttribute("errorMsg"));
        assertEquals("user_appointment.jsp", response.sendRedirect("user_appointment.jsp"));
    }

    @Test
    public void testDoPost_NullUserId() throws ServletException, IOException {
        when(request.getParameter("userId")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> appointmentServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyFullName() throws ServletException, IOException {
        when(request.getParameter("fullName")).thenReturn("");
        assertThrows(IllegalArgumentException.class, () -> appointmentServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullDoctorId() throws ServletException, IOException {
        when(request.getParameter("doctorNameSelect")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> appointmentServlet.doPost(request, response));
    }
}