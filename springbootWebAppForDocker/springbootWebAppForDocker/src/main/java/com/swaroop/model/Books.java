package com.swaroop.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Books {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer bookCount;
    private String bookname;
    private String publishedBy;

    public Books(Integer bookCount) {
        this.bookCount = bookCount;
    }

    public Integer getBookCount() {
        return bookCount;
    }

    public void setBookCount(Integer bookCount) {
        this.bookCount = bookCount;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public String getPublishedBy() {
        return publishedBy;
    }

    public void setPublishedBy(String publishedBy) {
        this.publishedBy = publishedBy;
    }


   public Books(){
        super();

   }

    @Override
    public String toString() {
        return "Books{" +
                "bookCount=" + bookCount +
                ", bookname='" + bookname + '\'' +
                ", publishedBy='" + publishedBy + '\'' +
                '}';
    }
}
