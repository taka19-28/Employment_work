package controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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
		
		LocalDate deadlineDate = LocalDate.parse(deadline);
		BigDecimal quantityValue = null;

		if (quantity != null && !quantity.isBlank()) {
		    quantityValue = new BigDecimal(quantity);
		}
		
		System.out.println("食品名：" + foodname);
		System.out.println("趣味期限：" + deadlineDate);
		System.out.println("数量：" + quantityValue + unit);
		System.out.println("保管場所：" + storage);
		System.out.println("メモ：" + memo);
		
		request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
	       .forward(request, response);
	}

}
