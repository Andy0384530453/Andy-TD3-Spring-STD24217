package com.example.td3;

public class Students {




    private String  Reference;
    private String  FirstName;
    private String LastName;
    private int  Age;


    public Students(String reference, String firstName, String lastName, int age) {
        Reference = reference;
        FirstName = firstName;
        LastName = lastName;
        Age = age;
    }


    public String getReference() {
        return Reference;
    }

    public Students setReference(String reference) {
        Reference = reference;
        return this;
    }

    public String getFirstName() {
        return FirstName;
    }

    public Students setFirstName(String firstName) {
        FirstName = firstName;
        return this;
    }

    public String getLastName() {
        return LastName;
    }

    public Students setLastName(String lastName) {
        LastName = lastName;
        return this;
    }

    public int getAge() {
        return Age;
    }

    public Students setAge(int age) {
        Age = age;
        return this;
    }
    @Override
    public String toString() {
        return "Students{" +
                "Reference='" + Reference + '\'' +
                ", FirstName='" + FirstName + '\'' +
                ", LastName='" + LastName + '\'' +
                ", Age=" + Age +
                '}';
    }
}
