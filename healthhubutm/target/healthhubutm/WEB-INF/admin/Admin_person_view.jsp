<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.healthhub.model.Person" %>
<%
    Person p = (Person) request.getAttribute("person");
    int index = (Integer) request.getAttribute("index");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - View Member</title>
<style>
  body { font-family: Arial; background-color: #eef2f5; padding: 40px; }
  .card { max-width: 500px; margin: auto; background: #fff; padding: 20px; border-radius: 12px; }
  h2 { text-align: center; color: #333; }
  p { margin: 10px 0; }
  a { color: #007bff; text-decoration: none; }
</style>
</head>
<body>

<div class="card">
  <h2>Member Details</h2>
  <p><strong>ID:</strong> <%= index %></p>
  <p><strong>Name:</strong> <%= p.getName() %></p>
  <p><strong>Age:</strong> <%= p.getAge() %></p>
  <p><strong>Gender:</strong> <%= p.getGender() %></p>
  <p><strong>BMI:</strong> <%= String.format("%.2f", p.getBmi()) %> (<%= p.getCategory() %>)</p>

  <p><strong>Interests:</strong>
  <% if (p.getInterests() != null) {
        for (String i : p.getInterests()) { %>
            <%= i %><% if (!i.equals(p.getInterests()[p.getInterests().length-1])) out.print(", "); %>
  <%  }} else { %> None <% } %></p>

  <p style="text-align:center;"><a href="<%= request.getContextPath() %>/admin/person/list">← Back to List</a></p>
</div>

</body>
</html>
