package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

import model.Food;
import util.DBConnection;
public class FoodDao {
	
	public int insert(Food food) throws SQLException {
		
		String sql = "INSERT INTO foods"
				+ "(food_name, expiration_date, quantity,"
				+ "unit, storage, storage_other, memo)"
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
		
		try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, food.getFoodName());
	            ps.setDate(2, Date.valueOf(food.getExpirationDate()));
	            if (food.getQuantity() == null) {
	                ps.setNull(3, Types.DECIMAL);
	            } else {
	                ps.setBigDecimal(3, food.getQuantity());
	            }
	            ps.setString(4, food.getUnit());
	            ps.setString(5, food.getStorage());
	            ps.setString(6, food.getStorageOther());
	            ps.setString(7, food.getMemo());
	            

	            return ps.executeUpdate();
	    }
	}
	
}
