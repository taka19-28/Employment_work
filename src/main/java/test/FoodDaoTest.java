package test;

import java.sql.SQLException;
import java.util.List;

import model.Food;
import service.FoodService;

public class FoodDaoTest {

    public static void main(String[] args) throws SQLException {

    	FoodService service = new FoodService();

    	List<Food> foods = service.getFoodList();

        System.out.println("取得件数：" + foods.size() + "件");

        for (Food food : foods) {

            System.out.println("食品ID：" + food.getFoodId());
            System.out.println("食品名：" + food.getFoodName());
            System.out.println("賞味期限：" + food.getExpirationDate());
            System.out.println("数量：" + food.getQuantity());
            System.out.println("単位：" + food.getUnit());
            System.out.println("保管場所：" + food.getStorage());
            System.out.println("その他：" + food.getStorageOther());
            System.out.println("メモ：" + food.getMemo());

            System.out.println("--------------------");
        }
    }
}