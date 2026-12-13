<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Standings">
    <h1>Standings - league ${param.leagueId}</h1>

    <table class="table table-striped">
        <thead>
        <tr>
            <th>#</th>
            <th>Team</th>
            <th>Played</th>
            <th>Points</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="row" items="${standings}" varStatus="status">
            <tr>
                <td>${status.count}</td>
                <td>${row.teamName}</td>
                <td>${row.played}</td>
                <td>${row.points}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</t:pageTemplate>
