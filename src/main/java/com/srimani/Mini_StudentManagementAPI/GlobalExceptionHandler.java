package com.srimani.Mini_StudentManagementAPI;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    //handle all exceptions
    @ExceptionHandler(Exception.class)
    public String handleAll(Exception e){ //catches unexepcted exceptions
        return "something went wrong (none of custom exceptions)";
    }

//    //this will return/display message(from service class) in the ui
//    @ExceptionHandler(RuntimeException.class)
//    public String handleException(RuntimeException re){
//       return  re.getMessage();
//    }


    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String> handleStudentNotFoundException(StudentNotFoundException e){
//        return e.getMessage(); //200 OK even an error happened so return response entity
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());


    }

    @ExceptionHandler(InvalidMarksException.class)
    public ResponseEntity<String> handleInvalidMarksException(InvalidMarksException e){
//        return e.getMessage();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }

}
