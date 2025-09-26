package it.objectmethod.demo.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import it.objectmethod.demo.spring.models.BorrowingTransaction;

public interface BorrowingTransactionRepository extends JpaRepository<BorrowingTransaction, Long> {
} 