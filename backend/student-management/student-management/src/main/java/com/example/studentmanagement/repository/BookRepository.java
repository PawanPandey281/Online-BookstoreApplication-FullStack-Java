// package com.example.studentmanagement.repository;

// import com.example.studentmanagement.entity.Student;
// import org.springframework.data.jpa.repository.JpaRepository;

// import java.util.List;

// public interface StudentRepository extends JpaRepository<Student, Long> {
//     List<Student> findByNameContainingIgnoreCase(String keyword);
// }

package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String keyword);
}
