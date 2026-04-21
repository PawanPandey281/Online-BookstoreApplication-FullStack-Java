package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.AppUser;
import com.example.studentmanagement.entity.Book;
import com.example.studentmanagement.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUser(AppUser user);
    Optional<CartItem> findByUserAndBook(AppUser user, Book book);
    void deleteByUser(AppUser user);
}
