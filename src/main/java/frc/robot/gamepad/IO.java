package frc.robot.gamepad;


import edu.wpi.first.wpilibj.Joystick;

public class IO {
    Joystick gamepad;

    public IO() 
    {
        gamepad = new Joystick(0);
    }

    public boolean getBackButton() 
    {
        return gamepad.getRawButton(gamepadConfig.BACK_BUTTON);
    }

    public boolean getStartButton() 
    {
        return gamepad.getRawButton(gamepadConfig.START_BUTTON);
    }

    public boolean getLeftStickButton()
    {
        return gamepad.getRawButton(gamepadConfig.LEFT_STICK_BUTTON);
    }

    public boolean getRightStickbutton()
    {
        return gamepad.getRawButton(gamepadConfig.RIGHT_STICK_BUTTON);
    }

    

    public boolean getXButton() 
    {
       return gamepad.getRawButton(gamepadConfig.X_button);
    }

    public boolean getBButton() 
    {
       return gamepad.getRawButton(gamepadConfig.B_button);
    }

    public boolean getAButton() 
    {
       return gamepad.getRawButton(gamepadConfig.A_button);
    }

    public boolean getRightBumberButton() 
    {
       return gamepad.getRawButton(gamepadConfig.RIGHT_BUMBER);
    }

    public boolean getLeftBumberButton() 
    {
       return gamepad.getRawButton(gamepadConfig.LEFT_BUMBER);
    }

    public boolean  getYButton() {
        return gamepad.getRawButton(gamepadConfig.Y_button);
    }

    public Double getLeftYAxis() 
    {
        double value = gamepad.getRawAxis(gamepadConfig.LEFT_ANALOG_Y);
        if (Math.abs(value) < 0.05)
        {
            return 0.0;
        }
        else 
        {
            return value;
        }
    }

    public boolean getLeftTrigger() 
    {
        double value = gamepad.getRawAxis(gamepadConfig.LT);
        return value>0.8;
    }

    public boolean getRightTrigger() 
    {
        double value = gamepad.getRawAxis(gamepadConfig.RT);
        return value>0.8;
    }

    public Double getRightXAxis()
    {
        double value = gamepad.getRawAxis(gamepadConfig.RIGHT_ANALOG_X);
        if (Math.abs(value) < 0.05)
        {
            return 0.0;
        }
        else
        {
            return value;
        }
    }

    public Double getRightYAxis()
    {
        double value = gamepad.getRawAxis(gamepadConfig.RIGHT_ANALOG_Y);
        if (Math.abs(value) < 0.05)
        {
            return 0.0;
        }
        else
        {
            return value;
        }
    }

    public Double getLeftXAxis() {
        double value = gamepad.getRawAxis(gamepadConfig.LEFT_ANALOG_X);
        if (Math.abs(value) < 0.05)
        {
            return 0.0;
        }
        else
        {
            return value;
        }

    }

    public Double getleftZAxis() {
        double value = gamepad.getRawAxis(gamepadConfig.LEFT_ANALOG_X);
        double valueZ = gamepad.getRawAxis(gamepadConfig.LEFT_ANALOG_Y);
        if (Math.abs(value) < 0.05 && Math.abs(valueZ) < 0.05) {
            return 0.0;
        }
        else 
        {
            return (Math.sqrt(value*value + valueZ*valueZ));
            
        }
    }
    
    public int getDPAD() 
    {
        return gamepad.getPOV();
    }
}
