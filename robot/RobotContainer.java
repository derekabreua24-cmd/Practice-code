// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.*;
import frc.robot.commands.*;
import frc.robot.commands.Shoot_Commands.*;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;

public class RobotContainer {

    // ===============================
    // CONTROLLERS
    // ===============================

    private final XboxController driver =
            new XboxController(Constants.OperatorConstants.DRIVER_CONTROLLER_PORT);

    private final XboxController operator =
            new XboxController(Constants.OperatorConstants.OPERATOR_CONTROLLER_PORT);

    // ===============================
    // SUBSYSTEMS
    // ===============================

    private final DriveSubsystem driveSubsystem = new DriveSubsystem();
    private final ShooterSubsystem shooterSubsystem = new ShooterSubsystem();
    private final IntakeSubsystem intakeSubsystem = new IntakeSubsystem();
    private final IndexerSubsystem indexerSubsystem = new IndexerSubsystem();
    private final LEDSubsystem ledSubsystem = new LEDSubsystem();
    private final LimelightSubsystem limelightSubsystem = new LimelightSubsystem();
    private final PoseEstimatorSubsystem poseEstimatorSubsystem =
            new PoseEstimatorSubsystem(driveSubsystem, limelightSubsystem);

    private final TelemetrySubsystem telemetrySubsystem =
            new TelemetrySubsystem(
                    driveSubsystem,
                    shooterSubsystem,
                    intakeSubsystem,
                    indexerSubsystem,
                    ledSubsystem,
                    limelightSubsystem,
                    poseEstimatorSubsystem
            );

    // ===============================
    // COMMANDS
    // ===============================

    private final SmartShootCommand smartShootCommand =
            new SmartShootCommand(shooterSubsystem, indexerSubsystem);

    private final AutoShootCommand autoShootCommand =
            new AutoShootCommand(shooterSubsystem, indexerSubsystem);

    // ===============================
    // CONSTRUCTOR
    // ===============================

    public RobotContainer() {

        configureDefaultCommands();
        configureBindings();
    }

    // ===============================
    // DEFAULT COMMANDS
    // ===============================

    private void configureDefaultCommands() {

        driveSubsystem.setDefaultCommand(
                new RunCommand(
                        () -> driveSubsystem.arcadeDrive(
                                -applyDeadband(driver.getLeftY()),
                                applyDeadband(driver.getRightX())
                        ),
                        driveSubsystem
                )
        );
    }

    // ===============================
    // BUTTON BINDINGS
    // ===============================

    private void configureBindings() {

        // ================= DRIVER =================

        new JoystickButton(driver, XboxController.Button.kA.value)
                .whileTrue(new RunCommand(
                        intakeSubsystem::intake,
                        intakeSubsystem))
                .onFalse(new InstantCommand(
                        intakeSubsystem::stop,
                        intakeSubsystem));

        new JoystickButton(driver, XboxController.Button.kB.value)
                .whileTrue(new RunCommand(
                        () -> shooterSubsystem.runPercent(0.8),
                        shooterSubsystem))
                .onFalse(new InstantCommand(
                        shooterSubsystem::stop,
                        shooterSubsystem));

        new JoystickButton(driver, XboxController.Button.kX.value)
                .whileTrue(new RunCommand(
                        () -> indexerSubsystem.runPercent(0.6),
                        indexerSubsystem))
                .onFalse(new InstantCommand(
                        indexerSubsystem::stop,
                        indexerSubsystem));

        // ================= OPERATOR =================

        new JoystickButton(operator, XboxController.Button.kY.value)
                .whileTrue(smartShootCommand);

        new JoystickButton(operator, XboxController.Button.kRightBumper.value)
                .whileTrue(autoShootCommand);
    }

    // ===============================
    // AUTONOMOUS
    // ===============================

    public Command getAutonomousCommand() {
        return autoShootCommand;
    }

    // ===============================
    // UTIL
    // ===============================

    private double applyDeadband(double value) {
        if (Math.abs(value) < Constants.OperatorConstants.JOYSTICK_DEADBAND) {
            return 0.0;
        }
        return value;
    }
}
