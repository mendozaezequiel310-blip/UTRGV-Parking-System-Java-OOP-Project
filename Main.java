package edu.utrgv.parking.app;

import edu.utrgv.parking.enforcement.CitationEngine;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("     UNIVERSITY OF TEXAS RGV");
        System.out.println("          PARKING SYSTEM");
        System.out.println("======================================");

        // Initialize Person 3's enforcement engine
        CitationEngine engine = CitationEngine.createDefaultUTRGVEngine();

        // Initialize citation logging
        CitationLogger logger = new CitationLogger();

        // Connect enforcement processor
        EnforcementCitationProcessor processor = new EnforcementCitationProcessor(engine);

        // Initialize LPR scanner
        LPRScanner scanner = new LPRScanner(processor, logger);

        // Initialize myParking portal
        MyParkingPortal portal = new MyParkingPortal(logger);

        // Initialize patrol simulation
        PatrolSimulation patrol = new PatrolSimulation(scanner, portal);

        // Initialize command-line interface
        Scanner input = new Scanner(System.in);

        PortalMenu menu = new PortalMenu(portal, patrol, input);

        System.out.println("\nSystem initialized successfully.");

        // Start application
        menu.start();

        System.out.println("\nShutting down UTRGV Parking System.");

        input.close();
    }
}