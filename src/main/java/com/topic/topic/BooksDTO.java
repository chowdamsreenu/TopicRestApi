package com.topic.topic;

public class BooksDTO {
	
	public BooksDTO(String bookId, String bookName, Double bookPrice) {
		BookId = bookId;
		BookName = bookName;
		BookPrice = bookPrice;
	}
	public String getBookName() {
		return BookName;
	}
	public void setBookName(String bookName) {
		BookName = bookName;
	}
	public Double getBookPrice() {
		return BookPrice;
	}
	public void setBookPrice(Double bookPrice) {
		BookPrice = bookPrice;
	}
	public String getBookId() {
		return BookId;
	}
	public void setBookId(String bookId) {
		BookId = bookId;
	}
	private String BookName;
	private Double BookPrice;
	private String BookId;

}
