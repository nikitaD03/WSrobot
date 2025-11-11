// /*----------------------------------------------------------------------------*/
// /* Copyright (c) 2018-2019 FIRST. All Rights Reserved.                        */
// /* Open Source Software - may be modified and shared by FRC teams. The code   */
// /* must be accompanied by the FIRST BSD license file in the root directory of */
// /* the project.                                                               */
// /*----------------------------------------------------------------------------*/

// package frc.robot.subsystems;

// import com.kauailabs.navx.frc.AHRS;
// import com.studica.frc.Cobra;
// import com.studica.frc.TitanQuad;
// import com.studica.frc.TitanQuadEncoder;

// import edu.wpi.first.networktables.NetworkTable;
// import edu.wpi.first.networktables.NetworkTableEntry;
// import edu.wpi.first.networktables.NetworkTableInstance;


// import edu.wpi.first.wpilibj.AnalogInput;
// import edu.wpi.first.wpilibj.DigitalInput;
// import edu.wpi.first.wpilibj.Servo;
// import edu.wpi.first.wpilibj.Timer;
// import edu.wpi.first.wpilibj.Ultrasonic;
// import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
// import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import com.studica.frc.Lidar;


// import edu.wpi.cscore.CvSink;
// import edu.wpi.cscore.CvSource;
// import edu.wpi.cscore.UsbCamera;
// import edu.wpi.first.cameraserver.CameraServer;

// public class ExampleSubsystem extends SubsystemBase {
//   /**
//    * Creates a new ExampleSubsystem.
//    */

  

//   private static ShuffleboardTab SensorsTab = Shuffleboard.getTab("Everything");
//   private NetworkTableEntry rightSharpSB = SensorsTab.add("Right Sharp",0).getEntry();
//   private NetworkTableEntry leftSharpSB = SensorsTab.add("Left Sharp",0).getEntry();
//   private NetworkTableEntry rightSonicSB = SensorsTab.add("Right Sonic",0).getEntry();
//   private NetworkTableEntry leftSonicSB = SensorsTab.add("Left Sonic",0).getEntry();
//   private NetworkTableEntry cobraOne = SensorsTab.add("Cobra 1", 0).getEntry();
//   private NetworkTableEntry cobraTwo = SensorsTab.add("Cobra 2", 0).getEntry();
//   private NetworkTableEntry cobraThree = SensorsTab.add("Cobra 3", 0).getEntry();
//   private NetworkTableEntry cobraFour = SensorsTab.add("Cobra 4", 0).getEntry();
//   private NetworkTableEntry navxSB = SensorsTab.add("NavX", 0).getEntry();
//   private NetworkTableEntry startSB = SensorsTab.add("Start", false).getEntry();
//   private NetworkTableEntry stopSB = SensorsTab.add("Stop", false).getEntry();
//   private NetworkTableEntry leftMotorEncSB = SensorsTab.add("Left Motor Enc", 0).getEntry();
//   private NetworkTableEntry rightMotorEncSB = SensorsTab.add("Right Motor Enc", 0).getEntry();
//   private NetworkTableEntry backMotorEncSB = SensorsTab.add("Back Motor Enc", 0).getEntry();
//   private NetworkTableEntry liftMotorEncSB = SensorsTab.add("Lift Motor Enc", 0).getEntry();
//   private NetworkTableEntry servoMotorCapSB = SensorsTab.add("Servo One", 0).getEntry();
//   private NetworkTableEntry servoMotorRotateSB = SensorsTab.add("Servo Ugol", 0).getEntry();
//   private NetworkTableEntry rightMotorSB = SensorsTab.add("Right Motor Speed", 0).getEntry();
//   private NetworkTableEntry leftMotorSB = SensorsTab.add("Left Motor Speed", 0).getEntry();
//   private NetworkTableEntry backMotorSB = SensorsTab.add("Back Motor Speed", 0).getEntry();
//   private NetworkTableEntry liftMotorSB = SensorsTab.add("Lift Motor Speed", 0).getEntry();
//   public ShuffleboardTab RGB = Shuffleboard.getTab("Sensors");
//   public NetworkTableEntry R = RGB.add("Red", 0).getEntry();
//   public NetworkTableEntry G = RGB.add("Green", 0).getEntry();
//   public NetworkTableEntry B = RGB.add("Blue", 0).getEntry();
//   public static NetworkTableEntry stateSB = SensorsTab.add("States", 0).getEntry();
//   public NetworkTableEntry rectangle1sb = SensorsTab.add("rectangle1", 0).getEntry();
//   public NetworkTableEntry rectangle2sb = SensorsTab.add("rectangle2", 0).getEntry();
//   public NetworkTableEntry rectangle3sb = SensorsTab.add("rectangle3", 0).getEntry();
//   public NetworkTableEntry rectangle4sb = SensorsTab.add("rectangle4", 0).getEntry();
//   public NetworkTableEntry lidarDistanceSB = SensorsTab.add("Lidar Distance", 0).getEntry();
//   public NetworkTableEntry lidarAngleSB = SensorsTab.add("Lidar Angle", 0).getEntry();
 
