package edu.utrgv.parking.model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;

public abstract class VirtualPermit {

    private final String permitId;
    private final CampusMember owner;
    private final List<Vehicle> vehicles;
    private boolean active;
    private boolean adaPermit;

    public VirtualPermit(String permitId, CampusMember owner) {
        this.permitId = permitId;
        this.owner = owner;
        this.vehicles = new ArrayList<>();
        this.active = true;
        this.adaPermit = false;
    }

    public String getPermitId() {
        return permitId;
    }

    public CampusMember getOwner() {
        return owner;
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public boolean addVehicle(Vehicle vehicle) {
        if (vehicle == null || vehicles.size() >= 2) {
            return false;
        }

        for (Vehicle existing : vehicles) {
            if (existing.getLicensePlate().equalsIgnoreCase(
                    vehicle.getLicensePlate())) {
                return false;
            }
        }

        vehicles.add(vehicle);
        return true;
    }

    public boolean removeVehicle(Vehicle vehicle) {
        return vehicles.remove(vehicle);
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean hasADAPermit() {
        return adaPermit;
    }

    public void setADAPermit(boolean adaPermit) {
        this.adaPermit = adaPermit;
    }

    public abstract String getPermitZone();

    public boolean canPark(String zone, LocalTime time) {
        if (!active) {
            return false;
        }

        if ("ZONE_3".equalsIgnoreCase(zone)
                && time.isAfter(LocalTime.of(16, 0))) {
            return true;
        }

        return getPermitZone().equalsIgnoreCase(zone);
    }

    @Override
    public String toString() {
        return permitId + " - " + getPermitZone();
    }
}
