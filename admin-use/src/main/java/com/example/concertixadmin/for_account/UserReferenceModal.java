package com.example.concertixadmin.for_account;

import com.google.firebase.database.Exclude;

import java.io.Serializable;

public class UserReferenceModal implements Serializable {

    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }

    @Exclude
    private  String id;

    // variables to update
    private String firstName, lastName, email, password;

    // constructors
    public UserReferenceModal() {
    }

    public UserReferenceModal(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    // encapsulation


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
