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
	<h2>食品登録</h2>
	<p class="error">${errorMessage}</p>
	<form action="FoodRegister" method="post">
		
		<p>
		食品名<br>
		<input type="text" id="foodname" name="foodname" class="textbox" >
		</p>
		<p>
		賞味期限<br>
		<input type="date" id="deadline" name="deadline">
		</p>
		<p>
		数量（任意）<br>
		<input type="number" id="quantity" name="quantity" min="0.01" step="0.01">
		<select id="unit" name="unit">
			<option value="" selected>選択してください</option>
			<option value="g">g</option>
			<option value="kg">kg</option>
			<option value="ml">mL</option>
			<option value="l">L</option>
			<option value="個">個</option>
		</select>
		</p>
		<p>
		保管場所（任意）<br>
    		<select id="storage" name="storage">
        <option value="" selected>選択してください</option>
        <option value="冷蔵庫">冷蔵庫</option>
        <option value="冷凍庫">冷凍庫</option>
        <option value="常温">常温</option>
        <option value="その他">その他</option>
    </select>
		</p>
		<p>
		メモ（任意）<br>
		<textarea id="memo" name="memo" class="textbox"></textarea>
		</p>
		<input type="submit" value="登録">
	</form>
	
</main>
</body>
</html>