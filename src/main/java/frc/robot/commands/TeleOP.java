/*----------------------------------------------------------------------------*/
/* Copyright (c) 2018-2019 FIRST. All Rights Reserved.                        */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot.commands;

import frc.robot.gamepad.IO;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.MotorServoTabs;
import com.studica.frc.Lidar;
import edu.wpi.first.wpilibj2.command.CommandBase;

/**
 * Команда для управления роботом в режиме TeleOP.
 */
public class TeleOP extends CommandBase {
  private final ExampleSubsystem m_subsystem;
  private final IO m_IO;
  private double leftYAxis;
  private double leftXAxis;
  private boolean liftUp;
  private boolean liftDown;
  private double rightYAxis;
  private boolean captureClose;
  private boolean captureOpen;
  private boolean angleUp;
  private boolean angleDown;
  private boolean RectForward;
  private boolean RectBackward;
  private int state;
  private int ugolBagazha;
  private int speedMode;
  private int ugol;
  private boolean leftStickButton;
  private boolean rightStickButton;
  private double speedIncreaser;
  private Lidar lidar;

  /**
   * Создаёт экземпляр команды TeleOP.
   */
  public TeleOP(ExampleSubsystem m_exampleSubsystem, IO io) {
    m_subsystem = m_exampleSubsystem;
    m_IO = io;
    
    // Определение зависимостей
    addRequirements(m_exampleSubsystem);
  }

  public void driveAxis(double x, double y, double z) {
    m_subsystem.setRightMotor((x) - (y * 0.5) - (z / -1.5f));
    m_subsystem.setLeftMotor((-x) - (y * 0.5) - (z / -1.5f));
    m_subsystem.setBackMotor((0) + (y) - (z / -1.5f));
  }

  @Override
  public void initialize() {
    leftYAxis = 0;
    state = 1;
    ugolBagazha = 1;
    speedMode = 1;
    m_subsystem.resetLiftEnc();
  }

  @Override
  public void execute() {
    RectForward = m_IO.getStartButton();
    RectBackward = m_IO.getBackButton();
    leftXAxis = m_IO.getLeftXAxis();
    leftYAxis = m_IO.getLeftYAxis();
    rightYAxis = m_IO.getRightYAxis();
    captureClose = m_IO.getXButton();
    captureOpen = m_IO.getBButton();
    angleDown = m_IO.getAButton();
    angleUp = m_IO.getYButton();
    leftStickButton = m_IO.getLeftStickButton();
    rightStickButton = m_IO.getRightStickbutton();

    liftUp = m_IO.getRightBumberButton(); // Кнопка для поднятия клешни
    liftDown = m_IO.getLeftBumberButton(); // Кнопка для опускания клешни

    if (liftUp) {     
      m_subsystem.setLiftMotor(0.6);  //0.5
  }
      
  else if (liftDown) {
      m_subsystem.setLiftMotor(-0.6); //-0.5
  }

  else
  {
      m_subsystem.setLiftMotor(0);
  }
  
  switch (speedMode) {
    case 1:
    speedIncreaser = 0.4; //0.3
    driveAxis(leftYAxis*speedIncreaser, -leftXAxis*speedIncreaser, rightYAxis*speedIncreaser);
    if(rightStickButton) {
      speedMode++;
    };
    break;
    case 2:
    speedIncreaser=0.7; //0.6
    driveAxis(leftYAxis*speedIncreaser, -leftXAxis*speedIncreaser, rightYAxis*speedIncreaser);
    if(leftStickButton) {
      speedMode--;
    };
    break;
    case 3:
    end(false);
  }

  

    if (angleUp) {
      m_subsystem.setServoAngleUgol(0);
    } else if (angleDown) {   
      m_subsystem.setServoAngleUgol(50);
    }

    switch (state) {
      case 1:
        if (captureOpen) {
          state++;
        };
        break;
      case 2:
        m_subsystem.setServoAngle(35);
        if (captureClose) {
          state++;
        };
        break;
      case 3:
        m_subsystem.setServoAngle(0);
        if (captureOpen) {
          state--;
        };
        break;
      case 4:
        end(false);
    }
  }

  @Override
  public void end(boolean interrupted) {}

  @Override
  public boolean isFinished() {
    return false;
  }
}
