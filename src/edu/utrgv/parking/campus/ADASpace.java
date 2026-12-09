package edu.utrgv.parking.campus;

public class ADASpace(String spaceId)
{
    super(spaceId);

}

//Overrides abstract method from PArkingSpace
@Override
public String getSpaceType()
{
    return "ADA Accessible";

}