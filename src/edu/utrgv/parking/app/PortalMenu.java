package edu.utrgv.parking.app;

import edu.utrgv.parking.model.*;
import edu.utrgv.parking.campus.*;

import java.util.Scanner;

public class PortalMenu {

    private final MyParkingPortal portal;
    private final PatrolSimulation patrol;
    private final Scanner input;
    private final Campus campus;

    public PortalMenu(
            MyParkingPortal portal,
            PatrolSimulation patrol,
            Scanner input,
            Campus campus) {

        this.portal = portal;
        this.patrol = patrol;
        this.input = input;
        this.campus = campus;
    }

    // Clear Windows terminal
    private void clearScreen() {

        try {
            new ProcessBuilder("cmd", "/c", "cls")
                    .inheritIO()
                    .start()
                    .waitFor();

        } catch (Exception e) {

            // Fallback if terminal clearing is unavailable
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public void start() {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("================================");
            System.out.println("       UTRGV myParking");
            System.out.println("================================");
            System.out.println("1. Register Campus Member");
            System.out.println("2. Register Vehicle and Permit");
            System.out.println("3. View Registered Vehicles");
            System.out.println("4. View Parking Permit");
            System.out.println("5. View Citations");
            System.out.println("6. Submit Citation Appeal");
            System.out.println("7. Start LPR Patrol");
            System.out.println("8. View Campus Parking Lots");
            System.out.println("0. Exit");

            System.out.print("\nSelect an option: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    registerMember();
                    break;

                case "2":
                    registerVehicle();
                    break;

                case "3":
                    portal.viewVehicles();
                    break;

                case "4":
                    viewPermit();
                    break;

                case "5":
                    viewCitations();
                    break;

                case "6":
                    submitAppeal();
                    break;

                case "7":
                    startPatrol();
                    break;

                case "8":
                    viewParkingLots();
                    break;

                case "0":
                    running = false;
                    System.out.println("Thank you for using UTRGV myParking!");
                    break;

                default:
                    System.out.println("Invalid selection.");
            }

            if (running) {
                System.out.println("\nPress ENTER to return to the main menu...");
                input.nextLine();
            }
        }
    }

    private void registerMember() {

        System.out.println("\n===== REGISTER CAMPUS MEMBER =====");

        System.out.println("1. Student");
        System.out.println("2. Faculty");
        System.out.println("3. Resident");
        System.out.println("4. Visitor");

        System.out.print("Select member type: ");
        String type = input.nextLine();

        System.out.print("Enter ID: ");
        String id = input.nextLine().trim();

        System.out.print("Enter name: ");
        String name = input.nextLine().trim();

        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("Invalid information.");
            return;
        }

        CampusMember member;

        switch (type) {

            case "1":
                member = new Student(id, name);
                break;

            case "2":
                member = new Faculty(id, name);
                break;

            case "3":
                member = new Resident(id, name);
                break;

            case "4":
                member = new Visitor(id, name);
                break;

            default:
                System.out.println("Invalid member type.");
                return;
        }

        portal.registerMember(member);
    }

    private void registerVehicle() {

        System.out.println("\n===== REGISTER VEHICLE =====");

        System.out.print("Enter campus member ID: ");
        String id = input.nextLine().trim();

        CampusMember member = portal.getMember(id);

        if (member == null) {
            System.out.println("Campus member not found.");
            return;
        }

        System.out.print("Enter license plate: ");
        String plate = input.nextLine().trim().toUpperCase();

        System.out.print("Enter vehicle type (CAR/MOTORCYCLE): ");
        String vehicleType = input.nextLine().trim().toUpperCase();

        if (plate.isEmpty() ||
                !(vehicleType.equals("CAR") ||
                  vehicleType.equals("MOTORCYCLE"))) {

            System.out.println("Invalid vehicle information.");
            return;
        }

        Vehicle vehicle = new Vehicle(plate, vehicleType);

        System.out.println("\nSelect Permit:");
        System.out.println("1. Zone 1");
        System.out.println("2. Zone 2");
        System.out.println("3. Zone 3");
        System.out.println("4. Evening Permit");
        System.out.println("0. No Permit");

        System.out.print("Select option: ");
        String permitChoice = input.nextLine();

        VirtualPermit permit;

        String permitId = "P-" + member.getId();

        switch (permitChoice) {

            case "1":
                permit = new Zone1Permit(permitId, member);
                break;

            case "2":
                permit = new Zone2Permit(permitId, member);
                break;

            case "3":
                permit = new Zone3Permit(permitId, member);
                break;

            case "4":
                permit = new EveningPermit(permitId, member);
                break;

            case "0":
                permit = null;
                break;

            default:
                System.out.println("Invalid permit selection.");
                return;
        }

        portal.registerVehicle(member, vehicle, permit);
    }

    private void viewPermit() {

        System.out.print("Enter license plate: ");
        String plate = input.nextLine().trim();

        portal.viewPermit(plate);
    }

    private void viewCitations() {

        System.out.print("Enter license plate: ");
        String plate = input.nextLine().trim();

        portal.viewCitations(plate);
    }

    private void submitAppeal() {

        System.out.print("Enter license plate: ");
        String plate = input.nextLine().trim();

        System.out.print("Enter appeal reason: ");
        String reason = input.nextLine().trim();

        portal.submitAppeal(plate, reason);
    }

    private void viewParkingLots() {

        System.out.println("\n===== CAMPUS PARKING LOTS =====");

        if (campus.getParkingLots().isEmpty()) {
            System.out.println("No parking lots available.");
            return;
        }

        for (ParkingLot lot : campus.getParkingLots()) {

            System.out.println("\nLot ID: " + lot.getLotId());
            System.out.println("Zone: " + lot.getZoneType());

            for (ParkingSpace space : lot.getParkingSpaces()) {

                String status = space.isOccupied()
                        ? "Occupied"
                        : "Available";

                System.out.println(
                        space.getSpaceId()
                        + " | " + space.getSpaceType()
                        + " | " + status
                );
            }
        }
    }

    private void startPatrol() {

        System.out.println("\n===== START LPR PATROL =====");

        viewParkingLots();

        System.out.print("\nEnter parking lot ID: ");

        String lotId = input.nextLine().trim().toUpperCase();

        if (campus.findParkingLot(lotId) == null) {
            System.out.println("Parking lot not found.");
            return;
        }

        patrol.startPatrol(campus, lotId);
    }
}