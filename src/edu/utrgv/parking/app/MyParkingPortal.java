package edu.utrgv.parking.app;

import edu.utrgv.parking.model.*;

import java.util.*;

public class MyParkingPortal {

    private final CitationLogger logger;

    private final Map<String, CampusMember> members;
    private final Map<String, VehicleRegistration> registrations;

    public MyParkingPortal(CitationLogger logger) {

        this.logger = logger;
        this.members = new HashMap<>();
        this.registrations = new HashMap<>();
    }

    // Register a campus member
    public void registerMember(CampusMember member) {

        if (member == null) {
            System.out.println("Invalid campus member.");
            return;
        }

        members.put(member.getId(), member);

        System.out.println("Campus member registered successfully!");
        System.out.println("Name: " + member.getName());
        System.out.println("Type: " + member.getMemberType());
    }

    // Find a campus member by ID
    public CampusMember getMember(String id) {

        if (id == null) {
            return null;
        }

        return members.get(id.trim());
    }

    // Register a vehicle and associate it with a permit
    public boolean registerVehicle(
            CampusMember member,
            Vehicle vehicle,
            VirtualPermit permit) {

        if (member == null || vehicle == null) {
            System.out.println("Invalid registration information.");
            return false;
        }

        String plate = vehicle.getLicensePlate()
                .trim().toUpperCase();

        if (!members.containsKey(member.getId())) {
            System.out.println("Member must be registered first.");
            return false;
        }

        if (registrations.containsKey(plate)) {
            System.out.println("License plate already registered.");
            return false;
        }

        if (permit != null) {

            if (permit.getOwner() != member) {
                System.out.println("Permit owner does not match member.");
                return false;
            }

            if (!permit.isActive()) {
                System.out.println("Permit is inactive.");
                return false;
            }

            if (!permit.addVehicle(vehicle)) {
                System.out.println("Vehicle could not be added to permit.");
                return false;
            }
        }

        registrations.put(
                plate,
                new VehicleRegistration(member, vehicle, permit)
        );

        System.out.println("Vehicle registered successfully!");
        System.out.println("License Plate: " + plate);
        System.out.println("Owner: " + member.getName());

        if (permit != null) {
            System.out.println("Permit: " + permit.getPermitId());
            System.out.println("Zone: " + permit.getPermitZone());
        } else {
            System.out.println("Permit: None");
        }

        return true;
    }

    // Find a vehicle registration by license plate
    public VehicleRegistration getRegistration(String plate) {

        if (plate == null) {
            return null;
        }

        return registrations.get(plate.trim().toUpperCase());
    }

    // Get all vehicle registrations
    public Collection<VehicleRegistration> getAllRegistrations() {

        return Collections.unmodifiableCollection(
                registrations.values()
        );
    }

    // Get IDs of all active permits
    public List<String> getActivePermitIds() {

        List<String> permitIds = new ArrayList<>();

        for (VehicleRegistration registration : registrations.values()) {

            VirtualPermit permit = registration.getPermit();

            if (permit != null && permit.isActive()) {
                permitIds.add(permit.getPermitId());
            }
        }

        return permitIds;
    }

    // Display registered vehicles
    public void viewVehicles() {

        System.out.println("\n===== REGISTERED VEHICLES =====");

        if (registrations.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }

        for (VehicleRegistration registration : registrations.values()) {

            System.out.println("----------------------------");
            System.out.println("Owner: "
                    + registration.getMember().getName());

            System.out.println("Member Type: "
                    + registration.getMember().getMemberType());

            System.out.println("Vehicle: "
                    + registration.getVehicle());

            VirtualPermit permit = registration.getPermit();

            if (permit != null) {
                System.out.println("Permit: " + permit);
                System.out.println("Active: " + permit.isActive());
            } else {
                System.out.println("Permit: None");
            }
        }
    }

    // Display parking permits
    public void viewPermit(String plate) {

        VehicleRegistration registration = getRegistration(plate);

        if (registration == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        VirtualPermit permit = registration.getPermit();

        if (permit == null) {
            System.out.println("No parking permit assigned.");
            return;
        }

        System.out.println("\n===== PARKING PERMIT =====");
        System.out.println("Permit ID: " + permit.getPermitId());
        System.out.println("Owner: "
                + permit.getOwner().getName());
        System.out.println("Zone: " + permit.getPermitZone());
        System.out.println("Active: " + permit.isActive());
        System.out.println("ADA: " + permit.hasADAPermit());
    }

    // Display citations for a specific license plate
    public void viewCitations(String plate) {

        List<String[]> citations =
                logger.getCitationsByPlate(plate);

        System.out.println("\n===== MY PARKING CITATIONS =====");

        if (citations.isEmpty()) {
            System.out.println("No citations found.");
            return;
        }

        for (String[] citation : citations) {

            System.out.println("----------------------------");
            System.out.println("Citation ID: " + citation[0]);
            System.out.println("License Plate: " + citation[1]);
            System.out.println("Lot: " + citation[2]);
            System.out.println("Violation: " + citation[3]);
            System.out.println("Fine: $" + citation[4]);
            System.out.println("Date: " + citation[5]);
            System.out.println("Boot Flagged: " + citation[6]);
        }
    }

    // Submit a citation appeal
    public void submitAppeal(String plate, String reason) {

        if (getRegistration(plate) == null) {
            System.out.println("Vehicle is not registered.");
            return;
        }

        if (reason == null || reason.trim().isEmpty()) {
            System.out.println("Appeal reason cannot be empty.");
            return;
        }

        List<String[]> citations =
                logger.getCitationsByPlate(plate);

        if (citations.isEmpty()) {
            System.out.println("No citation found for this vehicle.");
            return;
        }

        logger.logAppeal(plate.trim().toUpperCase(), reason);

        System.out.println("Appeal submitted successfully!");
        System.out.println("Status: Pending Review");
    }

    // Inner class connecting a member, vehicle, and permit
    public static class VehicleRegistration {

        private final CampusMember member;
        private final Vehicle vehicle;
        private final VirtualPermit permit;

        public VehicleRegistration(
                CampusMember member,
                Vehicle vehicle,
                VirtualPermit permit) {

            this.member = member;
            this.vehicle = vehicle;
            this.permit = permit;
        }

        public CampusMember getMember() {
            return member;
        }

        public Vehicle getVehicle() {
            return vehicle;
        }

        public VirtualPermit getPermit() {
            return permit;
        }
    }
}