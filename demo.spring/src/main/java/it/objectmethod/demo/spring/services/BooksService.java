package it.objectmethod.demo.spring.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.objectmethod.demo.spring.models.Book;
import it.objectmethod.demo.spring.repository.BookRepository;

@Service
public class BooksService {
	@Autowired
	private BookRepository br;

	public List<Book> getAllBooks() {
		return br.findAll();
	}

	public Optional<Book> getOneBook(Long id) {
		return br.findById(id);
	}

	public void removeBook(Long id) {
		br.deleteById(id);
	}

	public void clearList() {
		br.deleteAll();
	}

	public Book addNewBook(Book book) {
		book.setAvailabilityStatus(Book.AvailabilityStatus.AVAILABLE);
		return br.save(book);
	}

	public Book editBook(Book book) {
		return br.save(book);
	}

	public Optional<Book> getBookByIsbn(String isbn) {
		return br.findByIsbn(isbn);
	}

	public String getBookAvailability(Long id) {
		Optional<Book> book = br.findById(id);
		return book.map(b -> b.getAvailabilityStatus().name().toLowerCase()).orElse("not found");
	}

	public List<Book> getAllNull() {
		return br.findByMemberObjectIdNull();
	}

	public List<Book> getAllNotNull() {
		return br.findByMemberObjectIdNotNull();
	}
}
