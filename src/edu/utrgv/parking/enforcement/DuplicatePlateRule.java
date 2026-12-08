package edu.utrgv.parking.enforcement; 

import java.util.Optional; 

public class DuplicatePlateRule implements EnforcementRule { 
    private static final double FINE = 60.00; 
    
    @Override 
    public Optional<Citation> evaluate(LPRScanRecord scan) { 
        if (scan.getPermitId() != null && scan.getActivePermitIdsOnCampus() != null) { 
            long count = scan.getActivePermitIdsOnCampus().stream() .filter(id -> id.equalsIgnoreCase(scan.getPermitId())) .count(); 
            if (count > 1) { 
                return Optional.of(new Citation( scan.getLicensePlate(), scan.getLotName(), "Multiple Vehicles From Same Permit on Campus Simultaneously", FINE, scan.getScanTime(), false)); 
            }   
        } 
        return Optional.empty(); 
    } 
}