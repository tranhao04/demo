<%-- 
    Document   : dec
    Created on : Oct 3, 2025, 10:52:34 AM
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
        <%!
            String destin = "Tokyo - Japan";
            public String getDestination(){
                return destin;
            }
            class Circle{
                double radius;
                Circle(double r){radius = r;}
                double getArea(){return Math.PI * radius * radius;}
            }
            Circle a = new Circle(3);
        %>
        <h3>Thông tin từ khai báo</h3>
        <ul>
            <li>Điểm đến <%= getDestination() %></li>
            <li>Bán kính hình tròn <%= a.radius %></li>
            <li>Diện tích hình tròn <%= a.getArea() %></li>
        </ul>

    </body>
</html>
