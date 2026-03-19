<%-- 
    Document   : MyExam
    Created on : Mar 19, 2026, 8:46:32 PM
    Author     : NCPC
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    
    
    
    <body>
        <form method="POST" action="main">
            a: <input type="text" name="a" value="" id="txta"/> <br>
            b: <input type="text" name="b" value="" id="txtb"/> <br>
            Result: <input type="text" name="result" value="${requestScope.res}" id="txtOutput"/> <br>
            <input type="submit" value="SHOW PRIME" id="btnSum"/> <br>
        </form>
            
        <div id="txtError">${requestScope.msgError}</div>    
        List: <br>
        <table border="1">
            <thead>
                <tr>
                    <th>a</th>
                    <th>b</th>
                    <th>Result</th>
                </tr>
            </thead>
            <tbody>
                <%  int index = 1;  %>   
                <c:forEach var="item" items="${sessionScope.resList}" varStatus="loop">
                <tr>
                    <td id="td_${loop.count}_1">${item.getA()}</td>
                    <td id="td_${loop.count}_2">${item.getB()}</td>
                    <td id="td_${loop.count}_3">${item.getResult()}</td>
                </tr>
                <%  index++;  %>  
                </c:forEach>
            </tbody>
        </table>

    </body>
</html>
