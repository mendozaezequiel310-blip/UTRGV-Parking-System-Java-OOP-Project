package edu.utrgv.parking.enforcement; 
import java.util.Optional; 

public class BootEligibilityRule implements EnforcementRule { 
    private static final double BOOT_FINE = 125.00; 
    private static final int UNPAID_THRESHOLD = 3; 
    
    @Override 
    public Optional<Citation> evaluate(LPRScanRecord scan) { 
        if (scan.getUnpaidCitationsCount() >= UNPAID_THRESHOLD) { 
            return Optional.of(new Citation( scan.getLicensePlate(), scan.getLotName(), "Boot/Immobilizer Applied (3+ Unpaid Citations)", BOOT_FINE, scan.getScanTime(), true)); 
        } 
        return Optional.empty(); 
    } 
}