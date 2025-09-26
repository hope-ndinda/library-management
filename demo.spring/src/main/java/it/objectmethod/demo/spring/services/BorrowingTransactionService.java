package it.objectmethod.demo.spring.services;

import it.objectmethod.demo.spring.models.Book;
import it.objectmethod.demo.spring.models.BorrowingTransaction;
import it.objectmethod.demo.spring.repository.BookRepository;
import it.objectmethod.demo.spring.repository.BorrowingTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class BorrowingTransactionService {
    @Autowired
    private BorrowingTransactionRepository transactionRepository;
    @Autowired
    private BookRepository bookRepository;

    public BorrowingTransaction createTransaction(Long bookId, String borrowerName) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        if (bookOpt.isEmpty()) throw new RuntimeException("Book not found");
        Book book = bookOpt.get();
        if (book.getAvailabilityStatus() != Book.AvailabilityStatus.AVAILABLE) {
            throw new RuntimeException("Book is not available");
        }
        book.setAvailabilityStatus(Book.AvailabilityStatus.BORROWED);
        bookRepository.save(book);
        BorrowingTransaction transaction = new BorrowingTransaction();
        transaction.setBook(book);
        transaction.setBorrowerName(borrowerName);
        transaction.setBorrowedDate(LocalDateTime.now());
        transaction.setStatus(BorrowingTransaction.TransactionStatus.PENDING);
        return transactionRepository.save(transaction);
    }

    public BorrowingTransaction returnBook(Long transactionId) {
        Optional<BorrowingTransaction> transactionOpt = transactionRepository.findById(transactionId);
        if (transactionOpt.isEmpty()) throw new RuntimeException("Transaction not found");
        BorrowingTransaction transaction = transactionOpt.get();
        if (transaction.getStatus() == BorrowingTransaction.TransactionStatus.RETURNED) {
            throw new RuntimeException("Book already returned");
        }
        Book book = transaction.getBook();
        book.setAvailabilityStatus(Book.AvailabilityStatus.AVAILABLE);
        transaction.setReturnedDate(LocalDateTime.now());
        transaction.setStatus(BorrowingTransaction.TransactionStatus.RETURNED);
        bookRepository.save(book);
        return transactionRepository.save(transaction);
    }
} 