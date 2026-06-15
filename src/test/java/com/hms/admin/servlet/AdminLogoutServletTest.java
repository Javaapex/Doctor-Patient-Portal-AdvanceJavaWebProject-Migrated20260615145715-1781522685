package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Log;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.Answer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLogoutServlet adminLogoutServlet;

    @BeforeEach
    public void setup() {
        when(request.getSession()).thenReturn(mock(HttpSession.class));
    }

    @Test
    public void testDoGet_ExistingSession() throws ServletException, IOException {
        // Arrange
        HttpSession session = mock(HttpSession.class);
        when(request.getSession()).thenReturn(session);
        when(session.getAttribute("adminObj")).thenReturn("adminObj");
        when(session.removeAttribute("adminObj")).thenReturn(null);
        when(session.setAttribute("successMsg", "Admin Logout Successfully")).thenReturn(null);
        when(response.sendRedirect(any(String.class))).thenReturn(null);

        // Act
        adminLogoutServlet.doGet(request, response);

        // Assert
        verify(session, times(1)).removeAttribute("adminObj");
        verify(session, times(1)).setAttribute("successMsg", "Admin Logout Successfully");
        verify(response, times(1)).sendRedirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_NoSession() throws ServletException, IOException {
        // Arrange
        when(request.getSession()).thenReturn(null);

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLogoutServlet.doGet(request, response));
    }

    @Test
    public void testDoGet_NullRequest() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLogoutServlet.doGet(null, response));
    }

    @Test
    public void testDoGet_NullResponse() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLogoutServlet.doGet(request, null));
    }

    @Test
    public void testDoGet_NullSession() throws ServletException, IOException {
        // Arrange
        when(request.getSession()).thenReturn(null);

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLogoutServlet.doGet(request, response));
    }
}