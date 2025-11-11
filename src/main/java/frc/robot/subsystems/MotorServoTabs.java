// package frc.robot.subsystems;

// import com.studica.frc.TitanQuad;
// import com.studica.frc.TitanQuadEncoder;

// import edu.wpi.first.networktables.NetworkTableEntry;
// import edu.wpi.first.wpilibj.DigitalInput;
// import edu.wpi.first.wpilibj.Servo;
// import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
// import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;







// public class MotorServoTabs extends SubsystemBase {

//     private static ShuffleboardTab SensorsTab = Shuffleboard.getTab("Motors and Servo");

//     private NetworkTableEntry limitSB = SensorsTab.add("Limit", false).getEntry();
//     private NetworkTableEntry leftMotorEncSB = SensorsTab.add("Left Motor Enc", 0).getEntry();
//     private NetworkTableEntry rightMotorEncSB = SensorsTab.add("Right Motor Enc", 0).getEntry();
//     private NetworkTableEntry backMotorEncSB = SensorsTab.add("Back Motor Enc", 0).getEntry();
//     private NetworkTableEntry liftMotorEncSB = SensorsTab.add("Lift Motor Enc", 0).getEntry();
//     private NetworkTableEntry servoMotorCapSB = SensorsTab.add("Servo One", 0).getEntry();
//     private NetworkTableEntry rightMotorSB = SensorsTab.add("Right Motor Speed", 0).getEntry();
//     private NetworkTableEntry leftMotorSB = SensorsTab.add("Left Motor Speed", 0).getEntry();
//     private NetworkTableEntry backMotorSB = SensorsTab.add("Back Motor Speed", 0).getEntry();
//     private NetworkTableEntry liftMotorSB = SensorsTab.add("Lift Motor Speed", 0).getEntry();

//     private DigitalInput limit;

//     private TitanQuad rightMotor;
//     private TitanQuad leftMotor;
//     private TitanQuad backMotor;
//     private TitanQuad liftMotor;

//     private TitanQuadEncoder rightEnc;
//     private TitanQuadEncoder leftEnc;
//     private TitanQuadEncoder backEnc;
//     private TitanQuadEncoder liftEnc;

//     private Servo servo;

//     public MotorServoTabs() {
   
//     limit = new DigitalInput(0);
//     rightMotor = new TitanQuad(42, 2);
//     leftMotor = new TitanQuad(42, 1);
//     backMotor = new TitanQuad(42, 0);
//     liftMotor = new TitanQuad(42, 3);

//     rightEnc = new TitanQuadEncoder(rightMotor, 2, 1);
//     leftEnc = new TitanQuadEncoder(leftMotor, 1, 1);
//     backEnc = new TitanQuadEncoder(backMotor, 0, 1);
//     liftEnc = new TitanQuadEncoder(liftMotor, 3, 1);

//   }

//   public void setServoAngle(int degrees) {
//     servo.setAngle(degrees);
//   }



//   public double getRightEnc() {
//     return rightEnc.getEncoderDistance();
//   }

//   public double getLeftEnc() {
//     return leftEnc.getEncoderDistance();
//   }

//   public double getBackEnc() {
//     return backEnc.getEncoderDistance();
//   }

//   public double getLiftEnc() {
//     return liftEnc.getEncoderDistance();
//   }


//   public void resetRightEnc()
//   {
//     rightEnc.reset();
//   }

//   public void resetLeftEnc()
//   {
//     leftEnc.reset();
//   }

//   public void resetBackEnc()
//   {
//     backEnc.reset();
//   }

//   public void resetLiftEnc()
//   {
//     liftEnc.reset();
//   }

//   public void setRightMotor(double speed) {
//     rightMotor.set(speed);
//   }

//   public void setLeftMotor(double speed) {
//     leftMotor.set(speed);
//   }

//   public void setBackMotor(double speed) {
//     backMotor.set(speed);
//   }

//   public void setLiftMotor(double speed) {
//     liftMotor.set(speed);
//   }




//   public boolean getLimit()
//   {
//     return !limit.get();
//   }



//   @Override
//   public void periodic() {

//     limitSB.setBoolean(getLimit());

//     leftMotorEncSB.setDouble(getLeftEnc());
//     rightMotorEncSB.setDouble(getRightEnc());
//     backMotorEncSB.setDouble(getBackEnc());
//     liftMotorEncSB.setDouble(getLiftEnc());
    

//     setServoAngle((int)servoMotorCapSB.getDouble(0));


//   }

// public void lowerClaw() {
// }

// public void raiseClaw() {
// }

