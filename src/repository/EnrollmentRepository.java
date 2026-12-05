package repository;

import model.Enrollment;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentRepository extends Repository<Enrollment> {
    private final Path storageFile = Paths.get("data", "enrollments.txt");

    @Override
    public void save(Enrollment enrollment) {
        super.save(enrollment);
        saveToFile();
    }

    public List<Enrollment> findByStudentId(String studentId) {
        return items.values().stream()
                .filter(e -> e.getStudent().getId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<Enrollment> findByCourseCode(String courseCode) {
        return items.values().stream()
                .filter(e -> e.getCourse().getCode().equals(courseCode))
                .collect(Collectors.toList());
    }

    public void saveToFile() {
        try {
            if (storageFile.getParent() != null) {
                Files.createDirectories(storageFile.getParent());
            }
            List<String> lines = items.values().stream()
                    .map(e -> e.getId() + ";" + e.getStudent().getId() + ";" + e.getCourse().getCode())
                    .collect(Collectors.toList());
            Files.write(storageFile, lines, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            System.out.println("Ошибка при сохранении записей в файл: " + ex.getMessage());
        }
    }

    public List<String> readRawLinesFromFile() {
        try {
            if (Files.exists(storageFile)) {
                return Files.readAllLines(storageFile, StandardCharsets.UTF_8);
            }
        } catch (IOException ex) {
            System.out.println("Ошибка при чтении файла записей: " + ex.getMessage());
        }
        return new ArrayList<>();
    }
}