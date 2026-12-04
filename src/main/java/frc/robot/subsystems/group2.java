//Group 2 had done methods!
package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class group2 extends SubsystemBase
{
    public final TalonFX motor1 = new TalonFX(group2Constants.motor1Id);
    public final TalonFX motor2 = new TalonFX(group2Constants.motor2Id);
    
    //Create 2 motors using TalonFX
    //Method #1: Should stop both motors
    //Method #2: Should move both motors in the positive direction
    //Method #3: Should move both motors in the negative direction
    
    //USE CONSTANTS!!!

    public void stopMotors()
    {
        motor1.stopMotor();
        motor2.stopMotor();
    }
    public void moveForward()
    {
        motor1.setThrottle(group2Constants.motorSpeed);
        motor2.setThrottle(group2Constants.motorSpeed);
    }
    public void moveBackward()
    {
        motor1.setThrottle(-group2Constants.motorSpeed);
        motor2.setThrottle(-group2Constants.motorSpeed);
    }
}
