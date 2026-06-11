/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ubuntuwatertankmaintenancemanagementsystem;

import java.util.Scanner;

/**
 *
 * @author andries
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Welcome welcome = new Welcome();
        welcome.displayMessage();
        System.out.println();

        MMSystem system = new MMSystem(10);

        // Water Tanks
        WaterTank[] tanks = new WaterTank[7];

        tanks[0] = new WaterTank("Tank A", "Okahanja", 102, true, true);
        tanks[1] = new WaterTank("Tank B", "Windhoek", 101, true, false);
        tanks[2] = new WaterTank("Tank C", "Swakopmund", 111, false, false);
        tanks[3] = new WaterTank("Tank D", "Walvis Bay", 112, true, false);
        tanks[4] = new WaterTank("Tank E", "Mariental", 121, true, false);
        tanks[5] = new WaterTank("Tank F", "Keetmanshoop", 122, true, false);
        tanks[6] = new WaterTank("Tank G", "Karibib", 113, false, false);

        for (WaterTank tank : tanks) {
            system.addTank(tank);
        }

        // Technicians
        Technician[] techs = new Technician[5];

        techs[0] = new Technician("Andries", 1, 5);
        techs[1] = new Technician("Daniel", 2, 7);
        techs[2] = new Technician("James", 3, 9);
        techs[3] = new Technician("Emily", 4, 6);
        techs[4] = new Technician("Rose", 5, 4);

        tanks[0].setTankName("Tank H");
        tanks[0].setLocation("Usakos");
        tanks[0].setTankID(114);
        tanks[0].setIsOperational(false);
        tanks[0].setIsAssigned(false);

        // Display First Tank Details
        System.out.println("\nTank Name:\t" + tanks[0].getTankName());
        System.out.println("Tank Location:\t" + tanks[0].getLocation());
        System.out.println("Tank ID:\t" + tanks[0].getTankID());
        System.out.println("Operational:\t" + tanks[0].getIsOperational());
        System.out.println("Assigned:\t" + tanks[0].getIsAssigned());

        // Display First Technician Details
        System.out.println("\nTechnician Name:\t" + techs[0].getName());
        System.out.println("Technician ID:\t\t" + techs[0].getTechnicianID());
        System.out.println("Number of Tanks:\t" + techs[0].getAssignedTankCount());

        // Display All Technicians Details 
        for (Technician tech : techs) {
            System.out.println("\nTechnician Name:\t" + tech.getName());
            System.out.println("Technician ID:\t\t" + tech.getTechnicianID());
        }

        // Menu
        Scanner input = new Scanner(System.in);
        int option;

        do {

            System.out.println("\n📝 MENU\n" + "-----------------------------------------------");
            System.out.println("1 • Add New Tank");
            System.out.println("2 • View All Tanks");
            System.out.println("3 • Assign Tank to First Technician");
            System.out.println("4 • View Assigned Tanks for the Fist Technician");
            System.out.println("0 • Exit");
            System.out.print("-----------------------------------------------\n" + "Enter an option: ");

            option = input.nextInt();

            switch (option) {

                case 1:
                    addNewTank(system, input);
                    break;

                case 2:
                    displayTanks(system);
                    break;

                case 3:
                    assignTank(system, techs[0], input);
                    break;

                case 4:
                    displayAssignedTanks(techs[0]);
                    break;

                case 0:
                    System.out.println("❌ EXITED");
                    break;

                default:
                    System.out.println("Invailid Option");

            }

        } while (option != 0);
    }

    // Add New Tank
    public static void addNewTank(MMSystem system, Scanner input) {

        System.out.print("Enter Tank Name: ");
        input.nextLine();
        String name = input.nextLine();

        System.out.print("Enter Location: ");
        String location = input.nextLine();

        System.out.print("Enter Tank ID: ");
        int id = input.nextInt();

        if (system.findTankByID(id) != null) {
            System.out.println(" Tank ID already exists");
            return;
        }

        WaterTank tank = new WaterTank(name, location, id, true, false);
        system.addTank(tank);
    }

    // Display All Tanks 
    public static void displayTanks(MMSystem system) {
        system.displayAllWaterTanks();

    }

    // Assign Tank to First Technician
    public static void assignTank(MMSystem system, Technician tech, Scanner input) {

        System.out.print("Enter Tank ID: ");
        int id = input.nextInt();

        WaterTank tank = system.findTankByID(id);

        if (tank != null) {
            tech.assignTank(tank);
        } else{
            System.out.println("🚫 Tank not found");
        }

    }

    // Display Tanks Asssigned to First Technician
    public static void displayAssignedTanks(Technician tech) {
        tech.displayAssignedTanks();
    }
}
