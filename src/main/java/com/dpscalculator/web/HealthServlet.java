package com.dpscalculator.web;

import jakarta.servlet.http.*;
import java.io.IOException;

public class HealthServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.setStatus(200);

        String response = "{\"status\": \"OK\", \"service\": \"DPS Calculator\", \"timestamp\": \""
                + System.currentTimeMillis() + "\"}";

        resp.getWriter().write(response);
    }
}