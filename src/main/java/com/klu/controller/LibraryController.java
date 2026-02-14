package com.klu.controller;

import com.klu.model.Book;
import com.klu.repo.BookRepo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/library")   // Base URL → http://localhost:8081/library
public class LibraryController {

    private final BookRepo repo;

    // Constructor Injection
    public LibraryController(BookRepo repo) {
        this.repo = repo;
    }

    // ✅ INSERT BOOK
    // POST http://localhost:8081/library/addbook
    @PostMapping("/addbook")
    public Book addBook(@RequestBody Book book) {
        return repo.save(book);
    }

    // ✅ VIEW ALL BOOKS
    // GET http://localhost:8081/library/viewbooks
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return repo.findAll();
    }

    // ✅ FIND BOOK BY ID
    // GET http://localhost:8081/library/book/1
    @GetMapping("/book/{id}")
    public Book getBook(@PathVariable Integer id) {
        return repo.findById(id).orElse(null);
    }

    // ✅ UPDATE BOOK
    // PUT http://localhost:8081/library/update/1
    @PutMapping("/update/{id}")
    public Book updateBook(@PathVariable Integer id, @RequestBody Book book) {
        book.setId(id);
        return repo.save(book);
    }

    // ✅ DELETE BOOK
    // DELETE http://localhost:8081/library/delete/1
    @DeleteMapping("/delete/{id}")
    public String deleteBook(@PathVariable Integer id) {
        repo.deleteById(id);
        return "Book Deleted Successfully";
    }
}
