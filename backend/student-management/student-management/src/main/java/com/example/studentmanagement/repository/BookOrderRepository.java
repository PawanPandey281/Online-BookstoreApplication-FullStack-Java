package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.AppUser;
import com.example.studentmanagement.entity.BookOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookOrderRepository extends JpaRepository<BookOrder, Long> {
    List<BookOrder> findByUser(AppUser user);
}