package nutella;


import javax.swing.JOptionPane;


abstract class WaterTank {
 protected int capacity;
 protected int currentLevel;

 public WaterTank(int capacity) {
     this.capacity = capacity;
     this.currentLevel = 0;
 }


 public abstract void fillTank(int liters);
 public abstract void useWater(int liters);
 public abstract String checkStatus();
}


class HomeTank extends WaterTank {
 public HomeTank() {
     super(200); 
 }


 public void fillTank(int liters) {
     if (currentLevel + liters > capacity) {
         liters = capacity - currentLevel; 
     }
     currentLevel += liters;
     JOptionPane.showMessageDialog(null, liters + " liters added. Current level: " 
                                     + currentLevel + "/" + capacity);
 }


 public void useWater(int liters) {
     if (liters > currentLevel) {
         liters = currentLevel; 
     }
     currentLevel -= liters;
     JOptionPane.showMessageDialog(null, liters + " liters used. Current level: " 
                                     + currentLevel + "/" + capacity);
 }


 public String checkStatus() {
     if (currentLevel == 0) return "Tank is Empty!";
     else if (currentLevel == capacity) return "Tank is Full!";
     else return "Tank is In Use.";
 }
}


class BuildingTank extends WaterTank {
 public BuildingTank() {
     super(1000); 
 }


 public void fillTank(int liters) {
     if (currentLevel + liters > capacity) {
         liters = capacity - currentLevel;
     }
     currentLevel += liters;
     JOptionPane.showMessageDialog(null, liters + " liters added. Current level: " 
                                     + currentLevel + "/" + capacity);
 }


 public void useWater(int liters) {
     if (liters > currentLevel) {
         liters = currentLevel;
     }
     currentLevel -= liters;
     JOptionPane.showMessageDialog(null, liters + " liters used. Current level: " 
                                     + currentLevel + "/" + capacity);
 }


 public String checkStatus() {
     if (currentLevel == 0) return "Tank is Empty!";
     else if (currentLevel == capacity) return "Tank is Full!";
     else return "Tank is In Use.";
 }
}


public class WaterTankProgram {
 public static void main(String[] args) {
     String choice = JOptionPane.showInputDialog("Enter type of tank:\n(1) HomeTank (200L)\n(2) BuildingTank (1000L)");
     WaterTank tank;

     if (choice.equals("1")) {
         tank = new HomeTank();
     } else {
         tank = new BuildingTank();
     }

     boolean running = true;

     while (running) {
         String action = JOptionPane.showInputDialog("Choose action:\n1. Fill Tank\n2. Use Water\n3. Check Status");
         switch (action) {
             case "1":
                 int fillLiters = Integer.parseInt(JOptionPane.showInputDialog("Enter liters to fill:"));
                 tank.fillTank(fillLiters);
                 break;
             case "2":
                 int useLiters = Integer.parseInt(JOptionPane.showInputDialog("Enter liters to use:"));
                 tank.useWater(useLiters);
                 break;
             case "3":
                 JOptionPane.showMessageDialog(null, tank.checkStatus());
                 break;
             default:
                 JOptionPane.showMessageDialog(null, "Invalid choice!");
         }

         String status = tank.checkStatus();
         JOptionPane.showMessageDialog(null, status);

         if (status.equals("Tank is Empty!") || status.equals("Tank is Full!")) {
             JOptionPane.showMessageDialog(null, "Program ended.");
             running = false;
         }
     }
 }
}
