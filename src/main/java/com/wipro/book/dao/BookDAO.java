package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {

	public int createBook(BookBean bookbean) {
		try {
			Connection con =  DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("INSERT INTO book_tbl Value(?,?,?,?,?)");

			ps.setString(1, bookbean.getIsbn());
			ps.setString(2,bookbean.getBookName());
			ps.setString(3, String.valueOf(bookbean.getBookType()));
			ps.setInt(4,bookbean.getAuthor().getAuthorCode());
			ps.setInt(5, (int)bookbean.getCost());

			if(ps.executeUpdate() > 0) {
				return 1;
			}

			return 0;


		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	public BookBean fetchBook(String isbn) {
		try {
			Connection con =  DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT * from book_tbl join author_tbl using (Author_code) where isbn =  ?");

			ps.setString(1, isbn);

			ResultSet rs = ps.executeQuery();

			if(!rs.next()) {
				return null;
			}

			AuthorBean author = new AuthorBean();

			author.setAuthorCode(rs.getInt("Author_Code"));
			author.setAuthorName(rs.getString("Author_Name"));
			author.setContactNo(rs.getLong("context_no"));

			BookBean book = new BookBean();

			book.setAuthor(author);
			book.setBookName(rs.getString("Book_title"));
			book.setBookType(rs.getString("BOOK_TYPE").charAt(0));
			book.setCost(rs.getInt("Book_cost"));
			book.setIsbn(isbn);
			
			System.out.println(book.toString());

			return book;

		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
