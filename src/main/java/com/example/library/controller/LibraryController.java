
package com.example.library.controller;

import org.springframework.web.bind.annotation.*;
import com.example.library.model.Book;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to Online Library System";
    }

    @GetMapping("/count")
    public int count(){
        return 100;
    }

    @GetMapping("/price")
    public double price(){
        return 499.99;
    }

    @GetMapping("/books")
    public List<String> books(){
        List<String> list = new ArrayList<>();
        list.add("Java Programming");
        list.add("Spring Boot Guide");
        list.add("Data Structures");
        return list;
    }

    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id){
        return "Book details for ID: " + id;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title){
        return "Searching for book: " + title;
    }

    @GetMapping("/author/{name}")
    public String author(@PathVariable String name){
        return "Books written by: " + name;
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book){
        bookList.add(book);
        return "Book added successfully";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks(){
        return bookList;
    }
}
