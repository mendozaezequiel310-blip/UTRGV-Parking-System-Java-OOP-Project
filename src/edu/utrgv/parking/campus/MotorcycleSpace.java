package edu.utrgv.parking.campus;

public class MotorcycleSpace extends ParkingSpace

{
public MotorcycleSpace(String spaceId)
{
    super(spaceId);
}


//Overrides the abstract method from ParkingSpace
@Override
public String getSpaceType()
{
    return "Motorcycle";
    
}

}