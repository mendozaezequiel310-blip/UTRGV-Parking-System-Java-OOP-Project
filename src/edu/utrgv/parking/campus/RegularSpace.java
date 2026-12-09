package edu.utrgv.parking.campus;

public class RegularSpace extends ParkingSpace
{

//Constructor: pass space Id to parent construtor
public RegularSpace(String spaceId)
{
super(spaceId);

}


//Overrides method from ParkingSpace to identify this as regular space
@Override
public String getSpaceType()
{
    return "Regular";
}


}