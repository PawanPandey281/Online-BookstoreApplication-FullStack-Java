// package com.example.studentmanagement.service;

// import com.example.studentmanagement.entity.Course;
// import com.example.studentmanagement.repository.CourseRepository;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class CourseServiceImpl implements CourseService {

//     private final CourseRepository courseRepository;

//     public CourseServiceImpl(CourseRepository courseRepository) {
//         this.courseRepository = courseRepository;
//     }

//     @Override
//     public List<Course> getAllCourses() {
//         return courseRepository.findAll();
//     }

//     @Override
//     public void saveCourse(Course course) {
//         courseRepository.save(course);
//     }

//     @Override
//     public Course getCourseById(Long id) {
//         return courseRepository.findById(id).orElse(null);
//     }

//     @Override
//     public void deleteCourseById(Long id) {
//         courseRepository.deleteById(id);
//     }

//     @Override
//     public long getCourseCount() {
//         return courseRepository.count();
//     }
// }

package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Category;
import com.example.studentmanagement.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void saveCategory(Category category) {
        categoryRepository.save(category);
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteCategoryById(Long id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public long getCategoryCount() {
        return categoryRepository.count();
    }
}