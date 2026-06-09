package com.srimani.Mini_StudentManagementAPI;

public class InvalidMarksException extends RuntimeException{

    public InvalidMarksException(String message){
        super(message);
    }
}
