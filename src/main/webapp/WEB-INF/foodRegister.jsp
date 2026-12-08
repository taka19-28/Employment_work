<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodKeeper_食品登録</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
	<header>
		<a href="Index"><h1>FoodKeeper</h1></a>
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
		<form action="Register" method="post">
		<h2>食品登録</h2>
		<p>
		食品名<br>
		<input type="text" id="foodname" class="textbox" required>
		</p>
		<p>
		賞味期限<br>
		<input type="date" id="deadline" required>
		</p>
		<p>
		数量<br>
		<input type="number" id="quantity">
		</p>
		<p>
		メモ<br>
		<input type="test" id="memo" class="textbox">
		</p>
		<input type="submit" value="登録">
	</form>
	</main>
</body>
</html>