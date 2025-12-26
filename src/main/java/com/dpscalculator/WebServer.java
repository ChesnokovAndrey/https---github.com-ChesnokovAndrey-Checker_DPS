package com.dpscalculator;

import com.dpscalculator.service.*;
import com.dpscalculator.web.*;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;

public class WebServer {
    private static final int PORT = 8080;
    private static TeamService teamService;
    private static SimulationService simulationService;

    public static void main(String[] args) throws Exception {
        System.out.println("=== DPS Calculator Web Service ===");
        System.out.println("Starting server on port " + PORT + "...");


        // Инициализация сервисов
        teamService = new TeamService();
        simulationService = new SimulationService(teamService);

        // Создание тестовой команды
        createSampleTeam();

        // Настройка сервера
        Server server = new Server(PORT);

        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);

        // Регистрация сервлетов с поддержкой path
        context.addServlet(new ServletHolder(new TeamServlet(teamService)), "/api/teams/*");
        context.addServlet(new ServletHolder(new CalculateServlet(simulationService, teamService)), "/api/calculate");
        context.addServlet(new ServletHolder(new HealthServlet()), "/api/health");
        context.addServlet(new ServletHolder(new HomeServlet()), "/");

        // Запуск сервера
        server.start();
        System.out.println("Server started at http://localhost:" + PORT);
        System.out.println("Available endpoints:");
        System.out.println("  GET    /api/health                    - Health check");
        System.out.println("  GET    /api/teams                     - List all teams");
        System.out.println("  GET    /api/teams/{id}                - Get team by ID");
        System.out.println("  POST   /api/teams                     - Create new team");
        System.out.println("  DELETE /api/teams/{id}                - Delete team");
        System.out.println("  POST   /api/calculate                 - Run DPS simulation");
        System.out.println("  GET    /                              - Web interface");
        System.out.println("Sample team created with ID: sample-team");
        System.out.println("Test URL: http://localhost:" + PORT + "/api/teams/sample-team");

        server.join();
    }

    private static void createSampleTeam() {
        System.out.println("Creating sample team...");

        // Создаем пример команды
        com.dpscalculator.model.Team team = new com.dpscalculator.model.Team("sample-team", "Примерный отряд");

        // 1. Дамагер
        com.dpscalculator.model.Character warrior = new com.dpscalculator.model.Character(
                "dd1", "Огненный воин",
                com.dpscalculator.model.CharacterType.DAMAGE_DEALER,
                new com.dpscalculator.model.Stats(2000, 0.6, 1.8, 0.4, 1.2)
        );

        warrior.addSkill(new com.dpscalculator.model.Skill(
                "Огненный удар",
                com.dpscalculator.model.SkillType.NORMAL_ATTACK,
                1.5, 1.0, 0, 0, false, 0.8
        ));

        warrior.addSkill(new com.dpscalculator.model.Skill(
                "Огненная стойка",
                com.dpscalculator.model.SkillType.ELEMENTAL_SKILL,
                2.5, 8.0, 40, 10.0, true, 1.2
        ));

        // 2. Саппорт
        com.dpscalculator.model.Character support = new com.dpscalculator.model.Character(
                "sup1", "Ледяной маг",
                com.dpscalculator.model.CharacterType.SUPPORT,
                new com.dpscalculator.model.Stats(1500, 0.3, 1.2, 0.2, 1.5)
        );

        support.addSkill(new com.dpscalculator.model.Skill(
                "Ледяной щит",
                com.dpscalculator.model.SkillType.ELEMENTAL_SKILL,
                0, 15.0, 60, 12.0, true, 0.5
        ));

        // Добавляем в команду
        team.addCharacter(warrior);
        team.addCharacter(support);

        // Добавляем ротацию
        team.getRotation().add(new com.dpscalculator.model.RotationStep(
                "sup1", com.dpscalculator.model.SkillType.ELEMENTAL_SKILL, 0.0, "Ледяной щит"
        ));
        team.getRotation().add(new com.dpscalculator.model.RotationStep(
                "dd1", com.dpscalculator.model.SkillType.ELEMENTAL_SKILL, 2.0, "Огненная стойка"
        ));

        team.setRotationDuration(20.0);

        // Сохраняем команду
        teamService.addTeam(team);
        System.out.println("Sample team created: " + team.getName() + " (ID: " + team.getId() + ")");
    }
}