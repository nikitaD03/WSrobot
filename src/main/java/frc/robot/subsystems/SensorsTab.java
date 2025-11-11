package frc.robot.subsystems;

import com.kauailabs.navx.frc.AHRS;
import com.studica.frc.Cobra;

import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.wpilibj.AnalogInput;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.Ultrasonic;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj2.command.SubsystemBase;



public class SensorsTab extends SubsystemBase {

    private static ShuffleboardTab SensorsTab = Shuffleboard.getTab("All Sensors");
    private NetworkTableEntry rightSharpSB = SensorsTab.add("Right Sharp", 0).getEntry();
    private NetworkTableEntry leftSharpSB = SensorsTab.add("Left Sharp", 0).getEntry();
    private NetworkTableEntry rightSonicSB = SensorsTab.add("Right Sonic", 0).getEntry();
    private NetworkTableEntry leftSonicSB = SensorsTab.add("Left Sonic", 0).getEntry();
    private NetworkTableEntry cobraOne = SensorsTab.add("Cobra 1", 0).getEntry();
    private NetworkTableEntry cobraTwo = SensorsTab.add("Cobra 2", 0).getEntry();
    private NetworkTableEntry cobraThree = SensorsTab.add("Cobra 3", 0).getEntry();
    private NetworkTableEntry cobraFour = SensorsTab.add("Cobra 4", 0).getEntry();
    private NetworkTableEntry navxSB = SensorsTab.add("NavX", 0).getEntry();
    public ShuffleboardTab RGB = Shuffleboard.getTab("Sensors");
    public NetworkTableEntry R = RGB.add("Red", 0).getEntry();
    public NetworkTableEntry G = RGB.add("Green", 0).getEntry();
    public NetworkTableEntry B = RGB.add("Blue", 0).getEntry();
    public static NetworkTableEntry stateSB = SensorsTab.add("States", 0).getEntry();

    private AnalogInput rightSharp;
    private AnalogInput leftSharp;
    private DigitalInput limit;
    private Ultrasonic rightSonic;
    private Ultrasonic leftSonic;
    private Cobra cobra;
    private AHRS navX;

    public SensorsTab() {
    rightSharp = new AnalogInput(1); //2
    leftSharp = new AnalogInput(3);  //0
    rightSonic = new Ultrasonic(8, 9); //10,11
    leftSonic = new Ultrasonic(10, 11);//8, 9
    navX = new AHRS();
    cobra = new Cobra();
  }

//sonic - красный,желтый,зеленый,черный


//  черный,красный,желтый--> зеленый

  public double getYaw() {
    return navX.getYaw();
  }

  public void resetYaw() {
    navX.reset();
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





  @Override
  public void periodic() {

    rightSharpSB.setDouble(getRightSharpDistance());
    leftSharpSB.setDouble(getLeftSharpDistance());
    rightSonicSB.setDouble(getRightSonicDistance());
    leftSonicSB.setDouble(getLeftSonicDistance());

    cobraOne.setDouble(getCobra(0));
    cobraTwo.setDouble(getCobra(1));
    cobraThree.setDouble(getCobra(2));
    cobraFour.setDouble(getCobra(3));

    navxSB.setDouble(getYaw());

    }
}