//   private AnalogInput rightSharp;
//   private AnalogInput leftSharp;
//   private DigitalInput start;
//   private DigitalInput stop;
//   private Ultrasonic rightSonic;
//   private Ultrasonic leftSonic;
//   private Cobra cobra;
//   private AHRS navX;

//   private TitanQuad rightMotor;
//   private TitanQuad leftMotor;
//   private TitanQuad backMotor;
//   private TitanQuad liftMotor;

//   private TitanQuadEncoder rightEnc;
//   private TitanQuadEncoder leftEnc;
//   private TitanQuadEncoder backEnc;
//   private TitanQuadEncoder liftEnc;

//   private Servo servoRetractable;
//   private Servo servo;
//   private Servo servoUgol;
//   public Object rectangle1;
//   public Object rectangle2;
//   public Object rectangle3;
//   public Object rectangle4;

//   public ExampleSubsystem() {
    
//     rightSharp = new AnalogInput(1);
//     leftSharp = new AnalogInput(3);
//     rightSonic = new Ultrasonic(8, 9);
//     leftSonic = new Ultrasonic(10, 11 );
//     navX = new AHRS();
//     cobra = new Cobra();
//     start = new DigitalInput(0);
//     stop = new DigitalInput(1);
//     servoRetractable = new Servo(7);
//     servoUgol = new Servo(1);
//     servo = new Servo(0);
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

//   public void setServoAngleUgol(int degrees) {
//     servoUgol.setAngle(degrees);
//   }

//   public void setServoRetrac(int degrees) {
//     servoRetractable.setAngle(degrees);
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

//   public double getYaw() {
//     return navX.getYaw();
//   }

//   public void resetYaw() {
//     navX.reset();
//   }

//   public void driveAxis(double x, double y, double z) {
//     setRightMotor((x) - (y * 0.5) - (z / -1.5f));
//     setLeftMotor((-x) - (y * 0.5) - (z / -1.5f));
//     setBackMotor((0) + (y) - (z / -1.5f));
//   }

//   public void stopMotors() {
//     setLeftMotor(0);
//     setRightMotor(0);
//     setBackMotor(0);
//   }

//   public double getCobra(int chn) {
//     return cobra.getRawValue(chn);
//   }

//   public double getLeftSharpDistance() {
//     return (Math.pow(leftSharp.getAverageVoltage(),-1.2045)*27.726);
//   }

//   public double getRightSharpDistance() {
//     return (Math.pow(rightSharp.getAverageVoltage(),-1.2045)*27.726);
//   }

//   public double getLeftSonicDistance() {
//     leftSonic.ping();
//     Timer.delay(0.05);
//     return leftSonic.getRangeMM();
//   }

//   public double getRightSonicDistance() {
//     rightSonic.ping();
//     Timer.delay(0.05);
//     return rightSonic.getRangeMM();
//   }

//   public boolean getStart()
//   {
//     return !start.get();
//   }

//   public boolean getStop(){
//     return !stop.get();
//   }


// //Lidar Library
// //public Lidar lidar;
// ////
// //////Lidar Scan Data Storage class
// //public Lidar.ScanData scanData;
// //{
// //// /**
// //// * Top USB 2.0 port of VMX = kUSB1
// //// * Bottom USB 2.0 port of VMX = kUSB2
// //// */
// //lidar = new Lidar(Lidar.Port.kUSB1);
// ////} //Lidar will start spinning the moment this is called
// //
// // //Call that will start the lidar if stopped
// ////lidar.start()
// // //Call that will stop the lidar if needed.
// ////lidar.stop();
// //
// // //Call to get data from lidar.
// //
// //
// // //Output Lidar data at 60 degrees

