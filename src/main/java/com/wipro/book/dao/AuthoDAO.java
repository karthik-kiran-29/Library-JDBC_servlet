package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthoDAO {

	public AuthorBean getAuthor(int authorCode) {
		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM Author_tbl WHERE author_code = ?");

			ps.setInt(1, authorCode);

			ResultSet rs = ps.executeQuery();


			if(rs.next()) {
				AuthorBean author = new AuthorBean();

				author.setAuthorCode(authorCode);
				author.setAuthorName(rs.getString("Author_Name"));
				author.setContactNo(rs.getLong("context_no"));

				System.out.println("getAuthorCode - " + author.toString());

				return author;

			}
			return null;
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public AuthorBean getAuthor(String authorName) {
		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM Author_tbl WHERE author_name = ?");

			ps.setString(1, authorName);

			ResultSet rs = ps.executeQuery();


			if(rs.next()) {
				AuthorBean author = new AuthorBean();

				author.setAuthorCode(rs.getInt("Author_Code"));
				author.setAuthorName(rs.getString("Author_Name"));
				author.setContactNo(rs.getLong("context_no"));

				System.out.println("getAuthorName - " + author.toString());

				return author;

			}
			return null;
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
