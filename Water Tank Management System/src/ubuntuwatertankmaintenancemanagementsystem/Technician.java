/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ubuntuwatertankmaintenancemanagementsystem;

/**
 *
 * @author andries
 */
public class Technician {

    private String name;
    private int technicianID;
    private WaterTank[] assignedTanks;
    private int assignedTankCount;

    public Technician(String name, int technicianID, int maxWaterTanks) {
        this.name = name;
        this.technicianID = technicianID;
        this.assignedTanks = new WaterTank[maxWaterTanks];
        this.assignedTankCount = 0;
    }

    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Technician ID
    public int getTechnicianID() {
        return technicianID;
    }

    public void setTechnicianID(int technicianID) {
        this.technicianID = technicianID;
    }

    // Assigned Tanks
    public WaterTank[] getAssignedTanks() {
        return assignedTanks;
    }

    public void setAssignedTanks(WaterTank[] assignedTanks) {
        this.assignedTanks = assignedTanks;
    }

    // Assigned Tanks Count
    public int getAssignedTankCount() {
        return assignedTankCount;
    }

    public void setAssignedTankCount(int assignedTankCount) {
        this.assignedTankCount = assignedTankCount;
    }

    // Assign Tank
    public void assignTank(WaterTank tank) {

        if (!tank.getIsAssigned() && assignedTankCount < assignedTanks.length) {
            assignedTanks[assignedTankCount] = tank;
            assignedTankCount++;
            tank.setIsAssigned(true);

            System.out.println("✅ Tank assigned to " + name);
        } else {
            System.out.println("🚫 Tank not assigned");
        }
    }

    public void displayAssignedTanks() {
        // Display Message for a technician with no tanks assigned
        if (assignedTankCount == 0) {
            System.out.println("\n🔧 \tTechnician Details\t 🧰\n"
                    + "-----------------------------------"
                    + "\nName:\t" + name
                    + "\nTechnician ID:\t" + technicianID
                    + "\nNumber of Assigned Tanks:\t" + assignedTankCount
                    + "\n-----------------------------------");
            System.out.println("\n🦺 No tank are assigned to " + name);
            return;
        }

        // Display message for a technician who has tanks assigned
        System.out.println("\n🔧 \tTechnician Details\t 🧰\n"
                + "-----------------------------------"
                + "\nName:\t" + name
                + "\nTechnician ID:\t" + technicianID
                + "\nNumber of Assigned Tanks:\t" + assignedTankCount
                + "\n-----------------------------------");

        System.out.println("\n🦺 Tanks Assigned to " + name + ":");

        for (int i = 0; i < assignedTankCount; i++) {
            System.out.println("\n🔵 Tank " + (i + 1) + "\n-----------------------------------" + assignedTanks[i] + "\t");
        }
    }
}
