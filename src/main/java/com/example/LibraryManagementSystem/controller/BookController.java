package com.example.LibraryManagementSystem.controller;

import com.example.LibraryManagementSystem.model.Book;
import com.example.LibraryManagementSystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {

    @Autowired
    BookService bookService;
    @GetMapping("/books")
    public String listBooks(@RequestParam(value="keyword", required =false) String keyword , Model model ){
        if(keyword!=null && !keyword.isEmpty() ){
            model.addAttribute("books",bookService.searchBooks(keyword));
        }
        else{
            model.addAttribute("books",bookService.getAllBooks());
        }

        model.addAttribute("keyword",keyword);
        return "books";
    }

    @GetMapping("/books/new")
        public String createBookForm(Model model){
            model.addAttribute("book",new Book());
            return "create_book";
        }

    @PostMapping("/books")
    public String saveBook(@ModelAttribute Book book){
        bookService.saveBook(book);
        return  "redirect:/books";
    }

    @GetMapping("/books/edit/{id}")
    public String editBookForm(@PathVariable int id,Model model){
        model.addAttribute("book",bookService.getBookById(id));
        return "edit_book";
    }


    @PostMapping("/books/{id}")
    public String updateBook(@PathVariable int id, @ModelAttribute Book book){
        Book existingBook = bookService.getBookById(id);
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setPublishedYear(book.getPublishedYear());
        existingBook.setAvailable(book.isAvailable());


        bookService.saveBook(existingBook);
        return "redirect:/books";
    }

    @GetMapping("/books/{id}")
    public String deleteBook(@PathVariable int id){
        bookService.deleteBookById(id);
        return "redirect:/books";
    }

}
