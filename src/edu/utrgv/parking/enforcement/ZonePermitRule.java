package edu.utrgv.parking.enforcement; 

import java.time.LocalTime; 
import java.util.Optional; 

public class ZonePermitRule implements EnforcementRule { 
    private static final double FINE = 30.00; 
    
    @Override 
    public Optional<Citation> evaluate(LPRScanRecord scan) { 
        // After-hours rule (e.g., after 4:00 PM any valid permit can park in Zone 3) 
        boolean isAfterHours = scan.getScanTime().toLocalTime().isAfter(LocalTime.of(16, 0)); 
        if (isAfterHours && "ZONE_3".equalsIgnoreCase(scan.getLotRequiredZone()) && scan.getPermitId() != null) { 
            return Optional.empty(); 
        } 
        
        if (scan.getPermitId() == null || !scan.getLotRequiredZone().equalsIgnoreCase(scan.getPermitZone())) { 
            return Optional.of(new Citation( scan.getLicensePlate(), scan.getLotName(), "Unauthorized Zone / No Valid Permit", FINE, scan.getScanTime(), false)); 
        } 
        return Optional.empty(); 
    } 
}