package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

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
	
	public List<Food> findAll() throws SQLException {
		
		List<Food> foods = new ArrayList<>();
		
		String sql = """
				SELECT food_id, food_name, expiration_date, quantity,
				unit, storage, storage_other, memo
				FROM foods
				ORDER BY expiration_date ASC, food_id ASC""";
		
		try (Connection conn = DBConnection.getConnection();
		         PreparedStatement ps = conn.prepareStatement(sql);
		         ResultSet rs = ps.executeQuery()) {

		        while (rs.next()) {

		            Food food = new Food();

		            food.setFoodId(rs.getInt("food_id"));
		            food.setFoodName(rs.getString("food_name"));
		            food.setExpirationDate(
		                rs.getDate("expiration_date").toLocalDate());
		            food.setQuantity(rs.getBigDecimal("quantity"));
		            food.setUnit(rs.getString("unit"));
		            food.setStorage(rs.getString("storage"));
		            food.setStorageOther(rs.getString("storage_other"));
		            food.setMemo(rs.getString("memo"));

		            foods.add(food);
		        }
		    }

		return foods;
		
	}
	
}
