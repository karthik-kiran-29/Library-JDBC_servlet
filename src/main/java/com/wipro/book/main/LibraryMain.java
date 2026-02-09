package com.wipro.book.main;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthoDAO;
import com.wipro.book.dao.BookDAO;

public class LibraryMain {
	public static void main(String[] args) {
		AuthoDAO auth = new AuthoDAO();

		auth.getAuthor(1);
		auth.getAuthor("R K Narayan");

		BookDAO book = new BookDAO();

		BookBean book1 = book.fetchBook("ISBN002");

		System.out.println(book1.toString());
	}
}
