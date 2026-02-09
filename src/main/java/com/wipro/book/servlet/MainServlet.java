package com.wipro.book.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthoDAO;
import com.wipro.book.service.Administrator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MainServlet
 */
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	Administrator admin = new Administrator();
	AuthoDAO auther = new AuthoDAO();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String operation = request.getParameter("operation");

		if ("add".equals(operation)) {
			String result = addBook(request);

			if(result.equals("SUCCESS")) {
				response.sendRedirect("success.html");
			}else if(result.equals("INVALID")) {
				response.sendRedirect("invalid.html");
			}else if(result.equals("FAILURE")) {
				response.sendRedirect("failure.html");
			}
		}else if ("view".equals(operation)) {
			String isbn = request.getParameter("value");

			response.setContentType("text/html");

			PrintWriter out = response.getWriter();
			
			BookBean book = admin.viewBook(isbn);

			if (book != null) {
			    out.print("<h1>" + book.toString() + "</h1>");
			} else {
			    out.print("<h1>Book Not Found</h1>");
			}

		}


	}

	public String addBook(HttpServletRequest request) {
		String isbn = request.getParameter("isbn");
		String BookName = request.getParameter("BookName");
		char bookType = request.getParameter("BookType").charAt(0);
		String authorName = request.getParameter("AuthorName");
		String BookCost = request.getParameter("BookCost");

		BookBean bookbean = new BookBean();

		bookbean.setIsbn(isbn);
		bookbean.setBookName(BookName);
		bookbean.setBookType(bookType);
		bookbean.setCost(Float.parseFloat(BookCost));
		
		AuthorBean author = auther.getAuthor(authorName);

		if (author == null) {
		    return "INVALID";
		}

		bookbean.setAuthor(author);


		String result = admin.addBook(bookbean);
		return result;



	}

	public BookBean viewBook(String isbn) {
		return admin.viewBook(isbn);
	}

}
