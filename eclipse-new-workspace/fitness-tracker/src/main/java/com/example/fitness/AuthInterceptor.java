package com.example.fitness;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    
    @Autowired
    private AuthService authService;
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Разрешаем доступ к публичным endpoint'ам без аутентификации
        String path = request.getRequestURI();
        
        if (path.startsWith("/api/auth/") || 
            path.equals("/") || 
            path.startsWith("/api/exercises") ||
            path.equals("/auth")) {
            return true;
        }
        
        // Для защищенных endpoint'ов проверяем аутентификацию
        if (path.startsWith("/api/user/")) {
            if (!authService.isAuthenticated()) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("{\"error\": \"Требуется аутентификация\"}");
                return false;
            }
        }
        
        return true;
    }
}
