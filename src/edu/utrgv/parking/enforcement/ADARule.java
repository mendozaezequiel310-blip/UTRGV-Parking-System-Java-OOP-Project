package edu.utrgv.parking.enforcement; 

import java.util.Optional; 

public class ADARule implements EnforcementRule { 
    private static final double FINE = 200.00; 
    
    @Override 
    public Optional<Citation> evaluate(LPRScanRecord scan) { 
        if ("ADA".equalsIgnoreCase(scan.getSpaceType()) && !scan.hasADAPermit()) { 
            return Optional.of(new Citation( scan.getLicensePlate(), scan.getLotName(), "Unauthorized Parking in ADA Accessible Space", FINE, scan.getScanTime(), false)); 
        } 
        return Optional.empty(); 
    } 
}