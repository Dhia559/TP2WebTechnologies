
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Students</title>
</head>
<body>

<h1>Final Students Table</h1>

<table border="1" cellpadding="10">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Section</th>
        <th>Grade</th>
    </tr>

    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.id}</td>
            <td>${s.name}</td>
            <td>${s.section}</td>
            <td>${s.grade}</td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
