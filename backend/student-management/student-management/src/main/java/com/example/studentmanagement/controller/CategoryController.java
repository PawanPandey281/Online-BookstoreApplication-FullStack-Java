
// package com.example.studentmanagement.controller;

// import com.example.studentmanagement.entity.Course;
// import com.example.studentmanagement.service.CourseService;
// import jakarta.validation.Valid;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.validation.BindingResult;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;

// @Controller
// @RequestMapping("/courses")
// public class CourseController {

//     private final CourseService courseService;

//     public CourseController(CourseService courseService) {
//         this.courseService = courseService;
//     }

//     @GetMapping
//     public String listCourses(Model model) {
//         model.addAttribute("courses", courseService.getAllCourses());
//         return "courses";
//     }

//     @GetMapping("/new")
//     public String showAddCourseForm(Model model) {
//         model.addAttribute("course", new Course());
//         return "add-course";
//     }

//     @PostMapping
//     public String saveCourse(@Valid @ModelAttribute("course") Course course, BindingResult result) {
//         if (result.hasErrors()) {
//             return "add-course";
//         }
//         courseService.saveCourse(course);
//         return "redirect:/courses";
//     }

//     @GetMapping("/edit/{id}")
//     public String showEditCourseForm(@PathVariable Long id, Model model) {
//         model.addAttribute("course", courseService.getCourseById(id));
//         return "edit-course";
//     }

//     @PostMapping("/update/{id}")
//     public String updateCourse(@PathVariable Long id,
//                                @Valid @ModelAttribute("course") Course course,
//                                BindingResult result) {
//         if (result.hasErrors()) {
//             course.setId(id);
//             return "edit-course";
//         }
//         course.setId(id);
//         courseService.saveCourse(course);
//         return "redirect:/courses";
//     }

//     @GetMapping("/delete/{id}")
//     public String deleteCourse(@PathVariable Long id) {
//         courseService.deleteCourseById(id);
//         return "redirect:/courses";
//     }
// }

package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Category;
import com.example.studentmanagement.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "categories";
    }

    @GetMapping("/new")
    public String showAddCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "add-category";
    }

    @PostMapping
    public String saveCategory(@Valid @ModelAttribute("category") Category category, BindingResult result) {
        if (result.hasErrors()) {
            return "add-category";
        }
        categoryService.saveCategory(category);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String showEditCategoryForm(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.getCategoryById(id));
        return "edit-category";
    }

    @PostMapping("/update/{id}")
    public String updateCategory(@PathVariable Long id,
                                 @Valid @ModelAttribute("category") Category category,
                                 BindingResult result) {
        if (result.hasErrors()) {
            category.setId(id);
            return "edit-category";
        }
        category.setId(id);
        categoryService.saveCategory(category);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategoryById(id);
        return "redirect:/categories";
    }
}