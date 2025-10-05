package ru.hogwarts.school.school.services;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.school.model.Faculty;
import ru.hogwarts.school.school.model.Student;
import ru.hogwarts.school.school.repository.FacultyRepository;


import java.util.Collection;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FacultyServices {
    private final FacultyRepository facultyRepository;

    public FacultyServices(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public Faculty createFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public Faculty findFaculty(long id) {

        return facultyRepository.findById(id).get();
    }

    public Faculty editFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public void deleteFaculty(long id) {
        facultyRepository.deleteById(id);
    }

    public Faculty findFacultyByName(String name) {
        return facultyRepository.findByNameIgnoreCase(name);
    }
    public Faculty findFacultyByColor(String color) {
        return facultyRepository.findByColorIgnoreCase(color);
    }

    public Collection<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }

    public Collection<Student> getFacultyStudents(Long facultyId) {
        Optional<Faculty> faculty = facultyRepository.findById(facultyId);
        return faculty.map(Faculty::getStudents).orElse(null);
    }
}
