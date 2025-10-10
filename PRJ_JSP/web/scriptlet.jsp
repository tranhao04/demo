<%-- 
    Document   : scriptlet
    Created on : Oct 3, 2025, 11:13:27 AM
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
        <h2>Demo: JSP Scriptlet</h2>
        
        <%
            String name = request.getParameter("name");
            if(name == null || name.trim().equals("")){
                name = "Khách ghé thăm";
            }
            java.util.Date now = new java.util.Date();
            out.println("<p> Xin chào, "+ name +"</p>");
            out.println("<p>Thời gian truy cập: " + now.toLocaleString() +"</p>");
        %>
        
        <hr>
        <h3>Gợi ý sử dụng</h3>
        <p>Truy cập với tham số: 
            <a href ="scriptlet.jsp?name=haotna">scriptlet.jsp</a>
        </p>
    </body>
</html>
