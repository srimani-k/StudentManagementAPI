package com.srimani.Mini_StudentManagementAPI;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/students")
public class StudentController {

//   remove this and create in service class to make use of service class
//   you can make use of service obj to indirectly use repository obj(to connect to db)
//    private final StudentRepository studentRepository;
//    public StudentController(StudentRepository studentRepository){
//        this.studentRepository=studentRepository;
//    }
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentResponseDTO createStudent(@Valid @RequestBody StudentRequestDTO studentRequestDTO){ //if validation fails-> never goes to service
        return studentService.createStudent(studentRequestDTO);

        //        return studentService.createStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id){
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudentById(@PathVariable Integer id, @RequestBody Student student){
        return studentService.updateStudentById(id,student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable Integer id){
         studentService.deleteStudentById(id);
    }












//    POST    /students
//    @PostMapping
//    public Student createStudent(@RequestBody Student student){
//        return studentRepository.save(student);
//    }
//    //GET     /students
//    @GetMapping
//    public List<Student> getStudents(){
//        return studentRepository.findAll();
//    }
//    //GET     /students/{id}
//    @GetMapping("/{id}")
//    public Student getStudentById(@PathVariable Integer id){
//        return studentRepository.findById(id).orElse(null);
//    }
//    //PUT     /students/{id}
//    @PutMapping("/{id}")
//    public Student setStudent(@PathVariable Integer id, @RequestBody Student student){//get id
//        student.setId(id); //set id for incoming(input json) obj and then save obj
//        return studentRepository.save(student);
//    }
//    //DELETE  /students/{id}
//    @DeleteMapping("/{id}")
//    public void deleteStudentById(@PathVariable Integer id){
//        studentRepository.deleteById(id);
//    }
//    //GET     /students/course/{course}
//    @GetMapping("/course/{course}")
//    public List<Student> getStudentByCourse(@PathVariable String course){
//        return studentRepository.findByCourse(course);
//    }
}
