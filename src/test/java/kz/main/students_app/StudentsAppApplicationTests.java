package kz.main.students_app;

import kz.main.students_app.dto.StudentDto;
import kz.main.students_app.mapper.StudentMapper;
import kz.main.students_app.model.Student;
import kz.main.students_app.model.Subject;
import kz.main.students_app.repository.StudentRepository;
import kz.main.students_app.service.StudentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class StudentsAppTests {

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;


    @Test
    public void checkEntity(){

        Student student = new Student(1, "Serik", 2.3, "90012312", null, null, null);
        StudentDto studentDto = studentMapper.toDto(student);

        Assertions.assertEquals(student.getIin(), studentDto.getIin());

        studentRepository.deleteAll();

    }

    @Test
    public void addToBase(){

        Student student = Student.
                builder().fullName("Berik").iin("7182319023").gpa(4.5).build();

        studentService.addStudent(studentMapper.toDto(student));

        Student student1 = studentRepository.findStudentByIin(student.getIin());

        Assertions.assertEquals(student.getIin(), student1.getIin());
        Assertions.assertEquals(student.getGpa(), student1.getGpa());

        studentRepository.deleteAll();


    }
}

