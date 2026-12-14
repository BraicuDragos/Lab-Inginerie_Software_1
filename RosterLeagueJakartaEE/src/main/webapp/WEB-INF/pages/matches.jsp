<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Matches">
    <h1>Matches - team ${param.teamId}</h1>

    <table class="table table-striped">
        <thead>
        <tr>
            <th>Home team</th>
            <th>Score</th>
            <th>Away team</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="match" items="${matches}">
            <tr>
                <td>${match.homeTeamName}</td>
                <td>${match.homeScore} - ${match.awayScore}</td>
                <td>${match.awayTeamName}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</t:pageTemplate>
