package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;

public class Administrator {

	public String addBook(BookBean bookBean) {
		    BookDAO bookdao = new BookDAO();
		    if (bookBean == null || bookBean.getIsbn() == null || bookBean.getIsbn().isEmpty() || bookBean.getBookName() == null || bookBean.getBookName().isEmpty() || bookBean.getBookType() == ' ' || bookBean.getCost() <= 0 || bookBean.getAuthor() == null || bookBean.getAuthor().getAuthorName() == null || bookBean.getAuthor().getAuthorName().isEmpty()) {
		    	    return "INVALID";
		    	}


			int result = bookdao.createBook(bookBean);

			if(result==1) {
				return "SUCCESS";
			}
			return "FAILURE";
	}

	public BookBean viewBook(String isbn) {
		    BookDAO bookdao = new BookDAO();
			return bookdao.fetchBook(isbn);
	}
}
