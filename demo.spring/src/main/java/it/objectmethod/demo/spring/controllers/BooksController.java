package it.objectmethod.demo.spring.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import it.objectmethod.demo.spring.models.Book;
import it.objectmethod.demo.spring.services.BooksService;
import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BooksController {
	@Autowired
	private BooksService booksService;

	@GetMapping("/all")
	public List<Book> getAllBooks() {
		return booksService.getAllBooks();
	}

	@GetMapping("/get/{id}")
	public Optional<Book> getOneBook(@PathVariable Long id) {
		return booksService.getOneBook(id);
	}

	@PostMapping("/add")
	public Book addNewBook(@RequestBody Book book) {
		return booksService.addNewBook(book);
	}

	@GetMapping("/isbn/{isbn}")
	public Optional<Book> getBookByIsbn(@PathVariable String isbn) {
		return booksService.getBookByIsbn(isbn);
	}

	@GetMapping("/availability/{id}")
	public String getBookAvailability(@PathVariable Long id) {
		return booksService.getBookAvailability(id);
	}
}
