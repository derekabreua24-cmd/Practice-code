// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LEDSubsystem extends SubsystemBase {

    private final Spark ledController =
            new Spark(Constants.LEDConstants.LED_PWM_PORT);

    private String currentState = "Unknown";

    public void setRed() {
        ledController.set(Constants.LEDConstants.COLOR_RED);
        currentState = "Red";
    }

    public void setGreen() {
        ledController.set(Constants.LEDConstants.COLOR_GREEN);
        currentState = "Green";
    }

    // ✅ ADDED for Shuffleboard display
    public String getCurrentState() {
        return currentState;
    }
}
