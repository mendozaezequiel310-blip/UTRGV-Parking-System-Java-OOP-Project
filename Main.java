import edu.utrgv.parking.app.CitationLogger;
import edu.utrgv.parking.app.EnforcementCitationProcessor;
import edu.utrgv.parking.app.LPRScanner;
import edu.utrgv.parking.app.MyParkingPortal;
import edu.utrgv.parking.app.PatrolSimulation;
import edu.utrgv.parking.app.PortalMenu;

import edu.utrgv.parking.campus.Campus;
import edu.utrgv.parking.campus.ParkingLot;
import edu.utrgv.parking.campus.RegularSpace;
import edu.utrgv.parking.campus.ADASpace;
import edu.utrgv.parking.campus.MotorcycleSpace;
import edu.utrgv.parking.campus.MobilePaySpace;
import edu.utrgv.parking.campus.ZoneType;

import edu.utrgv.parking.enforcement.CitationEngine;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("     UNIVERSITY OF TEXAS RGV");
        System.out.println("          PARKING SYSTEM");
        System.out.println("======================================");

        // Initialize enforcement engine
        CitationEngine engine =
                CitationEngine.createDefaultUTRGVEngine();

        // Initialize citation logger
        CitationLogger logger = new CitationLogger();

        // Connect enforcement processor
        EnforcementCitationProcessor processor =
                new EnforcementCitationProcessor(engine);

        // Initialize LPR scanner
        LPRScanner scanner =
                new LPRScanner(processor, logger);

        // Initialize parking portal
        MyParkingPortal portal =
                new MyParkingPortal(logger);

        // Create campus
        Campus campus = new Campus("UTRGV");

        // Create parking lots
        ParkingLot lot1 =
                new ParkingLot("LOT-1", ZoneType.ZONE_1);

        ParkingLot lot2 =
                new ParkingLot("LOT-2", ZoneType.ZONE_2);

        ParkingLot lot3 =
                new ParkingLot("LOT-3", ZoneType.ZONE_3);

        // Add spaces to Lot 1
        lot1.addParkingSpace(new RegularSpace("1A"));
        lot1.addParkingSpace(new RegularSpace("1B"));
        lot1.addParkingSpace(new ADASpace("1C"));
        lot1.addParkingSpace(new MotorcycleSpace("1D"));
        lot1.addParkingSpace(new MobilePaySpace("1E", 2.00));

        // Add spaces to Lot 2
        lot2.addParkingSpace(new RegularSpace("2A"));
        lot2.addParkingSpace(new RegularSpace("2B"));
        lot2.addParkingSpace(new ADASpace("2C"));
        lot2.addParkingSpace(new MotorcycleSpace("2D"));

        // Add spaces to Lot 3
        lot3.addParkingSpace(new RegularSpace("3A"));
        lot3.addParkingSpace(new RegularSpace("3B"));
        lot3.addParkingSpace(new ADASpace("3C"));
        lot3.addParkingSpace(new MotorcycleSpace("3D"));

        // Register lots with campus
        campus.addParkingLot(lot1);
        campus.addParkingLot(lot2);
        campus.addParkingLot(lot3);

        // Initialize patrol simulation
        PatrolSimulation patrol =
                new PatrolSimulation(scanner, portal);

        // Initialize user input
        Scanner input = new Scanner(System.in);

        // Initialize portal menu
        PortalMenu menu =
                new PortalMenu(portal, patrol, input, campus);

        System.out.println("\nSystem initialized successfully!");
        System.out.println("Campus: " + campus.getCampusName());
        System.out.println("Parking Lots: " + campus.getTotalLots());
        System.out.println("Parking Spaces: " + campus.getTotalSpaces());

        // Start application
        menu.start();

        System.out.println("\nShutting down UTRGV Parking System.");

        input.close();
    }
}