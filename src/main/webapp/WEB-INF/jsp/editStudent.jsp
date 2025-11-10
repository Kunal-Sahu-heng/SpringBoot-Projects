<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head><title>Edit Student</title></head>
<body>
<h2>Edit Student</h2>
<form action="updateStudent"method="post">
<input type="hidden" name="id" value="${students.id}"/>
 Name: <input type="text" name="name" value="${students.name}"/><br><br>
    Stream: <input type="text" name="stream" value="${students.stream}"/><br><br>
    <input type="submit" value="Update"/>
</body>
</html>