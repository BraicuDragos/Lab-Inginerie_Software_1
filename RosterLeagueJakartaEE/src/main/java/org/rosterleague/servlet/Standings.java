package org.rosterleague.servlet;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.rosterleague.common.Request;

@WebServlet(name = "Standings", value = "/Standings")
public class Standings extends HttpServlet {
    @Inject
    Request ejbRequest;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String leagueId = request.getParameter("leagueId");
        request.setAttribute("standings", ejbRequest.getStandings(leagueId));
        request.getRequestDispatcher("/WEB-INF/pages/standings.jsp").forward(request, response);
    }
}
