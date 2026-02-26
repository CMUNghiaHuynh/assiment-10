package O_Room;
import java.util.*;

import java.util.Scanner;


public class Room implements IRoom {

    private String id;
    private String name;
    private double baseCost;

    Scanner sc = new Scanner(System.in);

    
    public Room() {
    }

   
    public Room(String id, String name, double baseCost) {
        this.id = id;
        this.name = name;
        this.baseCost = baseCost;
    }

  
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBaseCost() {
        return baseCost;
    }

   
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }

    @Override
    public void addRoom() {
        System.out.print("Id: ");
        setId(sc.nextLine());

        System.out.print("Name: ");
        setName(sc.nextLine());

        System.out.print("Base cost: ");
        setBaseCost(sc.nextDouble());
        sc.nextLine(); 
    }
    @Override
    public void updateRoom() {
        System.out.print("New name: ");
        setName(sc.nextLine());

        System.out.print("New base cost: ");
        setBaseCost(sc.nextDouble());
        sc.nextLine();
    }

    @Override
    public void displayDetails() {
        System.out.println("Id: " + id +
                ", Name: " + name +
                ", Base cost: " + baseCost);
    }
}

