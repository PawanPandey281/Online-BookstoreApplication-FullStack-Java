// package com.example.studentmanagement.service;

// import com.example.studentmanagement.entity.Student;

// import java.util.List;

// public interface StudentService {
//     List<Student> getAllStudents();
//     void saveStudent(Student student);
//     Student getStudentById(Long id);
//     void deleteStudentById(Long id);
//     List<Student> searchStudents(String keyword);
//     long getStudentCount();
// }

package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Category;
import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    void saveCategory(Category category);
    Category getCategoryById(Long id);
    void deleteCategoryById(Long id);
    long getCategoryCount();
}
