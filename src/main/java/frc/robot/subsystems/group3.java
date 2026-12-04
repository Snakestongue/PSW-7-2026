//Group 3 had done basic Java!
package frc.robot.subsystems;
public class group3 {
// 1. checkEmergency(): Check if there's an emergency.
// 2. checkBattery(): Check if a battery is low(<20), medium(<50), or high enough(>50).
// 3. checkPiece(): Check whether the robot has a game piece.
// Only if statements and print statements will be needed!!!
    int distance = 45;
    int battery = 30;
    boolean hasPiece = true;
    boolean emergency = false;
    public void checkEmergency() { 
        if (emergency==true){
        System.out.println ("Emergency dectected");
        }
        else if (emergency==false){
        System.out.println ("Emergency not detected");
        }

    }
    public void checkBattery() {
        if (battery<20){
            System.out.println ("Battery has sufficient charge");
        }
        else if (battery<50){
        System.out.println ("Battery has medium charge.");
        }
        else if (battery>50){
        System.out.println ("battery has insuffient charge");
        }

    }
    public void checkPiece() {

    }
}
