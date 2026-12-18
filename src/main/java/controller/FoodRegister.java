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
import jakarta.servlet.http.HttpSession;

import model.Food;
import service.FoodService;

@WebServlet("/FoodRegister")
public class FoodRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		    if (session != null) {

		        String successMessage =
		            (String) session.getAttribute("successMessage");

		        if (successMessage != null) {

		            request.setAttribute(
		                "successMessage", successMessage);

		            session.removeAttribute("successMessage");
		        }
		    }

	    RequestDispatcher dispatcher =
	        request.getRequestDispatcher("/WEB-INF/foodRegister.jsp");

	    dispatcher.forward(request, response);
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		
		String foodname = request.getParameter("foodname");
		String deadline = request.getParameter("deadline");
		String quantity = request.getParameter("quantity");
		String storage = request.getParameter("storage");
		String storageOther = request.getParameter("storageOther");
		String memo = request.getParameter("memo");
		String unit = request.getParameter("unit");
		
		// 入力内容の保持
		request.setAttribute("foodname", escapeHtml(foodname));
		request.setAttribute("deadline", escapeHtml(deadline));
		request.setAttribute("quantity", escapeHtml(quantity));
		request.setAttribute("unit", unit);
		request.setAttribute("storage", storage);
		request.setAttribute("storageOther", escapeHtml(storageOther));
		request.setAttribute("memo", escapeHtml(memo));
		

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
		food.setStorageOther(storageOther);
		food.setMemo(memo);
		
		FoodService service = new FoodService();

		try {

		    int result = service.register(food);

		    System.out.println("登録件数：" + result);

		    if (result == 1) {

		        request.getSession().setAttribute(
		            "successMessage", "食品を登録しました。");

		        response.sendRedirect(
		            request.getContextPath() + "/FoodRegister");

		        return;
		    }

		    request.setAttribute("errorMessage",
		            "食品を登録できませんでした。");

		    request.getRequestDispatcher("/WEB-INF/foodRegister.jsp")
		           .forward(request, response);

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
	
	private String escapeHtml(String value) {

	    if (value == null) {
	        return "";
	    }

	    return value.replace("&", "&amp;")
	                .replace("<", "&lt;")
	                .replace(">", "&gt;")
	                .replace("\"", "&quot;")
	                .replace("'", "&#39;");
	}

}
