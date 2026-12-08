package edu.utrgv.parking.enforcement; 

import java.util.ArrayList; 
import java.util.List; 

public class CitationEngine { 
    private final List<EnforcementRule> rules; 
    
    public CitationEngine() { 
        this.rules = new ArrayList<>(); 
    } 
    
    public void registerRule(EnforcementRule rule) { 
        rules.add(rule); 
    } 
    
    public List<Citation> evaluateScan(LPRScanRecord scan) { 
        List<Citation> citations = new ArrayList<>(); 
        for (EnforcementRule rule : rules) { 
            rule.evaluate(scan).ifPresent(citations::add); 
        } 
        return citations; 
    } 
        
    // Helper to load standard UTRGV defaults 
    public static CitationEngine createDefaultUTRGVEngine() { 
        CitationEngine engine = new CitationEngine(); 
        engine.registerRule(new ZonePermitRule()); 
        engine.registerRule(new MotorcycleSpaceRule()); 
        engine.registerRule(new DuplicatePlateRule()); 
        engine.registerRule(new ADARule()); 
        engine.registerRule(new BootEligibilityRule()); 
        return engine; 
    } 
}