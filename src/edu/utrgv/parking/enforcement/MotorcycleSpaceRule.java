package edu.utrgv.parking.enforcement; 

import java.util.Optional; 

public class MotorcycleSpaceRule implements EnforcementRule { 
    private static final double FINE = 25.00; 
    
    @Override 
    public Optional<Citation> evaluate(LPRScanRecord scan) { 
        if ("MOTORCYCLE".equalsIgnoreCase(scan.getVehicleType()) && !"MOTORCYCLE".equalsIgnoreCase(scan.getSpaceType())) { 
            return Optional.of(new Citation( scan.getLicensePlate(), scan.getLotName(), "Motorcycle Parked in a 4-Wheel Space", FINE, scan.getScanTime(), false)); 
        } 
        return Optional.empty(); 
    } 
}