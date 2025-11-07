<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>BMI Result</title>
</head>
<body>
<h1>HealthHub@UTM - BMI Result</h1>

<p><b>Name:</b> <%= request.getAttribute("name") %></p>
<p><b>Age:</b> <%= request.getAttribute("a") %></p>
<p><b>Gender:</b> <%= request.getAttribute("g") %></p>
<p><b>BMI:</b> <%= request.getAttribute("bmi") %></p>
<p><b>Category:</b> <%= request.getAttribute("c") %></p>

<p><b>Interests:</b>
<%
    String[] interests = (String[]) request.getAttribute("interests");
    if (interests != null) {
        for (String interest : interests) {
            out.print(interest + " / ");
        }
        
    }
%></p>

<a href="form.jsp">Back to form</a>
</body>
</html>
