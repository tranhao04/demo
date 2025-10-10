<%-- 
    Document   : contentType
    Created on : Oct 3, 2025, 11:31:39 AM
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
        <h1>kết quả từ JSP</h1>
        <%
            String name = request.getParameter("username");
            if(name == null || name.trim().equals("")){
                out.println("<p style='color:red;'>! Bạn chưa nhập tên.Vui lòng quay lại và thử lại.</p>");
            }else{
                out.println("<h3>Xin chào "+ name +"</h3>");
                out.println("<p>Chào mừng bạn đến với thế giới JSP</p>");
            }
        %>
        <p><a href="direction.jsp">Quay lại trang nhập</p>
    </body>
</html>
