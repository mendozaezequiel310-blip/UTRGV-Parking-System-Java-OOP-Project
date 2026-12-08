package edu.utrgv.parking.model;

public class Student extends CampusMember {

    public Student(String id, String name) {
        super(id, name);
    }

    @Override
    public String getMemberType() {
        return "Student";
    }
}
