package edu.utrgv.parking.model;

public class Zone2Permit extends VirtualPermit {

    public Zone2Permit(String permitId, CampusMember owner) {
        super(permitId, owner);
    }

    @Override
    public String getPermitZone() {
        return "ZONE_2";
    }
}
