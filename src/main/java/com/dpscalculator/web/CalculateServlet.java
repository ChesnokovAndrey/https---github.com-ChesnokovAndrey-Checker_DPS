package com.dpscalculator.web;

import com.dpscalculator.service.SimulationService;
import com.dpscalculator.service.TeamService;
import com.dpscalculator.dto.CalculationRequest;
import com.dpscalculator.model.Resistance;
import com.dpscalculator.util.JsonUtils;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class CalculateServlet extends HttpServlet {
    private final SimulationService simulationService;
    private final TeamService teamService;

    public CalculateServlet(SimulationService simulationService, TeamService teamService) {
        this.simulationService = simulationService;
        this.teamService = teamService;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        setCorsHeaders(resp);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            // Чтение тела запроса
            String body = req.getReader().lines().collect(Collectors.joining());
            CalculationRequest request = JsonUtils.fromJson(body, CalculationRequest.class);

            // Проверка наличия команды
            if (teamService.getTeam(request.getTeamId()) == null) {
                resp.setStatus(404);
                resp.getWriter().write("{\"error\": \"Team not found: " + request.getTeamId() + "\"}");
                return;
            }

            // Создание объекта сопротивления
            Resistance resistance = new Resistance(
                    request.getEnemyResistance().getPhysicalResistance(),
                    request.getEnemyResistance().getElementalResistance(),
                    request.getEnemyResistance().getDefenseMultiplier()
            );

            // Запуск асинхронной симуляции
            CompletableFuture<String> future = simulationService.simulateAsync(
                    request.getTeamId(),
                    resistance,
                    request.getSimulationCount(),
                    request.getSimulationDuration()
            ).thenApply(JsonUtils::toJson);

            // Получение результата
            String result = future.get();

            resp.setStatus(200);
            resp.getWriter().write(result);

        } catch (Exception e) {
            resp.setStatus(400);
            resp.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) {
        setCorsHeaders(resp);
        resp.setStatus(200);
    }

    private void setCorsHeaders(HttpServletResponse resp) {
        resp.setHeader("Access-Control-Allow-Origin", "*");
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        resp.setHeader("Access-Control-Max-Age", "3600");
    }
}