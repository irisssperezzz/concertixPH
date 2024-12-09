package com.example.concertixadmin.for_account;

import com.google.firebase.firestore.Exclude;

import java.io.Serializable;

public class UserReference implements Serializable {

    // for getting the id from the FireStore collection
    public String getId(){
        return id;
    }

    // reference for ID from the FireStore collection for updating input fields
    public void setId(String id){
        this.id = id;
    }

    @Exclude
    private String id;
    String firstName, lastName, email, password;

    // EMPTY CONSTRUCTOR, DO NOT DELETE for FireStore
    public UserReference() {}

    public UserReference(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
