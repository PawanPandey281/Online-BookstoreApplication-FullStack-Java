// package com.example.studentmanagement.service;

// import com.example.studentmanagement.entity.Course;

// import java.util.List;

// public interface CourseService {
//     List<Course> getAllCourses();
//     void saveCourse(Course course);
//     Course getCourseById(Long id);
//     void deleteCourseById(Long id);
//     long getCourseCount();
// }

package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Book;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    void saveBook(Book book);
    Book getBookById(Long id);
    void deleteBookById(Long id);
    List<Book> searchBooks(String keyword);
    long getBookCount();
}
