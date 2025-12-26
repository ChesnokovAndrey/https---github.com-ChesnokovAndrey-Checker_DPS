package com.dpscalculator.web;

import com.dpscalculator.service.TeamService;
import com.dpscalculator.model.Team;
import com.dpscalculator.dto.TeamRequest;
import com.dpscalculator.util.JsonUtils;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.stream.Collectors;

public class TeamServlet extends HttpServlet {
    private final TeamService teamService;

    public TeamServlet(TeamService teamService) {
        this.teamService = teamService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        setCorsHeaders(resp);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String path = req.getPathInfo(); // Получаем часть пути после /api/teams

        try {
            if (path == null || path.equals("/")) {
                // GET /api/teams - все команды
                String json = JsonUtils.toJson(teamService.getAllTeams());
                resp.getWriter().write(json);

            } else {
                // GET /api/teams/{id} - конкретная команда
                String teamId = path.substring(1); // Убираем первый слеш
                Team team = teamService.getTeam(teamId);

                if (team != null) {
                    String json = JsonUtils.toJson(team);
                    resp.getWriter().write(json);
                } else {
                    resp.setStatus(404);
                    resp.getWriter().write("{\"error\": \"Team not found: " + teamId + "\"}");
                }
            }

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        setCorsHeaders(resp);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // Проверяем, что это POST /api/teams, а не POST /api/teams/{id}
        if (req.getPathInfo() != null && !req.getPathInfo().equals("/")) {
            resp.setStatus(405);
            resp.getWriter().write("{\"error\": \"Method not allowed\"}");
            return;
        }

        try {
            String body = req.getReader().lines().collect(Collectors.joining());
            TeamRequest request = JsonUtils.fromJson(body, TeamRequest.class);

            Team team = teamService.createTeam(request);

            resp.setStatus(201);
            String json = JsonUtils.toJson(team);
            resp.getWriter().write(json);

        } catch (Exception e) {
            resp.setStatus(400);
            resp.getWriter().write("{\"error\": \"Invalid request: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        setCorsHeaders(resp);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String path = req.getPathInfo();

        if (path == null || path.equals("/")) {
            resp.setStatus(400);
            resp.getWriter().write("{\"error\": \"Team ID required\"}");
            return;
        }

        try {
            String teamId = path.substring(1);
            boolean deleted = teamService.deleteTeam(teamId);

            if (deleted) {
                resp.setStatus(200);
                resp.getWriter().write("{\"message\": \"Team deleted successfully\"}");
            } else {
                resp.setStatus(404);
                resp.getWriter().write("{\"error\": \"Team not found: " + teamId + "\"}");
            }

        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) {
        setCorsHeaders(resp);
        resp.setStatus(200);
    }

    private void setCorsHeaders(HttpServletResponse resp) {
        resp.setHeader("Access-Control-Allow-Origin", "*");
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, DELETE, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        resp.setHeader("Access-Control-Max-Age", "3600");
    }
}