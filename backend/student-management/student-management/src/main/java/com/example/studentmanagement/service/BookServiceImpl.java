// package com.example.studentmanagement.service;

// import com.example.studentmanagement.entity.Student;
// import com.example.studentmanagement.repository.StudentRepository;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class StudentServiceImpl implements StudentService {

//     private final StudentRepository studentRepository;

//     public StudentServiceImpl(StudentRepository studentRepository) {
//         this.studentRepository = studentRepository;
//     }

//     @Override
//     public List<Student> getAllStudents() {
//         return studentRepository.findAll();
//     }

//     @Override
//     public void saveStudent(Student student) {
//         studentRepository.save(student);
//     }

//     @Override
//     public Student getStudentById(Long id) {
//         return studentRepository.findById(id).orElse(null);
//     }

//     @Override
//     public void deleteStudentById(Long id) {
//         studentRepository.deleteById(id);
//     }

//     @Override
//     public List<Student> searchStudents(String keyword) {
//         if (keyword == null || keyword.trim().isEmpty()) {
//             return studentRepository.findAll();
//         }
//         return studentRepository.findByNameContainingIgnoreCase(keyword);
//     }

//     @Override
//     public long getStudentCount() {
//         return studentRepository.count();
//     }
// }

package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Book;
import com.example.studentmanagement.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public void saveBook(Book book) {
        bookRepository.save(book);
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public List<Book> searchBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return bookRepository.findAll();
        }
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

    @Override
    public long getBookCount() {
        return bookRepository.count();
    }
}
