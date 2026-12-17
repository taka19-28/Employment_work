<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodKeeper_ログイン</title>
</head>
<body>
	<form action="Login" method="post">
		<h2>ログイン</h2>
		<p>
		ユーザー名<br>
		<input type="text" id="username" class="textbox" required>
		</p>
		<p>
		パスワード<br>
		<input type="password" id="pass" class="textbox" required>
		</p>
		<input type="submit">
	</form>
</body>
</html>