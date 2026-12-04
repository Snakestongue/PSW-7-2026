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
        if(emergency == false){
        System.out.println ("Emergency please fix the code");
        }else if(emergency == true){
        System.out.println ("No Emergencys detected");
        }

        }
    public void checkBattery() {
       if(battery < 20){
        System.out.println ("Extremely low battery lasts 1 hour");
       } else if(battery < 50){
        System.out.println ("Low battery lasts 3 hours");
        } else if(battery > 50){
        System.out.println ("Battery high will last the rest of the day");
        }
    }

    public void checkPiece() {
        if(hasPiece == true){
        System.out.println ("Robot in game piece");
         } else if(hasPiece == false){
            System.out.println ("Game piece undected please register game piece");
        }
    }
}
