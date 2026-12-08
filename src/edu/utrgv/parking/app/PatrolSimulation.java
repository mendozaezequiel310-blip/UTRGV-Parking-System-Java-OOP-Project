package edu.utrgv.parking.app;

import edu.utrgv.parking.enforcement.LPRScanRecord;
import edu.utrgv.parking.model.Vehicle;
import edu.utrgv.parking.model.VirtualPermit;

import java.time.LocalDateTime;
import java.util.List;

public class PatrolSimulation {

    private final LPRScanner scanner;
    private final MyParkingPortal portal;

    public PatrolSimulation(
            LPRScanner scanner,
            MyParkingPortal portal) {

        this.scanner = scanner;
        this.portal = portal;
    }

    public void startPatrol(
            String lotName,
            String requiredZone,
            String spaceType) {

        System.out.println("\n================================");
        System.out.println("     UTRGV PARKING PATROL");
        System.out.println("================================");

        System.out.println("Patrol vehicle entering " + lotName);
        System.out.println("Required Zone: " + requiredZone);
        System.out.println("Space Type: " + spaceType);

        int scanned = 0;

        for (MyParkingPortal.VehicleRegistration registration
                : portal.getAllRegistrations()) {

            Vehicle vehicle = registration.getVehicle();
            VirtualPermit permit = registration.getPermit();

            String permitId = null;
            String permitZone = null;
            boolean adaPermit = false;

            if (permit != null && permit.isActive()) {
                permitId = permit.getPermitId();
                permitZone = permit.getPermitZone();
                adaPermit = permit.hasADAPermit();
            }

            List<String> activePermitIds =
                    portal.getActivePermitIds();

            LPRScanRecord record = new LPRScanRecord(
                    vehicle.getLicensePlate(),
                    vehicle.getVehicleType(),
                    permitId,
                    permitZone,
                    adaPermit,
                    0,
                    lotName,
                    requiredZone,
                    spaceType,
                    LocalDateTime.now(),
                    activePermitIds
            );

            System.out.println("\nScanning vehicle "
                    + (++scanned) + "...");

            scanner.scan(record);

            System.out.println("--------------------------------");
        }

        if (scanned == 0) {
            System.out.println("No registered vehicles to scan.");
        }

        System.out.println("\nPatrol simulation completed.");
        System.out.println("Total vehicles scanned: " + scanned);
    }
}