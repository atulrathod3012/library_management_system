package com.librarymanagementsystem.exceptions;

 public class UserIdNotFoundException extends RuntimeException{
    Long id;
    public UserIdNotFoundException(Long id){
        this.id=id;
    }

    @Override
    public String getMessage() {
        return this.id + "Not Found";
    }
}
