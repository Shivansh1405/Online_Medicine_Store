<%@ page import="java.sql.*, MyPackage.Database" %>
<html>
<html>
<head>
    <title>Available Medicines - Online Medicine Store</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f0f2f5;
            margin: 0;
            padding: 20px;
        }
        h2 {
            text-align: center;
            color: #333;
        }
        table {
            width: 90%;
            margin: 0 auto;
            border-collapse: collapse;
            background-color: #fff;
            box-shadow: 0px 0px 10px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 12px 15px;
            border-bottom: 1px solid #ddd;
            text-align: center;
        }
        th {
            background-color: #007bff;
            color: white;
        }
        td form {
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 5px;
        }
        input[type="number"] {
            width: 60px;
            padding: 5px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        input[type="submit"] {
            background-color: #28a745;
            color: white;
            border: none;
            padding: 7px 12px;
            border-radius: 5px;
            cursor: pointer;
            font-size: 14px;
        }
        input[type="submit"]:hover {
            background-color: #218838;
        }
        .view-cart {
            display: block;
            text-align: center;
            margin-top: 25px;
        }
        .view-cart a {
            padding: 10px 20px;
            background-color: #ffc107;
            color: #333;
            text-decoration: none;
            border-radius: 6px;
            font-weight: bold;
        }
        .view-cart a:hover {
            background-color: #e0a800;
        }
    </style>
</head>
<body>

<h2>Available Medicines</h2>

<table>
    <tr>
        <th>Name</th>
        <th>Price</th>
        <th>Description</th>
        <th>Expiry</th>
        <th>Stock</th>
        <th>Action</th>
    </tr>

<%
    try (Connection conn = Database.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM medicines")) {

        while (rs.next()) {
%>
    <tr>
        <td><%= rs.getString("name") %></td>
        <td><%= rs.getDouble("price") %></td>
        <td><%= rs.getString("description") %></td>
        <td><%= rs.getString("expirydate") %></td>
        <td><%= rs.getInt("stock") %></td>
        <td>
            <form action="AddToCartServlet" method="post">
                <input type="hidden" name="name" value="<%= rs.getString("name") %>">
                <input type="number" name="quantity" value="1" min="1">
                <input type="submit" value="Add to Cart">
            </form>
        </td>
    </tr>
<%
        }
    } catch (Exception e) {
%>
    <tr><td colspan="6" style="color:red;">Error: <%= e.getMessage() %></td></tr>
<%
    }
%>
</table>

<div class="view-cart">
    <a href="ViewCartServlet"> View Cart</a>
</div>

</body>
</html>
 