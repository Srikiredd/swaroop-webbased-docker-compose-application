package com.swaroop.service;
import com.swaroop.model.Books;

import java.util.List;

public interface IBookService {

    String RegisterBooks(Books books);
    List<Books>GetAllBooks();

}
