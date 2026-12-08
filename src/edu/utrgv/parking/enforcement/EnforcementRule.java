package edu.utrgv.parking.enforcement; 

import java.util.Optional; 

public interface EnforcementRule { 
    Optional<Citation> evaluate(LPRScanRecord scan); 
}