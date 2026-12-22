package com.talenttrail.ats.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.Instant;

/**
 * Classic Jakarta HttpServlet demonstrating the Servlet lifecycle (init, doGet, destroy)
 * alongside Spring Boot's embedded Tomcat and DispatcherServlet.
 */
@WebServlet(name = "HealthInfoServlet", urlPatterns = "/servlet/status")
public class HealthInfoServlet extends HttpServlet {

    private String startupTimestamp;

    @Override
    public void init() throws ServletException {
        super.init();
        this.startupTimestamp = Instant.now().toString();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String json = """
                {
                  "application": "TalentTrail ATS",
                  "status": "UP",
                  "javaVersion": "%s",
                  "servletContainer": "%s",
                  "startedAt": "%s",
                  "stack": ["Java 21", "Spring Boot", "Spring MVC", "Hibernate JPA", "JDBC", "MySQL"]
                }
                """.formatted(
                System.getProperty("java.version"),
                getServletContext().getServerInfo(),
                startupTimestamp
        );

        PrintWriter out = resp.getWriter();
        out.print(json);
        out.flush();
    }

    @Override
    public void destroy() {
        super.destroy();
    }
}