// public void setServoAngleUgol(int i) {
// }


// }


package frc.robot.subsystems;

import com.studica.frc.TitanQuad;
import com.studica.frc.TitanQuadEncoder;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MotorServoTabs extends SubsystemBase {

    private static ShuffleboardTab SensorsTab = Shuffleboard.getTab("Motors and Servo");

    private NetworkTableEntry limitSB = SensorsTab.add("Limit", false).getEntry();
    private NetworkTableEntry leftMotorEncSB = SensorsTab.add("Left Motor Enc", 0).getEntry();
    private NetworkTableEntry rightMotorEncSB = SensorsTab.add("Right Motor Enc", 0).getEntry();
    private NetworkTableEntry backMotorEncSB = SensorsTab.add("Back Motor Enc", 0).getEntry();
    private NetworkTableEntry liftMotorEncSB = SensorsTab.add("Lift Motor Enc", 0).getEntry();
    private NetworkTableEntry servoMotorCapSB = SensorsTab.add("Servo One", 0).getEntry();
    private NetworkTableEntry rightMotorSB = SensorsTab.add("Right Motor Speed", 0).getEntry();
    private NetworkTableEntry leftMotorSB = SensorsTab.add("Left Motor Speed", 0).getEntry();
    private NetworkTableEntry backMotorSB = SensorsTab.add("Back Motor Speed", 0).getEntry();
    private NetworkTableEntry liftMotorSB = SensorsTab.add("Lift Motor Speed", 0).getEntry();

    private DigitalInput limit;

    private TitanQuad rightMotor;
    private TitanQuad leftMotor;
    private TitanQuad backMotor;
    private TitanQuad liftMotor;

    private TitanQuadEncoder rightEnc;
    private TitanQuadEncoder leftEnc;
    private TitanQuadEncoder backEnc;
    private TitanQuadEncoder liftEnc;

    private Servo servo;
    private Servo liftServo;  

    private final int LIFT_UP_ANGLE = 90;
    private final int LIFT_DOWN_ANGLE = 20;

    public MotorServoTabs() {
        limit = new DigitalInput(0);
        rightMotor = new TitanQuad(42, 2);
        leftMotor = new TitanQuad(42, 1);
        backMotor = new TitanQuad(42, 0);
        liftMotor = new TitanQuad(42, 3);

        rightEnc = new TitanQuadEncoder(rightMotor, 2, 1);
        leftEnc = new TitanQuadEncoder(leftMotor, 1, 1);
        backEnc = new TitanQuadEncoder(backMotor, 0, 1);
        liftEnc = new TitanQuadEncoder(liftMotor, 3, 1);

        servo = new Servo(13); // Подключение клешни к PWM 13
        liftServo = new Servo(12); // Подключение механизма подъёма к PWM 12

        liftServo.setAngle(LIFT_DOWN_ANGLE); 
    }

    public void setServoAngle(int degrees) {
        servo.setAngle(degrees);
    }


    public void raiseClaw() {
        liftServo.setAngle(LIFT_UP_ANGLE);
    }

    public void lowerClaw() {
        liftServo.setAngle(LIFT_DOWN_ANGLE);
    }

    public double getRightEnc() {
        return rightEnc.getEncoderDistance();
    }

    public double getLeftEnc() {
        return leftEnc.getEncoderDistance();
    }

    public double getBackEnc() {
        return backEnc.getEncoderDistance();
    }

    public double getLiftEnc() {
        return liftEnc.getEncoderDistance();
    }

    public void resetRightEnc() {
        rightEnc.reset();
    }

    public void resetLeftEnc() {
        leftEnc.reset();
    }

    public void resetBackEnc() {
        backEnc.reset();
    }

    public void resetLiftEnc() {
        liftEnc.reset();
    }

    public void setRightMotor(double speed) {
        rightMotor.set(speed);
    }

    public void setLeftMotor(double speed) {
        leftMotor.set(speed);
    }

    public void setBackMotor(double speed) {
        backMotor.set(speed);
    }

    public void setLiftMotor(double speed) {
        liftMotor.set(speed);
    }

    public boolean getLimit() {
        return !limit.get();
    }

    @Override
    public void periodic() {
        limitSB.setBoolean(getLimit());

        leftMotorEncSB.setDouble(getLeftEnc());
        rightMotorEncSB.setDouble(getRightEnc());
        backMotorEncSB.setDouble(getBackEnc());
        liftMotorEncSB.setDouble(getLiftEnc());

        servoMotorCapSB.setDouble(servo.getAngle());
    }

	public void setServoAngleUgol(int i) {
	}
}




