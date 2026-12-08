package edu.utrgv.parking.model;

public class Zone3Permit extends VirtualPermit {

    public Zone3Permit(String permitId, CampusMember owner) {
        super(permitId, owner);
    }

    @Override
    public String getPermitZone() {
        return "ZONE_3";
    }
}