// //
// //
// //
// //}
// //public void startScan() {
// //    lidar.start();
// //}
// //public void stopScan() {
// //    lidar.stop();
// //}


//   @Override
//   public void periodic() {
    
//     // This method will be called once per scheduler run
//     rightSharpSB.setDouble(getRightSharpDistance());
//     leftSharpSB.setDouble(getLeftSharpDistance());
//     rightSonicSB.setDouble(getRightSonicDistance());
//     leftSonicSB.setDouble(getLeftSonicDistance());

//     cobraOne.setDouble(getCobra(0));
//     cobraTwo.setDouble(getCobra(1));
//     cobraThree.setDouble(getCobra(2));
//     cobraFour.setDouble(getCobra(3));

//     navxSB.setDouble(getYaw());

//     startSB.setBoolean(getStart());
//     stopSB.setBoolean(getStop());

//     leftMotorEncSB.setDouble(getLeftEnc());
//     rightMotorEncSB.setDouble(getRightEnc());
//     backMotorEncSB.setDouble(getBackEnc());
//     liftMotorEncSB.setDouble(getLiftEnc());
    
//     setServoAngle((int)servoMotorCapSB.getDouble(0));
//     setServoAngle((int)servoMotorRotateSB.getDouble(0));
//   }

// public void raiseClaw() {
// }

// public void lowerClaw() {
// }
//  }



/*----------------------------------------------------------------------------*/
/* Copyright (c) 2018-2019 FIRST. All Rights Reserved.                        */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.subsystems;

import com.kauailabs.navx.frc.AHRS;
import com.studica.frc.Cobra;
import com.studica.frc.TitanQuad;
import com.studica.frc.TitanQuadEncoder;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;


import edu.wpi.first.wpilibj.AnalogInput;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.Ultrasonic;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.studica.frc.Lidar;


import edu.wpi.cscore.CvSink;
import edu.wpi.cscore.CvSource;
import edu.wpi.cscore.UsbCamera;
import edu.wpi.first.cameraserver.CameraServer;

public class ExampleSubsystem extends SubsystemBase {
  /**
   * Creates a new ExampleSubsystem.
   */

  

  private static ShuffleboardTab SensorsTab = Shuffleboard.getTab("Everything");
  private NetworkTableEntry rightSharpSB = SensorsTab.add("Right Sharp",0).getEntry();
  private NetworkTableEntry leftSharpSB = SensorsTab.add("Left Sharp",0).getEntry();
  private NetworkTableEntry rightSonicSB = SensorsTab.add("Right Sonic",0).getEntry();
  private NetworkTableEntry leftSonicSB = SensorsTab.add("Left Sonic",0).getEntry();
  private NetworkTableEntry cobraOne = SensorsTab.add("Cobra 1", 0).getEntry();
  private NetworkTableEntry cobraTwo = SensorsTab.add("Cobra 2", 0).getEntry();
  private NetworkTableEntry cobraThree = SensorsTab.add("Cobra 3", 0).getEntry();
  private NetworkTableEntry cobraFour = SensorsTab.add("Cobra 4", 0).getEntry();
  private NetworkTableEntry navxSB = SensorsTab.add("NavX", 0).getEntry();
  private NetworkTableEntry startSB = SensorsTab.add("Start", false).getEntry();
  private NetworkTableEntry stopSB = SensorsTab.add("Stop", false).getEntry();
  private NetworkTableEntry leftMotorEncSB = SensorsTab.add("Left Motor Enc", 0).getEntry();
  private NetworkTableEntry rightMotorEncSB = SensorsTab.add("Right Motor Enc", 0).getEntry();
  private NetworkTableEntry backMotorEncSB = SensorsTab.add("Back Motor Enc", 0).getEntry();
  private NetworkTableEntry liftMotorEncSB = SensorsTab.add("Lift Motor Enc", 0).getEntry();
  private NetworkTableEntry servoMotorCapSB = SensorsTab.add("Servo One", 0).getEntry();
  private NetworkTableEntry servoMotorRotateSB = SensorsTab.add("Servo Ugol", 0).getEntry();
  private NetworkTableEntry rightMotorSB = SensorsTab.add("Right Motor Speed", 0).getEntry();
  private NetworkTableEntry leftMotorSB = SensorsTab.add("Left Motor Speed", 0).getEntry();
  private NetworkTableEntry backMotorSB = SensorsTab.add("Back Motor Speed", 0).getEntry();
  private NetworkTableEntry liftMotorSB = SensorsTab.add("Lift Motor Speed", 0).getEntry();
  public ShuffleboardTab RGB = Shuffleboard.getTab("Sensors");
  public NetworkTableEntry R = RGB.add("Red", 0).getEntry();
  public NetworkTableEntry G = RGB.add("Green", 0).getEntry();
  public NetworkTableEntry B = RGB.add("Blue", 0).getEntry();
  public static NetworkTableEntry stateSB = SensorsTab.add("States", 0).getEntry();
  public NetworkTableEntry rectangle1sb = SensorsTab.add("rectangle1", 0).getEntry();
  public NetworkTableEntry rectangle2sb = SensorsTab.add("rectangle2", 0).getEntry();
  public NetworkTableEntry rectangle3sb = SensorsTab.add("rectangle3", 0).getEntry();
  public NetworkTableEntry rectangle4sb = SensorsTab.add("rectangle4", 0).getEntry();
  public NetworkTableEntry lidarDistanceSB = SensorsTab.add("Lidar Distance", 0).getEntry();
  public NetworkTableEntry lidarAngleSB = SensorsTab.add("Lidar Angle", 0).getEntry();
 
