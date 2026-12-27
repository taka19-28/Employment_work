package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Food;
import service.FoodService;

/**
 * Servlet implementation class index
 */
@WebServlet("/Index")
public class Index extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		FoodService service = new FoodService();

		try {
		    List<Food> foods = service.getFoodList();

		    request.setAttribute("foods", foods);

		} catch (SQLException e) {
		    e.printStackTrace();

		    request.setAttribute("errorMessage",
		            "食品一覧の取得に失敗しました");
		}
		
		RequestDispatcher dispatcher
		= request.getRequestDispatcher("/WEB-INF/index.jsp");
		dispatcher.forward(request, response);
	}

}
