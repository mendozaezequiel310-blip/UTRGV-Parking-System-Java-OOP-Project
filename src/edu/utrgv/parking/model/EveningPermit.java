package edu.utrgv.parking.model;

import java.time.LocalTime;

public class EveningPermit extends VirtualPermit {

    public EveningPermit(String permitId, CampusMember owner) {
        super(permitId, owner);
    }

    @Override
    public String getPermitZone() {
        return "ZONE_3";
    }

    @Override
    public boolean canPark(String zone, LocalTime time) {
        return isActive()
                && "ZONE_3".equalsIgnoreCase(zone)
                && time.isAfter(LocalTime.of(16, 0));
    }
}
