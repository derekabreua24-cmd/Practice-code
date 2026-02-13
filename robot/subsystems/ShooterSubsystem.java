// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.ClosedLoopSlot;

import com.revrobotics.RelativeEncoder;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {

    private final SparkMax shooterMotor =
            new SparkMax(
                    Constants.ShooterConstants.SHOOTER_MOTOR_ID,
                    MotorType.kBrushless
            );

    private final RelativeEncoder encoder =
            shooterMotor.getEncoder();

    private final SparkClosedLoopController controller =
            shooterMotor.getClosedLoopController();

    private double targetRPM = 0;

    @SuppressWarnings("removal")
    public ShooterSubsystem() {

        SparkMaxConfig config = new SparkMaxConfig();

        config.closedLoop
                .p(Constants.ShooterConstants.SHOOTER_kP)
                .i(Constants.ShooterConstants.SHOOTER_kI)
                .d(Constants.ShooterConstants.SHOOTER_kD)
                .velocityFF(Constants.ShooterConstants.SHOOTER_kFF);

        shooterMotor.configure(
                config,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters
        );
    }

    // ===============================
    // Percent Control
    // ===============================

    public void runPercent(double percent) {
        shooterMotor.set(percent);
    }

    public void runShooterPercent(double percent) {
        shooterMotor.set(percent);
    }

    public void stop() {
        shooterMotor.stopMotor();
    }

    public void stopShooter() {
        shooterMotor.stopMotor();
    }

    // ===============================
    // Velocity Control
    // ===============================

    @SuppressWarnings("removal")
    public void setRPM(double rpm) {
        targetRPM = rpm;

        controller.setReference(
                rpm,
                ControlType.kVelocity,
                ClosedLoopSlot.kSlot0
        );
    }

    public void setTargetRPM(double rpm) {
        setRPM(rpm);
    }

    public double getRPM() {
        return encoder.getVelocity();
    }

    public boolean atShooterSpeed() {
        return Math.abs(targetRPM - getRPM())
                <= Constants.ShooterConstants.TOLERANCE_RPM;
    }

    public boolean atTargetRPM() {
        return atShooterSpeed();
    }

    // ===============================
    // Telemetry Support
    // ===============================

    public double getMotorOutput() {
        return shooterMotor.getAppliedOutput();
    }

    public double getMotorCurrent() {
        return shooterMotor.getOutputCurrent();
    }

    // 2026 PID updates must reconfigure
    @SuppressWarnings("removal")
    public void updatePID(double kP, double kI, double kD) {

        SparkMaxConfig config = new SparkMaxConfig();

        config.closedLoop
                .p(kP)
                .i(kI)
                .d(kD)
                .velocityFF(Constants.ShooterConstants.SHOOTER_kFF);

        shooterMotor.configure(
                config,
                ResetMode.kNoResetSafeParameters,
                PersistMode.kPersistParameters
        );
    }
}
