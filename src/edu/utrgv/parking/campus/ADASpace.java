package edu.utrgv.parking.campus;

public class ADASpace extends ParkingSpace{
    public ADASpace(String spaceId)
    {
        super(spaceId);

    }

    //Overrides abstract method from ParkingSpace
    @Override
    public String getSpaceType()
    {
        return "ADA Accessible";

    }
}