  private AnalogInput rightSharp;
  private AnalogInput leftSharp;
  private DigitalInput start;
  private DigitalInput stop;
  private Ultrasonic rightSonic;
  private Ultrasonic leftSonic;
  private Cobra cobra;
  private AHRS navX;

  private TitanQuad rightMotor;
  private TitanQuad leftMotor;
  private TitanQuad backMotor;
  private TitanQuad liftMotor;

  private TitanQuadEncoder rightEnc;
  private TitanQuadEncoder leftEnc;
  private TitanQuadEncoder backEnc;
  private TitanQuadEncoder liftEnc;

  private Servo servoRetractable;
  private Servo servo;
  private Servo servoUgol;
  public Object rectangle1;
  public Object rectangle2;
  public Object rectangle3;
  public Object rectangle4;

  public ExampleSubsystem() {
    
    rightSharp = new AnalogInput(1);
    leftSharp = new AnalogInput(3);
    rightSonic = new Ultrasonic(8, 9);
    leftSonic = new Ultrasonic(10, 11 );
    navX = new AHRS();
    cobra = new Cobra();
    start = new DigitalInput(0);
    stop = new DigitalInput(1);
    servoRetractable = new Servo(7);
    servoUgol = new Servo(2);
    servo = new Servo(1);
    rightMotor = new TitanQuad(42, 2);
    leftMotor = new TitanQuad(42, 1);
    backMotor = new TitanQuad(42, 0);
    liftMotor = new TitanQuad(42, 3);

    rightEnc = new TitanQuadEncoder(rightMotor, 2, 1);
    leftEnc = new TitanQuadEncoder(leftMotor, 1, 1);
    backEnc = new TitanQuadEncoder(backMotor, 0, 1);
    liftEnc = new TitanQuadEncoder(liftMotor, 3, 1);

  }

  public void setServoAngle(int degrees) {
    servo.setAngle(degrees);
  }

  public void setServoAngleUgol(int degrees) {
    servoUgol.setAngle(degrees);
  }

