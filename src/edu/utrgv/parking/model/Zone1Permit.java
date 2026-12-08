package edu.utrgv.parking.model;

public class Zone1Permit extends VirtualPermit {

    public Zone1Permit(String permitId, CampusMember owner) {
        super(permitId, owner);
    }

    @Override
    public String getPermitZone() {
        return "ZONE_1";
    }
}
