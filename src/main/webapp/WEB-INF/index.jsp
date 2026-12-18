<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Food" %>
<%!
private String escapeHtml(String value) {

    if (value == null) {
        return "";
    }

    return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
}
%>
<%
@SuppressWarnings("unchecked")
List<Food> foods =
    (List<Food>) request.getAttribute("foods");
%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodKeeper</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
	<header>
		<h1>FoodKeeper</h1>
		<nav class="nav_main">
			<ul>
				<li>
					<a href="FoodRegister">食品登録</a>
				</li>
				<li>
					<a href="FoodHistory">食品履歴</a>
				</li>
			</ul>
		</nav>
	</header>
	<main>
		<p class="error">${errorMessage}</p>

    		<p>登録食品数：${foods.size()}件</p>
    		<table border="1">
		    <tr>
		        <th>食品名</th>
		        <th>賞味期限</th>
		        <th>数量</th>
		        <th>単位</th>
		        <th>保管場所</th>
		    </tr>
		
		    <%
		    if (foods != null) {
		        for (Food food : foods) {
		    %>
		
		    <tr>
		        <td><%= escapeHtml(food.getFoodName()) %></td>
		        <td><%= food.getExpirationDate() %></td>
		        <td><%= food.getQuantity() == null
		                ? "" : food.getQuantity() %></td>
		        <td><%= escapeHtml(food.getUnit()) %></td>
		        <td><%= escapeHtml(food.getStorage()) %></td>
		    </tr>
		
		    <%
		        }
		    }
		    %>
		</table>
	</main>
</body>
</html>