package edu.utrgv.parking.enforcement;

import java.time.LocalDateTime;
import java.util.List;

public class LPRScanRecord {
    private String licensePlate;
    private String vehicleType;
    private String permitId;
    private String permitZone;
    private boolean hasADAPermit;
    private int unpaidCitationsCount;

    private String lotName;
    private String lotRequiredZone;
    private String spaceType;
    private LocalDateTime scanTime;
    private List<String> activePermitIdsOnCampus;

    public LPRScanRecord(String licensePlate, String vehicleType, String permitId, String permitZone, boolean hasADAPermit, int unpaidCitationsCount, String lotName, String lotRequiredZone, String spaceType, LocalDateTime scanTime, List<String> activePermitIdsOnCampus){
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.permitId = permitId;
        this.permitZone = permitZone;
        this.hasADAPermit = hasADAPermit;
        this.unpaidCitationsCount = unpaidCitationsCount;
        this.lotName = lotName;
        this.lotRequiredZone = lotRequiredZone;
        this.spaceType = spaceType;
        this.scanTime = scanTime;
        this.activePermitIdsOnCampus = activePermitIdsOnCampus;
    }

    public String getLicensePlate() {
        return licensePlate;
    }
    
    public String getVehicleType() {
        return vehicleType;
    }

    public String getPermitId() {
        return permitId;
    }

    public String getPermitZone() {
        return permitZone;
    }

    public boolean hasADAPermit() {
        return hasADAPermit;
    }

    public int getUnpaidCitationsCount() {
        return unpaidCitationsCount;
    }

    public String getLotRequiredZone() {
        return lotRequiredZone;
    }

    public String getSpaceType() {
        return spaceType;
    }

    public LocalDateTime getScanTime() {
        return scanTime;
    }

    public List<String> getActivePermitIdsOnCampus() {
        return activePermitIdsOnCampus;
    }

    public String getLotName() {
        return lotName;
    }
}