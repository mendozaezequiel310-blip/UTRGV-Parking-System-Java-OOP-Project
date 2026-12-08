package edu.utrgv.parking.app;

import edu.utrgv.parking.enforcement.Citation;
import edu.utrgv.parking.enforcement.CitationEngine;
import edu.utrgv.parking.enforcement.LPRScanRecord;

import java.util.List;

public class EnforcementCitationProcessor
        implements LPRScanner.CitationProcessor {

    private final CitationEngine citationEngine;

    public EnforcementCitationProcessor(CitationEngine citationEngine) {
        this.citationEngine = citationEngine;
    }

    @Override
    public List<Citation> process(LPRScanRecord scanRecord) {
        return citationEngine.evaluateScan(scanRecord);
    }
}