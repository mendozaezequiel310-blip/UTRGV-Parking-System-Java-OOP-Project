package edu.utrgv.parking.campus;

public class MobilePaySpace extends ParkingSpace implements payable
{
private double hourlyRate;

// Constructor: initialized parking space Id
public MobilePaySpace(String spaceId, double hourlyRate)
{
    super(spaceId);
    this.hourlyRate = hourlyRate;

}

//Returns hourly parking rate
public double getHourlyRate()
{
    return hourlyRate;


}
// updates hourly parking rate
public void setHourlyRate(double hourlyRate)
{
    this.hourlyRate = hourlyRate;
}


// Overrides abstract method from ParkingSpace
//to identify this as mobile payment space
@Override
public String getSpaceType(){
    return "Mobile Payment Space";
}

@Override
public double calculateFee(double hours)
{
    return hourlyRate * hours;
    
}

}