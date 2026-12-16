<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Edit Student</title>
</head>
<body>
<main>
    <h1>Edit student</h1>
    <c:if test="${not empty errorMessage}">
        <p role="alert"><c:out value="${errorMessage}"/></p>
    </c:if>
    <form action="${pageContext.request.contextPath}/student-update" method="post">
        <input type="hidden" name="studentId" value="<c:out value='${studentId}'/>">
        <p>
            <label for="fullName">Full name</label>
            <input id="fullName" name="fullName" type="text" required maxlength="150"
                   value="<c:out value='${fullName}'/>">
        </p>
        <p>
            <label for="email">Email</label>
            <input id="email" name="email" type="email" required maxlength="254"
                   value="<c:out value='${email}'/>">
        </p>
        <p>
            <label for="age">Age</label>
            <input id="age" name="age" type="number" required min="16" max="100"
                   value="<c:out value='${age}'/>">
        </p>
        <p>
            <label for="course">Course</label>
            <input id="course" name="course" type="text" required maxlength="150"
                   value="<c:out value='${course}'/>">
        </p>
        <button type="submit">Save changes</button>
    </form>
    <p><a href="${pageContext.request.contextPath}/students">Back to students</a></p>
</main>
</body>
</html>
