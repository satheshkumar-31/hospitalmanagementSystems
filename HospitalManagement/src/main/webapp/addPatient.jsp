<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add Patient</h2>

<form action="addPatient" method="post">

    Name: <input type="text" name="name" required><br><br>

    Age: <input type="number" name="age" required><br><br>

    Disease: <input type="text" name="disease" required><br><br>

    Doctor: <input type="text" name="doctor" required><br><br>

    <input type="submit" value="Add Patient">

</form>
</body>
</html>