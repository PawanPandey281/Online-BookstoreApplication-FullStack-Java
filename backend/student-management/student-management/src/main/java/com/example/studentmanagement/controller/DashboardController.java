// package com.example.studentmanagement.controller;

// import com.example.studentmanagement.service.CourseService;
// import com.example.studentmanagement.service.StudentService;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;

// @Controller
// public class DashboardController {

//     private final StudentService studentService;
//     private final CourseService courseService;

//     public DashboardController(StudentService studentService, CourseService courseService) {
//         this.studentService = studentService;
//         this.courseService = courseService;
//     }

//     @GetMapping({"/", "/dashboard"})
//     public String dashboard(Model model) {
//         model.addAttribute("studentCount", studentService.getStudentCount());
//         model.addAttribute("courseCount", courseService.getCourseCount());
//         return "dashboard";
//     }
// }


package com.example.studentmanagement.controller;

import com.example.studentmanagement.service.BookService;
import com.example.studentmanagement.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final BookService bookService;
    private final CategoryService categoryService;

    public DashboardController(BookService bookService, CategoryService categoryService) {
        this.bookService = bookService;
        this.categoryService = categoryService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("bookCount", bookService.getBookCount());
        model.addAttribute("categoryCount", categoryService.getCategoryCount());
        return "dashboard";
    }
}