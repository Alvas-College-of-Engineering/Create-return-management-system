<%@ page import="java.util.*" %>

<html>
<body>
<h2>Return Management</h2>

<form method="post">
    Return ID: <input type="text" name="rid"><br>
    Product ID: <input type="text" name="pid"><br>
    Quantity: <input type="text" name="qty"><br>
    <input type="submit" value="Submit">
</form>

<%
String rid = request.getParameter("rid");
String pid = request.getParameter("pid");
String qty = request.getParameter("qty");

if(rid != null && pid != null && qty != null){
    out.println("Return Requested Successfully<br>");
    out.println("Return ID: " + rid);
}
%>

</body>
</html>