  public void setServoRetrac(int degrees) {
    servoRetractable.setAngle(degrees);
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



  public void resetRightEnc()
  {
    rightEnc.reset();
  }

  public void resetLeftEnc()
  {
    leftEnc.reset();
  }

  public void resetBackEnc()
  {
    backEnc.reset();
  }

  public void resetLiftEnc()
  {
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

  public double getYaw() {
    return navX.getYaw();
  }

  public void resetYaw() {
    navX.reset();
  }

  public void driveAxis(double x, double y, double z) {
    double forward = y * 1.0;       // Ограничим скорость вперёд/назад
    double rotation = z * 1.0;      // Усилим поворот всегда
    double strafe = 0;              // strafe отключён

    // Deadzone
    if (Math.abs(forward) < 0.05) forward = 0;
    if (Math.abs(rotation) < 0.05) rotation = 0;

    // Ограничим поворот по максимуму (чтобы не вылетал за ±1)
    rotation = Math.max(-1.0, Math.min(1.0, rotation));

    // Итоговая передача
    double leftPower  = -forward + rotation;
    double rightPower = +forward - rotation;
    double backPower  =  -forward + rotation;
    double liftPower  =  forward - rotation;

    setLeftMotor(leftPower);
    setRightMotor(rightPower);
    setBackMotor(backPower);
    setLiftMotor(liftPower);
}




  //stock driveAxis version
  // public void driveAxis(double x, double y, double z) {
  //   setRightMotor((x) - (y * 0.5) - (z / -1.5f));
  //   setLeftMotor((-x) - (y * 0.5) - (z / -1.5f));
  //   setBackMotor((0) + (y) - (z / -1.5f));
  // }

//   public void driveAxisQuad(double x, double y, double z) {
//     double strafe = x;           // x — влево/вправо
//     double forward = y * 0.5;    // y — вперёд/назад
//     double rotation = z / 1.0;   // Увеличили чувствительность поворота (было 1.5)

//     // Ограничим forward
//     forward = Math.max(-0.5, Math.min(0.5, forward));

//     // Deadzone
//     if (Math.abs(forward) < 0.05) forward = 0;
//     if (Math.abs(strafe) < 0.05) strafe = 0;
//     if (Math.abs(rotation) < 0.05) rotation = 0;

//     // Прямая передача
//     double leftPower  = -strafe - forward + rotation;
//     double rightPower =  strafe - forward - rotation;
//     double backPower  = -strafe + forward + rotation;
//     double liftPower  =  strafe + forward - rotation;

//     setLeftMotor(leftPower);
//     setRightMotor(rightPower);
//     setBackMotor(backPower);
//     setLiftMotor(liftPower);
// }


  public void stopMotors() {
    setLeftMotor(0);
    setRightMotor(0);
    setBackMotor(0);
  }

  public double getCobra(int chn) {
    return cobra.getRawValue(chn);
  }

  public double getLeftSharpDistance() {
    return (Math.pow(leftSharp.getAverageVoltage(),-1.2045)*27.726);
  }

  public double getRightSharpDistance() {
    return (Math.pow(rightSharp.getAverageVoltage(),-1.2045)*27.726);
  }

  public double getLeftSonicDistance() {
    leftSonic.ping();
    Timer.delay(0.05);
    return leftSonic.getRangeMM();
  }

  public double getRightSonicDistance() {
    rightSonic.ping();
    Timer.delay(0.05);
    return rightSonic.getRangeMM();
  }

  public boolean getStart()
  {
    return !start.get();
  }

  public boolean getStop(){
    return !stop.get();
  }


//Lidar Library
//public Lidar lidar;
////
//////Lidar Scan Data Storage class
//public Lidar.ScanData scanData;
//{
//// /**
//// * Top USB 2.0 port of VMX = kUSB1
//// * Bottom USB 2.0 port of VMX = kUSB2
//// */
//lidar = new Lidar(Lidar.Port.kUSB1);
////} //Lidar will start spinning the moment this is called
//
// //Call that will start the lidar if stopped
////lidar.start()
// //Call that will stop the lidar if needed.
////lidar.stop();
//
// //Call to get data from lidar.
//
//
// //Output Lidar data at 60 degrees

//
//
//
//}
//public void startScan() {
//    lidar.start();
//}
//public void stopScan() {
//    lidar.stop();
//}


  @Override
  public void periodic() {
    
    // This method will be called once per scheduler run
    rightSharpSB.setDouble(getRightSharpDistance());
    leftSharpSB.setDouble(getLeftSharpDistance());
    rightSonicSB.setDouble(getRightSonicDistance());
    leftSonicSB.setDouble(getLeftSonicDistance());

    cobraOne.setDouble(getCobra(0));
    cobraTwo.setDouble(getCobra(1));
    cobraThree.setDouble(getCobra(2));
    cobraFour.setDouble(getCobra(3));

    navxSB.setDouble(getYaw());

    startSB.setBoolean(getStart());
    stopSB.setBoolean(getStop());

    leftMotorEncSB.setDouble(getLeftEnc());
    rightMotorEncSB.setDouble(getRightEnc());
    backMotorEncSB.setDouble(getBackEnc());
    liftMotorEncSB.setDouble(getLiftEnc());
    
    setServoAngle((int)servoMotorCapSB.getDouble(0));
    setServoAngle((int)servoMotorRotateSB.getDouble(0));
  }
}

