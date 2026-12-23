package com.Book1;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BookUser {
	 @Value("12")
	String bookId;
	 @Value("Anmol")
	 String bookName;
	 @Value("Anmol Shakya")
	 String authorName;
	
	 
	 public String getBookId() {
		 return bookId;
	 }
	 public void setBookId(String bookId) {
		 this.bookId = bookId;
	 }
	 public String getBookName() {
		 return bookName;
	 }
	 public void setBookName(String bookName) {
		 this.bookName = bookName;
	 }
	 public String getAuthorName() {
		 return authorName;
	 }
	 public void setAuthorName(String authorName) {
		 this.authorName = authorName;
	 }
	 @Override
	 public String toString() {
		return "BookUser [bookId=" + bookId + ", bookName=" + bookName + ", authorName=" + authorName + "]";
	 }
	 
	 @PostConstruct
		public void entry()
		{
			System.out.println("Book object bean created");
		}
		@PreDestroy
		public void exit()
		{
			System.out.println("Book object bean destroying");
		}
		
}
