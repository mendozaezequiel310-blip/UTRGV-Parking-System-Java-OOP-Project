package edu.utrgv.parking.campus;

public abstract class ParkingSpace
{
    private String spaceId; //ID for parking space
    private boolean occupied; // is space taken

    public ParkingSpace(String spaceId)
    {

        this.spaceId = spaceId;
        this.occupied = false;

    }

// Getters
    public String getSpaceId()
    {
        return spaceId;
    }

    public boolean isOccupied()
    {
        return occupied;

    }

    // Setters
    public void setSpaceid(String spaceId)
    {

        this.spaceId = spaceId;
    }

    public void setOccupied(boolean occupied) 
    {
    
        this.occupied = occupied;
    }

    // Abstract method
    public abstract String getSpaceType();

    








}