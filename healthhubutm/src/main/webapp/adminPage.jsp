<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Admin Page</title></head>
<body>
  <h2>All Users</h2>
  <table border="1">
    <tr><th>Username</th><th>Role</th></tr>
    <c:forEach var="u" items="${userList}">
      <tr>
        <td>${u.username}</td>
        <td>${u.role}</td>
      </tr>
    </c:forEach>
  </table>

  <a href="dashboard.jsp">Back</a>
</body></html>
