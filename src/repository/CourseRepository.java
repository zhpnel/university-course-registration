package repository;

import model.Course;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CourseRepository {
    private final Map<String, Course> courses = new HashMap<>();

    public void save(Course course) {
        courses.put(course.getCode(), course);
    }

    public Optional<Course> findById(String code) {
        return Optional.ofNullable(courses.get(code));
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }
}