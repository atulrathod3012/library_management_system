package com.librarymanagementsystem.exceptions;

public class DatabaseIsEmpty extends RuntimeException{

    public DatabaseIsEmpty(String message){
        super(message);
    }
}
