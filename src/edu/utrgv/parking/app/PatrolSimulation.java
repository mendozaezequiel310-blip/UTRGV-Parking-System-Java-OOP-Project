package edu.utrgv.parking.app;

import edu.utrgv.parking.campus.Campus;
import edu.utrgv.parking.campus.ParkingLot;
import edu.utrgv.parking.campus.ParkingSpace;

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

    // NEW: Patrol using actual Campus and ParkingLot objects.
    public void startPatrol(Campus campus, String lotId) {

        System.out.println("\n================================");
        System.out.println("     UTRGV PARKING PATROL");
        System.out.println("================================");

        if (campus == null) {
            System.out.println("Campus not found.");
            return;
        }

        ParkingLot lot = campus.findParkingLot(lotId);

        if (lot == null) {
            System.out.println("Parking lot not found: " + lotId);
            return;
        }

        String lotName = lot.getLotId();

        String requiredZone =
                normalizeZone(lot.getZoneType());

        System.out.println("Campus: " + campus.getCampusName());
        System.out.println("Patrol vehicle entering: " + lotName);
        System.out.println("Required Zone: " + requiredZone);

        List<ParkingSpace> spaces = lot.getParkingSpaces();

        List<String> activePermitIds =
                portal.getActivePermitIds();

        int scanned = 0;

        for (MyParkingPortal.VehicleRegistration registration
                : portal.getAllRegistrations()) {

            ParkingSpace availableSpace = null;

            // Find the next available parking space.
            for (ParkingSpace space : spaces) {

                if (!space.isOccupied()) {
                    availableSpace = space;
                    break;
                }
            }

            if (availableSpace == null) {
                System.out.println(
                        "\nNo available parking spaces remaining."
                );
                break;
            }

            Vehicle vehicle = registration.getVehicle();

            String spaceType =
                    normalizeSpaceType(
                            availableSpace.getSpaceType()
                    );

            // Mark the parking space as occupied.
            availableSpace.setOccupied(true);

            System.out.println("\nScanning vehicle " + (scanned + 1) + "...");

            System.out.println("License Plate: " + vehicle.getLicensePlate());

            System.out.println("Assigned Space: " + availableSpace.getSpaceId());

            System.out.println("Space Type: " + spaceType);

            scanVehicle(
                    registration,
                    lotName,
                    requiredZone,
                    spaceType,
                    activePermitIds
            );

            scanned++;

            System.out.println("--------------------------------");
        }

        if (scanned == 0) {
            System.out.println("No vehicles scanned.");
        }

        System.out.println("\nPatrol simulation completed.");
        System.out.println("Total vehicles scanned: " + scanned);
        System.out.println("Occupied spaces: "
                + lot.getOccupiedSpaces());
        System.out.println("Available spaces: "
                + lot.getAvailableSpaces());
    }

    // Processes an individual vehicle scan.
    private void scanVehicle(
            MyParkingPortal.VehicleRegistration registration,
            String lotName,
            String requiredZone,
            String spaceType,
            List<String> activePermitIds) {

        Vehicle vehicle = registration.getVehicle();
        VirtualPermit permit = registration.getPermit();

        String permitId = null;
        String permitZone = null;
        boolean adaPermit = false;

        if (permit != null && permit.isActive()) {

            permitId = permit.getPermitId();

            permitZone =
                    normalizeZone(permit.getPermitZone());

            adaPermit = permit.hasADAPermit();
        }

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

        scanner.scan(record);
    }

    // Converts zone names into the enforcement engine's format.
    private String normalizeZone(String zone) {

        if (zone == null) {
            return null;
        }

        String normalized = zone.trim().toUpperCase();

        normalized = normalized.replace(" ", "_");

        return normalized;
    }

    // Converts parking-space names into the enforcement engine's format.
    private String normalizeSpaceType(String spaceType) {

        if (spaceType == null) {
            return "";
        }

        String normalized = spaceType.trim().toUpperCase();

        if (normalized.equals("ADA ACCESSIBLE")) {
            return "ADA";
        }

        if (normalized.equals("MOTORCYCLE")) {
            return "MOTORCYCLE";
        }

        if (normalized.equals("REGULAR")) {
            return "REGULAR";
        }

        if (normalized.equals("MOBILE PAYMENT SPACE")) {
            return "MOBILE_PAY";
        }

        return normalized;
    }

    // OLD VERSION: Kept temporarily so the existing PortalMenu
    // continues compiling until we update it.
    public void startPatrol(
            String lotName,
            String requiredZone,
            String spaceType) {

        System.out.println("\n================================");
        System.out.println("     UTRGV PARKING PATROL");
        System.out.println("================================");

        System.out.println("Patrol vehicle entering " + lotName);

        List<String> activePermitIds =
                portal.getActivePermitIds();

        int scanned = 0;

        for (MyParkingPortal.VehicleRegistration registration : portal.getAllRegistrations()) {

            System.out.println("\nScanning vehicle " + (++scanned) + "...");

            scanVehicle(
                    registration,
                    lotName,
                    normalizeZone(requiredZone),
                    normalizeSpaceType(spaceType),
                    activePermitIds
            );

            System.out.println("--------------------------------");
        }

        if (scanned == 0) {
            System.out.println("No registered vehicles to scan.");
        }

        System.out.println("\nPatrol simulation completed.");
        System.out.println("Total vehicles scanned: " + scanned);
    }
}