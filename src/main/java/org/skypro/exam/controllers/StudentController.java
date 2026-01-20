package org.skypro.exam.controllers;

import org.skypro.exam.model.Faculty;
import org.skypro.exam.model.Student;
import org.skypro.exam.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String testStudent() {
        return "StudentController is CURRENTLY WORKING";
    }

    @GetMapping("/age")
    public List<Student> getStudentsByAge(
            @RequestParam int min,
            @RequestParam int max
    ) {
        return studentService.getStudentsByAgeBetween(min, max);
    }

    @GetMapping("/{id}/faculty")
    public Faculty getFaculty(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(Student::getFaculty)
                .orElse(null);
    }


    @GetMapping("/count")
    public Long getStudentsCount() {
        return studentService.getStudentsCount();
    }


    @GetMapping("/last")
    public List<Student> getLastFiveStudents() {
        return studentService.getLastFiveStudents();
    }

    @GetMapping("/names-start-with-a")
    public List<String> getStudentsNamesStartWithA() {
        return studentService.getNamesStartWithA();
    }

    @GetMapping("/average-age")
    public double getAverageAge() {
        return studentService.getAverageAge();
    }

    @GetMapping("/sum")
    public long getSum() {
        return studentService.getSum();
    }


    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    private final List<String> students = List.of(
            "Harry Potter",
            "Hermione Granger",
            "Ron Weasly",
            "Draco Malfoy",
            "Neville Longbottom",
            "Luna Lovegood"
    );


    @GetMapping("/print-parallel")
    public void printParallel() {


        System.out.println(students.get(0));
        System.out.println(students.get(1));


        Thread thread1 = new Thread(() -> {
            System.out.println(students.get(2));
            System.out.println(students.get(3));
        });


        Thread thread2 = new Thread(() -> {
            System.out.println(students.get(4));
            System.out.println(students.get(5));
        });

        thread1.start();
        thread2.start();
    }

    @GetMapping("/print-synchronized")
    public void printSynchronized() {


        printName(students.get(0));
        printName(students.get(1));


        Thread thread1 = new Thread(() -> {
            printName(students.get(2));
            printName(students.get(3));
        });


        Thread thread2 = new Thread(() -> {
            printName(students.get(4));
            printName(students.get(5));
        });

        thread1.start();
        thread2.start();
    }

    private synchronized void printName(String name) {
        System.out.println(name);
    }
}


