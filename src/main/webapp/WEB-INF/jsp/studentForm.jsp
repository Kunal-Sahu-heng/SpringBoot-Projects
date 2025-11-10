<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
<title>My JSP Page</title>
</head>
<body>
<form action="student_form" method="post">
    <input contentType="text" name="id" placeholder="Enter your id"><br><br>
    <input type="text" name="name" placeholder="Enter your name"><br><br>
    <input type="text" name="stream" placeholder="Enter your stream"><br><br>
    <input type="submit" value="submit">
     <input type="submit" value="viewAllStudent" formaction="getAll" formmethod="get">
</form>
</body>
</html>
