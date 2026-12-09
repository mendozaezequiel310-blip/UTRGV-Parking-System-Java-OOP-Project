package edu.utrgv.parking.campus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// represents parking lot with multiple parking spaces
public class ParkingLot
{
    //Private attributes for encapsulation.

    private String lotId;
    private String zoneType;
    private ArrayList<ParkingSpace> parkingSpaces;

    // Constructor: initializes the parking lot id, zonetype, and empty list of spaces
    public ParkingLot(String lotId, String zoneType)
    {
        this.lotId=lotId;
        this.zoneType = zoneType;
        this.parkingSpaces = new ArrayList<ParkingSpace>();
    }


    // Returns parking lot ID
    public String getLotId()
    {

        return lotId;

    }

    // Returns the designated parking zone
    public String getZoneType()
    {
        return zoneType;
    }

    // Returns the lsit of parking spaces
    public List<ParkingSpace> getParkingSpaces() 
    {
    return Collections.unmodifiableList(parkingSpaces);
    }

    // Updates parking lot ID
    public void setLotId(String lotId)
    {
        this.lotId = lotId;

    }

    // updates designated parking zone
    public void setZoneType(String zoneType)
    {
        this.zoneType = zoneType;
    }

    // Adds parking space to parking lot
    public void addParkingSpace(ParkingSpace space)
    {
        parkingSpaces.add(space);
    }

    //Removes a parking space fromo parking lot
    public void removeParkingSpace(ParkingSpace space)
    {
        parkingSpaces.remove(space);
    }

    // Returns the total number of spaces
    public int getTotalSpaces()
    {
        return parkingSpaces.size();
    }

    // counts and returns number of available spaces
    public int getAvailableSpaces()
    {
        int count= 0;
        for(ParkingSpace space : parkingSpaces)
        {
            if(!space.isOccupied())
            {
                count++;
            }
        }
        return count;
    }

    // returns number of occupied parking spaces.
    public int getOccupiedSpaces()
    {
        return getTotalSpaces() - getAvailableSpaces();
    }






}