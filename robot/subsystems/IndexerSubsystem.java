// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.PersistMode;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IndexerSubsystem extends SubsystemBase {

    private final SparkMax indexerMotor;
    private final RelativeEncoder encoder;
    private final SparkClosedLoopController controller;

    public IndexerSubsystem() {

        indexerMotor = new SparkMax(
            Constants.IndexerConstants.INDEXER_MOTOR_ID,
            MotorType.kBrushless
        );

        // ---------------------------
        // Configuration (2026 style)
        // ---------------------------
        SparkMaxConfig config = new SparkMaxConfig();
        config.smartCurrentLimit(30);

        // Closed-loop config (optional but ready)
        ClosedLoopConfig pid = config.closedLoop;
        pid.p(Constants.IndexerConstants.INDEXER_kP);
        pid.i(Constants.IndexerConstants.INDEXER_kI);
        pid.d(Constants.IndexerConstants.INDEXER_kD);

        indexerMotor.configure(
            config,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );

        encoder = indexerMotor.getEncoder();
        controller = indexerMotor.getClosedLoopController();
    }

    // ============================================================
    // OPEN LOOP CONTROL (THIS FIXES YOUR ERROR)
    // ============================================================

    public void runPercent(double percent) {
        indexerMotor.set(percent);
    }

    // ============================================================
    // CLOSED LOOP VELOCITY (Optional for later)
    // ============================================================

    public void setRPM(double rpm) {
        controller.setSetpoint(
            rpm,
            SparkBase.ControlType.kVelocity
        );
    }

    public double getRPM() {
        return encoder.getVelocity();
    }

    public void feed() {
    runPercent(Constants.IndexerConstants.INDEXER_RUN_PERCENT);
    }
    // ============================================================
    // STOP
    // ============================================================

    public void stop() {
        indexerMotor.set(0);
    }

    public double getMotorOutput() {
        return indexerMotor.get();
}

    public double getMotorCurrent() {
        return indexerMotor.getOutputCurrent();
}
}
