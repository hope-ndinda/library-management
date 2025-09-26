package it.objectmethod.demo.spring.controllers;

import it.objectmethod.demo.spring.models.BorrowingTransaction;
import it.objectmethod.demo.spring.services.BorrowingTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class BorrowingTransactionController {
    @Autowired
    private BorrowingTransactionService transactionService;

    @PostMapping("/borrow")
    public BorrowingTransaction createTransaction(@RequestParam Long bookId, @RequestParam String borrowerName) {
        return transactionService.createTransaction(bookId, borrowerName);
    }

    @PostMapping("/return/{transactionId}")
    public BorrowingTransaction returnBook(@PathVariable Long transactionId) {
        return transactionService.returnBook(transactionId);
    }

    @GetMapping("/{transactionId}")
    public BorrowingTransaction getTransaction(@PathVariable Long transactionId) {
        return transactionService.getTransaction(transactionId);
    }
} 