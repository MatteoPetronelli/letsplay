package com.info.letsplay.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final Map<String, Integer> requestCounts = new ConcurrentHashMap<>();
    private final Map<String, Long> timeStamps = new ConcurrentHashMap<>();

    private final int MAX_REQUESTS = 100;
    private final long TIME_WINDOW_MS = 60000; 

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String clientIp = request.getRemoteAddr();
        long currentTime = System.currentTimeMillis();

        requestCounts.putIfAbsent(clientIp, 0);
        timeStamps.putIfAbsent(clientIp, currentTime);

        if (currentTime - timeStamps.get(clientIp) > TIME_WINDOW_MS) {
            requestCounts.put(clientIp, 0);
            timeStamps.put(clientIp, currentTime);
        }

        int requests = requestCounts.get(clientIp);
        if (requests > MAX_REQUESTS) {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Too many requests\"}");
            return false;
        }

        requestCounts.put(clientIp, requests + 1);
        return true;
    }
}
