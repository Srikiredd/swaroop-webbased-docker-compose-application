package com.swaroop.web;

import com.swaroop.model.Books;
import com.swaroop.repo.IBookRepo;
import com.swaroop.service.IBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class bookController {
    @Autowired
    private IBookService service;
    private IBookRepo repo;

    @GetMapping("/get/AllBooks")
    public ResponseEntity<List<Books>> getAllUsers(){
        List<Books> brk=service.GetAllBooks();
        return new ResponseEntity<>(brk, HttpStatus.OK);
    }
    @PostMapping("AddBooks")
    public ResponseEntity<String> AddAllBooks(@RequestBody Books books){
        String result= service.RegisterBooks(books);
        return new ResponseEntity<String>(result,HttpStatus.CREATED);
    }
    @GetMapping("/Get/Dummydata")//------------> this is used to test the volumes in the data
    public void getDummyData(){
        Books boo=new Books();
        boo.setBookname("Shathakamadhuri");
        boo.setPublishedBy("Mahakavivemana");
        repo.save(boo);
    }
}
