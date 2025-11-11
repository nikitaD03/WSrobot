package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.CommandBase;
import frc.robot.RobotContainer;

import frc.robot.subsystems.LidarTest;
import frc.robot.gamepad.IO;

public class StartStop extends CommandBase
{
    private static final LidarTest lidar = RobotContainer.lidar;

    private final IO m_IO = new IO();

    public StartStop ()
    {
        addRequirements(lidar);
    }


    @Override
    public void initialize()
    {}

    @Override
    public void execute()
    {
        // Simple way to show starting and stopping of lidar
        if (m_IO.getBButton())
        {
            lidar.startScan();
        }
        else if (m_IO.getYButton())
        {
            lidar.stopScan();
        }
    }

    @Override
    public void end (boolean interrupted)
    {
        lidar.stopScan();
    }

    @Override
    public boolean isFinished()
    {
        return false;
    }
}