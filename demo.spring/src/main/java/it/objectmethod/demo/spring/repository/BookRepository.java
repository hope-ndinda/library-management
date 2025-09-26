package it.objectmethod.demo.spring.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.objectmethod.demo.spring.models.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
	/*
	 * @Query("SELECT book FROM books book WHERE book.member.id = :memberId")
	 * List<BookObject> findByMemberId(@Param("memberId") Long memberId);
	 */

	List<Book> findByMemberObjectIdNull();

	List<Book> findByMemberObjectIdNotNull();

	Optional<Book> findByIsbn(String isbn);

}
