<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registered Students</title>
</head>
<body>
<main>
    <h1>Registered students</h1>
    <c:if test="${not empty successMessage}">
        <p role="status"><c:out value="${successMessage}"/></p>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <p role="alert"><c:out value="${errorMessage}"/></p>
    </c:if>
    <form action="${pageContext.request.contextPath}/students" method="get">
        <label for="keyword">Search by name or course</label>
        <input id="keyword" name="keyword" type="search" value="<c:out value='${keyword}'/>">
        <button type="submit">Search</button>
        <c:if test="${not empty keyword}">
            <a href="${pageContext.request.contextPath}/students">Clear search</a>
        </c:if>
    </form>
    <c:if test="${empty errorMessage}">
        <table>
            <thead>
            <tr>
                <th scope="col">Student ID</th>
                <th scope="col">Full name</th>
                <th scope="col">Email</th>
                <th scope="col">Age</th>
                <th scope="col">Course</th>
                <th scope="col">Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="student" items="${students}">
                <tr>
                    <td><c:out value="${student.studentId}"/></td>
                    <td><c:out value="${student.fullName}"/></td>
                    <td><c:out value="${student.email}"/></td>
                    <td><c:out value="${student.age}"/></td>
                    <td><c:out value="${student.course}"/></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/student-form?id=${student.studentId}">Edit</a>
                        <form action="${pageContext.request.contextPath}/student-delete" method="post">
                            <input type="hidden" name="studentId" value="<c:out value='${student.studentId}'/>">
                            <button type="submit">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty students}">
                <tr>
                    <td colspan="6">
                        <c:choose>
                            <c:when test="${not empty keyword}">No students match that search.</c:when>
                            <c:otherwise>No students have registered yet.</c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </c:if>
    <p><a href="${pageContext.request.contextPath}/register.jsp">Register another student</a></p>
</main>
</body>
</html>
