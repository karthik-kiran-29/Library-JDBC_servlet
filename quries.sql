CREATE DATABASE libraryServlet;

USE libraryServlet;

CREATE TABLE Author_tbl(
	Author_code Int PRIMARY KEY,
	Author_Name Varchar(20) NOT NULL,
	Context_no Int
)

INSERT INTO Author_tbl VALUES(1,"Robin Sharma",8800799224),
(2,"R K Narayan",9971935000),
(3,"Puala Coelho",1234567890);

CREATE TABLE Book_Tbl (
	ISBN Varchar(10) PRIMARY KEY,
	Book_title Varchar(10) NOT NULL,
	BOOK_TYPE Char(1) ,
	Author_code Int,
	Book_cost Int NOT NULL,

	FOREIGN KEY (Author_code) REFERENCES Author_tbl(Author_code),
	CHECK (BOOK_TYPE = 'G' OR BOOK_TYPE = 'T')
);