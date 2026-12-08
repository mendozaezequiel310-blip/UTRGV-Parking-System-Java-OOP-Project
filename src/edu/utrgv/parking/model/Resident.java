package edu.utrgv.parking.model;

public class Resident extends CampusMember {

    public Resident(String id, String name) {
        super(id, name);
    }

    @Override
    public String getMemberType() {
        return "Resident";
    }
}
