package controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Food;
import service.FoodService;

@WebServlet("/FoodRegister")
public class FoodRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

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
		
		try {
		    deadlineDate = LocalDate.parse(deadline);

		} catch (DateTimeParseException e) {
			request.setAttribute("errorMessage", "賞味期限の形式が正しくありません");

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);

		    return;
		}
		
		Food food = new Food();

		food.setFoodName(foodname);
		food.setExpirationDate(deadlineDate);
		food.setQuantity(quantityValue);
		food.setUnit(unit);
		food.setStorage(storage);
		food.setMemo(memo);
		
		FoodService service = new FoodService();

		try {

		    int result = service.register(food);

		    System.out.println("登録件数：" + result);

		    response.sendRedirect(
		            request.getContextPath() + "/FoodRegister");

		} catch (IllegalArgumentException e) {

		    request.setAttribute("errorMessage", e.getMessage());

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);

		} catch (SQLException e) {

		    e.printStackTrace();

		    request.setAttribute("errorMessage",
		            "食品の登録に失敗しました");

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);
		}
	}

}
