package service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import dao.FoodDao;
import model.Food;

public class FoodService {
	
	private final FoodDao dao = new FoodDao();
	
	public int register(Food food) throws SQLException
	{
		
		
		// 必須入力チェック
		if (food.getFoodName() == null
		        || food.getFoodName().isBlank()) {

		    throw new IllegalArgumentException(
		        "食品名を入力してください");
		}

		if (food.getExpirationDate() == null) {
		    throw new IllegalArgumentException(
		        "賞味期限を入力してください");
		}
		
		// データ整形
		food.setFoodName(food.getFoodName().strip());
	    food.setUnit(blankToNull(food.getUnit()));
	    food.setStorage(blankToNull(food.getStorage()));
	    food.setStorageOther(blankToNull(food.getStorageOther()));
	    food.setMemo(blankToNull(food.getMemo()));
	    
	 // 「その他」以外の場合は自由入力の値を保存しない
	    if (!"その他".equals(food.getStorage())) {
	        food.setStorageOther(null);
	    }
		
		// 数量チェック
		validateQuantity(food.getQuantity());
		
		validateLength(food.getFoodName(), 100, "食品名");
	    validateLength(food.getUnit(), 10, "単位");
	    validateLength(food.getStorage(), 100, "保存場所");
	    validateLength(food.getStorageOther(), 100, "その他の保存場所");
		
		return dao.insert(food);
	}
	
	static void validateQuantity(BigDecimal quantity) {

	    BigDecimal maxQuantity = new BigDecimal("99999999.99");

	    if (quantity != null) {

	        if (quantity.compareTo(BigDecimal.ZERO) <= 0) {
	            throw new IllegalArgumentException(
	                "数量は0より大きい値を入力してください");
	        }

	        if (quantity.compareTo(maxQuantity) > 0) {
	            throw new IllegalArgumentException(
	                "数量は99999999.99以下で入力してください");
	        }

	        if (quantity.stripTrailingZeros().scale() > 2) {
	            throw new IllegalArgumentException(
	                "数量は小数第2位までで入力してください");
	        }
	    }
	}
	
	private void validateLength(String value, int maxLength, String fieldName) {

	    if (value != null && value.length() > maxLength) {

	        throw new IllegalArgumentException(
	            fieldName + "は" + maxLength
	            + "文字以内で入力してください");
	    }
	}
	
	private String blankToNull(String value) {

	    if (value == null || value.isBlank()) {
	        return null;
	    }

	    return value.strip();
	}
	
	public List<Food> getFoodList() throws SQLException {

	    return dao.findAll();

	}
	
}
