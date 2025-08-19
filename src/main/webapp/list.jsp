<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employees</title>
</head>
<body>
    <h2>Employee List</h2>
    <ul>
        <%
            List<String> names = (List<String>) request.getAttribute("names");
            if (names != null) {
                for (String n : names) {
        %>
            <li><%= n %></li>
        <%
                }
            }
        %>
    </ul>
    <br/>
    <a href="index.jsp">Back</a>
</body>
</html>

