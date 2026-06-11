/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ubuntuwatertankmaintenancemanagementsystem;

/**
 *
 * @author andries
 */
public class MMSystem {

    private WaterTank[] tanks;
    private int tankCount;

    public MMSystem(int maxTanks) {

        this.tanks = new WaterTank[maxTanks];
        this.tankCount = 0;
    }

    // Water Tank Array
    public WaterTank[] getTanks() {
        return tanks;
    }

    // Tank  Count 
    public int getTankCount() {
        return tankCount;
    }

    // Add Tank
    public void addTank(WaterTank tank) {

        if (tankCount < tanks.length) {
            tanks[tankCount] = tank;
            tankCount++;

            System.out.println("✅ Tank added to system");
        } else {
            System.out.println("🚫 Tank not added - System is full");
        }
    }

    public void displayAllWaterTanks() {

        if (tankCount == 0) {
            System.out.println("🚫 No tanks in the system");
            return;
        }

        System.out.println("\n\t📋 List of Water Tanks\t");
        for (int i = 0; i < tankCount; i++) {
            System.out.println("\n🔵 Tank " + (i + 1) + "\n-----------------------------------" + tanks[i] + "\t");
        }

    }

    // Find Tank
    public WaterTank findTankByID(int ID) {
        for (int i = 0; i < tankCount; i++) {

            if (tanks[i].getTankID() == ID) {
                System.out.println("✅ Tank " + ID + " found");
                return tanks[i];
            }

        }
        return null;
    }
}
