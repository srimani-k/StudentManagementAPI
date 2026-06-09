package com.srimani.Mini_StudentManagementAPI;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    //repository obj //indirectly you will use this in controller class to connect to db
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    //requirement1 : Student marks cannot exceed 100.
    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO) {
        Student student = new Student();

        student.setName(studentRequestDTO.getName());
        student.setMarks(studentRequestDTO.getMarks());
        student.setCourse(studentRequestDTO.getCourse());
        studentRepository.save(student);

        //to send responsedto ..create it
        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(student.getId());
        response.setName(student.getName());
        response.setCourse(student.getCourse());
        return response;


//        if(student.getMarks()<0){
//            throw new InvalidMarksException("Marks should not be less than 0");
//        }
////        if(student.getMarks() > 100){ //instead of this make use of @Valid in entity
////            //spring validates automatically
////            throw new RuntimeException("Student marks cannot exceed 100.");
////        }
//        student.setCourse(student.getCourse().toUpperCase());
//        return studentRepository.save(student);
    }

    public Student getStudentById(Integer id){
        return studentRepository.findById(id).orElseThrow(()-> new StudentNotFoundException("student with"+id+"not found !"));
//        Student student= studentRepository.findById(id).orElse(null);
//        if(student==null){
//            throw new RuntimeException("Student not found !!"); //lets create StudentNotFoundException
//            //bcoz later we may have runtimeexception for various reasons like
//            //StudentNotFoundException
//            //CourseNotFoundException
//            //InvalidMarksException
//            //EmailAlreadyExistsException
//            // need to handle each differently.
//        };
//        return student;
    }

    public Student updateStudentById(Integer id, Student student){
        //mistake repeated on day2 :studentRepository.findById(id);
        //set id for incoming(input json) obj and then save obj
        student.setId(id);
        return studentRepository.save(student);
    }

    public void deleteStudentById(Integer id){
         studentRepository.deleteById(id);
    }
}














