package edu.utrgv.parking.model;

public abstract class CampusMember {

    private String id;
    private String name;

    public CampusMember(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract String getMemberType();

    @Override
    public String toString() {
        return id + " - " + name;
    }
}