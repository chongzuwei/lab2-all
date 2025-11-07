<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Dashboard</title></head>
<body>
  <h2>Welcome, ${sessionScope.username}!</h2>

  <c:if test="${not empty welcomeMessage}">
    <div class="welcome">${welcomeMessage}</div>
  </c:if>

  <c:choose>
    <c:when test="${sessionScope.userrole == 'admin'}">
      <p>You are an admin.</p>
      <a href="admin">Admin Dashboard</a>
    </c:when>
    <c:otherwise>
      <p>You are a user.</p>
      <a href="form.jsp">Go to BMI Module</a>
    </c:otherwise>
  </c:choose>

  <br/><br/>
  <a href="profile">Profile</a> |
  <a href="logout">Logout</a>
</body>
</html>
