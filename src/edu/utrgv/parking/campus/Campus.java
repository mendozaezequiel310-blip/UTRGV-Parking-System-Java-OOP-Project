package edu.utrgv.parking.campus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Represents a UTRGV campus containing multiple parking lots.
public class Campus {

    // Private attributes for encapsulation.
    private String campusName;
    private ArrayList<ParkingLot> parkingLots;

    // Constructor: initializes the campus name and an empty list of parking lots.
    public Campus(String campusName) {
        this.campusName = campusName;
        this.parkingLots = new ArrayList<ParkingLot>();
    }

    // Returns the campus name.
    public String getCampusName() {
        return campusName;
    }

    // Updates the campus name.
    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    // Returns the list of parking lots.
    public List<ParkingLot> getParkingLots() {
        return Collections.unmodifiableList(parkingLots);
    }

    // Adds a parking lot to the campus.
    public void addParkingLot(ParkingLot lot) {
        parkingLots.add(lot);
    }

    // Removes a parking lot from the campus.
    public void removeParkingLot(ParkingLot lot) {
        parkingLots.remove(lot);
    }

    // Returns the total number of parking lots.
    public int getTotalLots() {
        return parkingLots.size();
    }

    // Searches for a parking lot using its ID.
    public ParkingLot findParkingLot(String lotId) {
        for (ParkingLot lot : parkingLots) {
            if (lot.getLotId().equals(lotId)) {
                return lot;
            }
        }

        // Returns null if the parking lot is not found.
        return null;
    }

    // Returns the total number of parking spaces
    // across all parking lots on the campus.
    public int getTotalSpaces() {
        int total = 0;

        for (ParkingLot lot : parkingLots) {
            total += lot.getTotalSpaces();
        }

        return total;
    }

    // Returns the total number of available parking spaces
    // across all parking lots on the campus.
    public int getAvailableSpaces() {
        int total = 0;

        for (ParkingLot lot : parkingLots) {
            total += lot.getAvailableSpaces();
        }

        return total;
    }

    // Returns the total number of occupied parking spaces.
    public int getOccupiedSpaces() {
        return getTotalSpaces() - getAvailableSpaces();
    }
}