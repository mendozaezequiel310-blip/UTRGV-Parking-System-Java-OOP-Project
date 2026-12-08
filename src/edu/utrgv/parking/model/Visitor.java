package edu.utrgv.parking.model;

public class Visitor extends CampusMember {

    public Visitor(String id, String name) {
        super(id, name);
    }

    @Override
    public String getMemberType() {
        return "Visitor";
    }
}
