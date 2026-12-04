package repository;

import model.Enrollment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EnrollmentRepository {
    private final Map<String, Enrollment> enrollments = new HashMap<>();

    public void save(Enrollment enrollment) {
        enrollments.put(enrollment.getId(), enrollment);
    }

    public Optional<Enrollment> findById(String id) {
        return Optional.ofNullable(enrollments.get(id));
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments.values());
    }

    public List<Enrollment> findByStudentId(String studentId) {
        return enrollments.values().stream()
                .filter(e -> e.getStudent().getId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<Enrollment> findByCourseCode(String courseCode) {
        return enrollments.values().stream()
                .filter(e -> e.getCourse().getCode().equals(courseCode))
                .collect(Collectors.toList());
    }
}