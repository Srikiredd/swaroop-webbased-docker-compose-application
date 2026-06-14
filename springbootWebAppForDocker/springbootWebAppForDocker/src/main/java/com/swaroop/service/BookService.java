package com.swaroop.service;

import com.swaroop.model.Books;
import com.swaroop.repo.IBookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BookService implements IBookService{
    @Autowired
    private IBookRepo repo;
    @Override
    public String RegisterBooks(Books books) {
        Books bk=repo.save(books);

        return "The Books are being registered"+ bk.getBookCount();
    }

    @Override
    public List<Books> GetAllBooks() {
      return repo.findAll();
    }
}
