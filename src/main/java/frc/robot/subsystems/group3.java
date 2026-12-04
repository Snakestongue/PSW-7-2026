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
if (emergency == true) {
System.out.println("Stop");
}else{
    System.out.println ("continue")

} 
    }
    public void checkBattery() {
if (checkBattery<20)
System.out.println ("Low power mode");
else if (checkBattery < 50){
System.out.println("nothing");
}else if (checkBattery > 50){
System.out.println("nothing");
}
    public void checkPiece() {
if m
    }
}
