package edu.qou.employee.directory.api.auth.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import edu.qou.employee.directory.api.common.exception.ErrorResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Custom authentication entry point for handling 401 Unauthorized errors.
 * Ensures Spring Security authentication failures return the same ErrorResponse format
 * as the GlobalExceptionHandler.
 */
@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            @NonNull AuthenticationException authException
    ) throws IOException, ServletException {
        // Extract request path
        String path = request.getRequestURI();

        // Determine specific error message based on exception type
        String message = determineErrorMessage(authException);

        // Build ErrorResponse
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.UNAUTHORIZED.value())
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .message(message)
                .path(path)
                .build();

        // Write JSON response
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        response.getWriter().write(mapper.writeValueAsString(errorResponse));
    }

    /**
     * Determines the appropriate error message based on the type of authentication exception.
     *
     * @param ex the authentication exception
     * @return a user-friendly error message
     */
    private String determineErrorMessage(AuthenticationException ex) {
        if (ex instanceof BadCredentialsException) {
            return "Invalid credentials";
        } else if (ex instanceof InsufficientAuthenticationException) {
            return "Full authentication is required to access this resource";
        }
        return "Authentication failed: " + ex.getMessage();
    }
}
