<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.example.healthhub.model.Person" %>
<%
    List<Person> persons = (List<Person>) request.getAttribute("persons");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Member List</title>
<style>
  body { font-family: Arial; background-color: #f7f9fc; padding: 40px; }
  table { width: 80%; margin: auto; border-collapse: collapse; background: #fff; }
  th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
  th { background-color: #007bff; color: white; }
  tr:nth-child(even) { background-color: #f2f2f2; }
  a, button { text-decoration: none; color: #007bff; }
  form { display: inline; }
</style>
</head>
<body>

<h2 style="text-align:center;">Admin: Member List</h2>
<table>
  <tr>
    <th>ID</th>
    <th>Name</th>
    <th>Gender</th>
    <th>BMI</th>
    <th>Action</th>
  </tr>
  <%
      for (int i = 0; i < persons.size(); i++) {
          Person p = persons.get(i);
  %>
  <tr>
    <td><%= i %></td>
    <td><%= p.getName() %></td>
    <td><%= p.getGender() %></td>
    <td><%= String.format("%.2f", p.getBmi()) %></td>
    <td>
      <a href="<%= request.getContextPath() %>/admin/person/view?id=<%= i %>">View</a> |
      <form action="<%= request.getContextPath() %>/admin/person/delete" method="post" style="display:inline;">
        <input type="hidden" name="id" value="<%= i %>">
        <button type="submit" onclick="return confirm('Delete this record?')">Delete</button>
      </form>
    </td>
  </tr>
  <% } %>
</table>

</body>
</html>
