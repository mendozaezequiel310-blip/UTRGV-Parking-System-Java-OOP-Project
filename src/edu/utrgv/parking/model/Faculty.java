package edu.utrgv.parking.model;

public class Faculty extends CampusMember {

    public Faculty(String id, String name) {
        super(id, name);
    }

    @Override
    public String getMemberType() {
        return "Faculty";
    }
}
