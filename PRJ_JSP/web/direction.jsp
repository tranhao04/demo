<%-- 
    Document   : direction
    Created on : Oct 3, 2025, 11:31:12 AM
    Author     : hao23
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Demo gửi dữ liệu đến trang JSP</h1>
        <form action="contentType.jsp" method="post">
            Nhập tên của bạn: <input type ="text" name="username"/>
            <input type="submit" value="submit"/>
        </form>
    </body>
</html>
