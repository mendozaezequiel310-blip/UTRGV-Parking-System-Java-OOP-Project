package edu.utrgv.parking.app;

import edu.utrgv.parking.enforcement.Citation;
import edu.utrgv.parking.enforcement.LPRScanRecord;

import java.util.List;

public class LPRScanner {

    // Abstraction for citation processing
    public interface CitationProcessor {
        List<Citation> process(LPRScanRecord scanRecord);
    }

    // Abstraction for citation logging
    public interface CitationSink {
        void log(Citation citation);
    }

    private final CitationProcessor processor;
    private final CitationSink citationSink;

    public LPRScanner(
            CitationProcessor processor,
            CitationSink citationSink) {

        this.processor = processor;
        this.citationSink = citationSink;
    }

    public List<Citation> scan(LPRScanRecord record) {

        System.out.println("\n[LPR] Scanning license plate: "
                + record.getLicensePlate());

        System.out.println("[LPR] Parking lot: "
                + record.getLotName());

        System.out.println("[LPR] Reading vehicle information...");

        List<Citation> citations = processor.process(record);

        if (citations.isEmpty()) {

            System.out.println("[LPR] No violations detected.");

        } else {

            System.out.println("[LPR] VIOLATION DETECTED!");

            for (Citation citation : citations) {

                System.out.println(citation);

                citationSink.log(citation);
            }
        }

        return citations;
    }
}