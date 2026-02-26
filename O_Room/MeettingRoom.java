
package O_Room;
import java.util.Scanner;

public class MeettingRoom extends Room{
    private int capacity;
    private Scanner scanner = new Scanner(System.in);

    
    public MeettingRoom() {
        super();
    }

  
    public MeettingRoom(String id, String name, double baseCost, int capacity) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }

  
    public int getCapacity() {
        return capacity;
    }

    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

   
    @Override
    public void addRoom() {
        super.addRoom();
        System.out.print("Enter capacity: ");
        capacity = scanner.nextInt();
    }

    
    @Override
    public void updateRoom() {
        super.updateRoom();
        System.out.print("Enter new capacity: ");
        capacity = scanner.nextInt();
    }

   
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println(", capacity: " + capacity);
    }
}

