// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.DriveSubsystem;
import frc.robot.Constants;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;

public class DriveCommand extends Command {

    private final DriveSubsystem drive;
    private final DoubleSupplier forward;
    private final DoubleSupplier rotation;

    public DriveCommand(
            DriveSubsystem drive,
            DoubleSupplier forward,
            DoubleSupplier rotation) {

        this.drive = drive;
        this.forward = forward;
        this.rotation = rotation;

        addRequirements(drive);
    }

    @Override
    public void execute() {
        drive.arcadeDrive(
                applyDeadband(forward.getAsDouble()),
                applyDeadband(rotation.getAsDouble())
        );
    }

    @Override
    public void end(boolean interrupted) {
        drive.stop();
    }

    private double applyDeadband(double value) {
        if (Math.abs(value) < Constants.OperatorConstants.JOYSTICK_DEADBAND)
            return 0.0;
        return value;
    }
}
