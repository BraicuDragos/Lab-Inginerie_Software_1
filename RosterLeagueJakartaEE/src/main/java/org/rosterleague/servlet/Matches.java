package org.rosterleague.servlet;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.rosterleague.common.Request;

@WebServlet(name = "Matches", value = "/Matches")
public class Matches extends HttpServlet {
    @Inject
    Request ejbRequest;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String teamId = request.getParameter("teamId");
        request.setAttribute("matches", ejbRequest.getMatchesOfTeam(teamId));
        request.getRequestDispatcher("/WEB-INF/pages/matches.jsp").forward(request, response);
    }
}
