package com.example.classcount;

import com.example.classcount.entity.Classroom;
import com.example.classcount.entity.User;
import com.example.classcount.repository.ClassroomRepository;
import com.example.classcount.repository.StudentRepository;
import com.example.classcount.repository.SubjectRepository;
import com.example.classcount.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ClassroomRepository classroomRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public DataLoader(UserRepository userRepository,
                      PasswordEncoder passwordEncoder,
                      ClassroomRepository classroomRepository,
                      StudentRepository studentRepository,
                      SubjectRepository subjectRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.classroomRepository = classroomRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    @Override
    public void run(String... args) {
        createDefaultAdminUser();
        createDefaultClassrooms();
    }

    private void createDefaultAdminUser() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setRole("ADMIN");
            userRepository.save(adminUser);
            System.out.println("✅ Default admin user created.");
        }
    }

    private void createDefaultClassrooms() {
        if (classroomRepository.count() == 0) {
            List<String> classroomYears = List.of(
                    "1st Year Sec A", "1st Year Sec B",
                    "2nd Year Sec A", "2nd Year Sec B",
                    "3rd Year Sec A", "3rd Year Sec B",
                    "4th Year Sec A", "4th Year Sec B"
            );

            classroomYears.forEach(year -> {
                Classroom classroom = new Classroom();
                classroom.setYear(year);
                classroomRepository.save(classroom);
            });

            System.out.println("✅ Default classrooms created.");
        }
    }
}
