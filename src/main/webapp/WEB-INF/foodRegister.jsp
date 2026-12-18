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
	<p class="success">${requestScope.successMessage}</p>
	<p class="error">${errorMessage}</p>
	<form action="FoodRegister" method="post">
		
		<p>
		食品名<br>
		<input type="text" id="foodname" name="foodname" class="textbox" value="${foodname}">
		</p>
		<p>
		賞味期限<br>
		<input type="date" id="deadline" name="deadline" value="${deadline}">
		</p>
		<p>
		数量（任意）<br>
		<input type="number" id="quantity" name="quantity" min="0.01" step="0.01" value="${quantity}">
		<select id="unit" name="unit">
			<option value="">選択してください</option>
			<option value="g"
		        ${unit== 'g' ? 'selected' : ''}>
		        g</option>
			<option value="kg"
		        ${unit == 'kg' ? 'selected' : ''}>
		        kg</option>
			<option value="ml"
		        ${unit == 'ml' ? 'selected' : ''}>mL
		        </option>
			<option value="l"
		        ${unit == 'l' ? 'selected' : ''}>
		        L</option>
			<option value="個"
		        ${unit == '個' ? 'selected' : ''}>個</option>
		</select>
		</p>
		<p>
		保管場所（任意）<br>
		<select id="storage" name="storage">
		    <option value="">選択してください</option>
		    <option value="冷蔵庫"
		        ${storage == '冷蔵庫' ? 'selected' : ''}>
		        冷蔵庫
		    </option>
		    <option value="冷凍庫"
		        ${storage == '冷凍庫' ? 'selected' : ''}>
		        冷凍庫
		    </option>
		    <option value="常温"
		        ${storage == '常温' ? 'selected' : ''}>
		        常温
		    </option>
		    <option value="その他"
		        ${storage == 'その他' ? 'selected' : ''}>
		        その他
		    </option>
		
		</select>
        </p>
        
        <p id="storageOtherArea">
		    その他の保管場所<br>
		    <input type="text"
		           id="storageOther"
		           name="storageOther"
		           maxlength="100"
		           placeholder="例：キッチンの棚"
		           value="${storageOther}">
		</p>
		<p>
		メモ（任意）<br>
		<textarea id="memo" name="memo" class="textbox">${memo}</textarea>
		</p>
		<input type="submit" value="登録">
	</form>
	
	<p>
    <a href="${pageContext.request.contextPath}/Index">
        食品一覧に戻る
    </a>
</p>
	
</main>

<script>
    const storage = document.getElementById("storage");
    const storageOtherArea =
        document.getElementById("storageOtherArea");
    const storageOther =
        document.getElementById("storageOther");

    function updateStorageOther() {

        if (storage.value === "その他") {

            storageOtherArea.style.display = "block";
            storageOther.disabled = false;

        } else {

            storageOtherArea.style.display = "none";
            storageOther.disabled = true;

        }
    }

    storage.addEventListener("change", updateStorageOther);

    updateStorageOther();
</script>

</body>
</html>