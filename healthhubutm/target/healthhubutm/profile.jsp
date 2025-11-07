<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>Profile</title></head>
<body>
  <h2>Profile</h2>
  <p><strong>Username:</strong> ${sessionScope.username}</p>
  <p><strong>Role:</strong> ${sessionScope.userrole}</p>
  <a href="dashboard.jsp">Back</a>
</body></html>
