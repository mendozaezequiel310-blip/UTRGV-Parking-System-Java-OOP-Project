package edu.utrgv.parking.campus;

public class MotorcycleSpace extends ParkingSpace

{
public MotorcycleSpace(String spaceId)
{
    super(spaceId);
}


//Overrides teh abstract method from ParkingSpace
@Overrride
public String getSpaceType()
{
    return "Motorcycle";
    
}

}