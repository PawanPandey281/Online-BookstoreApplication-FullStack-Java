// package com.example.studentmanagement.controller;

// import com.example.studentmanagement.entity.Student;
// import com.example.studentmanagement.service.StudentService;
// import jakarta.validation.Valid;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.validation.BindingResult;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;

// @Controller
// @RequestMapping("/students")
// public class StudentController {

//     private final StudentService studentService;

//     public StudentController(StudentService studentService) {
//         this.studentService = studentService;
//     }

//     @GetMapping
//     public String listStudents(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
//         model.addAttribute("students", studentService.searchStudents(keyword));
//         model.addAttribute("keyword", keyword);
//         return "students";
//     }

//     @GetMapping("/new")
//     public String showAddStudentForm(Model model) {
//         model.addAttribute("student", new Student());
//         return "add-student";
//     }

//     @PostMapping
//     public String saveStudent(@Valid @ModelAttribute("student") Student student,
//                               BindingResult result) {
//         if (result.hasErrors()) {
//             return "add-student";
//         }
//         studentService.saveStudent(student);
//         return "redirect:/students";
//     }

//     @GetMapping("/edit/{id}")
//     public String showEditForm(@PathVariable Long id, Model model) {
//         Student student = studentService.getStudentById(id);
//         model.addAttribute("student", student);
//         return "edit-student";
//     }

//     @PostMapping("/update/{id}")
//     public String updateStudent(@PathVariable Long id,
//                                 @Valid @ModelAttribute("student") Student student,
//                                 BindingResult result) {
//         if (result.hasErrors()) {
//             student.setId(id);
//             return "edit-student";
//         }
//         student.setId(id);
//         studentService.saveStudent(student);
//         return "redirect:/students";
//     }

//     @GetMapping("/delete/{id}")
//     public String deleteStudent(@PathVariable Long id) {
//         studentService.deleteStudentById(id);
//         return "redirect:/students";
//     }
// }


package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Book;
import com.example.studentmanagement.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String listBooks(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("books", bookService.searchBooks(keyword));
        model.addAttribute("keyword", keyword);
        return "books";
    }

    @GetMapping("/new")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping
    public String saveBook(@Valid @ModelAttribute("book") Book book, BindingResult result) {
        if (result.hasErrors()) {
            return "add-book";
        }
        bookService.saveBook(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditBookForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        return "edit-book";
    }

    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result) {
        if (result.hasErrors()) {
            book.setId(id);
            return "edit-book";
        }
        book.setId(id);
        bookService.saveBook(book);
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return "redirect:/books";
    }
}