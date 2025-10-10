<%-- 
    Document   : exp
    Created on : Oct 3, 2025, 11:01:11 AM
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
        <h2>Demo: JSP Expression</h2>
        <%!
            String name = new String("JSP World");
            public String getName(){
                return name;
            }
            public int add(int a, int b){
                return a + b;
            }
        %>
        <h3>In giá trị trực tiếp bằng Expression</h3>
        <p>Xin chào <b><%= name %></b></p>
        <h3>Gọi phương thức từ Expression</h3>
        <p>Kết quả từ hàm getName() <b><%= getName() %></b></p>
        <h3>Biểu thức tính toán</h3>
        <p>5 + 7 = <b><%= add(5, 7) %></b></p>
        <h3>Biểu thức kết hợp với HTML</h3>
        <p>Hôm nay là <i><%= new java.util.Date() %></i></p>
    </body>
</html>
