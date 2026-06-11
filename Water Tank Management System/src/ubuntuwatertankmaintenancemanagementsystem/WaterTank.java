/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ubuntuwatertankmaintenancemanagementsystem;

/**
 *
 * @author andries
 */
public class WaterTank {

    private String tankName;
    private String location;
    private int tankID;
    private boolean isOperational;
    private boolean isAssigned;

    public WaterTank(String tankName, String location, int tankID, boolean isOperational, boolean isAssigned) {

        this.tankName = tankName;
        this.location = location;
        this.tankID = tankID;
        this.isOperational = isOperational;
        this.isAssigned = isAssigned;

    }

    // Tank Name
    public String getTankName() {
        return tankName;
    }

    public void setTankName(String tankName) {
        this.tankName = tankName;
    }

    // Location
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Tank ID
    public int getTankID() {
        return tankID;
    }

    public void setTankID(int tankID) {
        this.tankID = tankID;
    }

    // Operational
    public boolean getIsOperational() {
        return isOperational;
    }

    public void setIsOperational(boolean isOperational) {
        this.isOperational = isOperational;
    }

    // Assigned
    public boolean getIsAssigned() {
        return isAssigned;
    }

    public void setIsAssigned(boolean isAssigned) {
        this.isAssigned = isAssigned;
    }

    // ToString Display
    @Override
    public String toString() {
        return "\n💧 \tWater Tank Details\t 💦\n"
                + "-----------------------------------"
                + "\nTank Name:\t" + tankName
                + "\nLocation:\t" + location
                + "\nTank ID:\t" + tankID
                + "\nOperational:\t" + isOperational
                + "\nAssigned:\t" + isAssigned
                + "\n-----------------------------------";
    }

}
