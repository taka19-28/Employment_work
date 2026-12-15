package controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.FoodDao;
import model.Food;
import util.DBConnection;

@WebServlet("/FoodRegister")
public class FoodRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try (Connection conn = DBConnection.getConnection()) {

	        System.out.println("データベース接続成功！");

	    } catch (SQLException e) {

	        System.out.println("データベース接続失敗");
	        e.printStackTrace();

	    }

		Food food = new Food();
		
		food.setFoodName("牛乳(仮)");
		food.setExpirationDate(LocalDate.of(2026, 12, 25));
		
		FoodDao dao = new FoodDao();
		
		try {
		    int result = dao.insert(food);

		    System.out.println("登録件数：" + result);

		} catch (SQLException e) {
		    e.printStackTrace();
		}
		
		RequestDispatcher dispatcher
		= request.getRequestDispatcher("WEB-INF/foodRegister.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		
		String foodname = request.getParameter("foodname");
		String deadline = request.getParameter("deadline");
		String quantity = request.getParameter("quantity");
		String storage = request.getParameter("storage");
		String memo = request.getParameter("memo");
		String unit = request.getParameter("unit");
		

		if (foodname == null || foodname.isBlank()) {

		    request.setAttribute("errorMessage", "食品名を入力してください");

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);

		    return;
		}
		
		if (deadline == null || deadline.isBlank()) {
			request.setAttribute("errorMessage", "賞味期限を入力してください");

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);

		    return;
		}
		
		LocalDate deadlineDate;
		BigDecimal quantityValue = null;

		
		if (quantity != null && !quantity.isBlank()) {
		    try {
		        quantityValue = new BigDecimal(quantity);
		    } catch (NumberFormatException e) {
		        request.setAttribute("errorMessage",
		                "数量の形式が正しくありません");

		        request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		               .forward(request, response);

		        return;
		    }
		}
		
		if (quantityValue != null
		        && quantityValue.compareTo(BigDecimal.ZERO) <= 0) {

			request.setAttribute("errorMessage", "数量は0より大きい値を入力してください");

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);

		    return;
		}
		
		try {
		    deadlineDate = LocalDate.parse(deadline);;

		} catch (DateTimeParseException e) {
			request.setAttribute("errorMessage", "賞味期限の形式が正しくありません");

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);

		    return;
		}
		
		request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
	       .forward(request, response);
	}

}
