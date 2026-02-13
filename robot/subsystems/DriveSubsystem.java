// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.RelativeEncoder;

import edu.wpi.first.wpilibj.ADIS16470_IMU;

import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.DifferentialDriveWheelPositions;
import edu.wpi.first.math.kinematics.DifferentialDriveOdometry;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveSubsystem extends SubsystemBase {

    // =======================
    // Motors
    // =======================

    private final SparkMax leftFront =
            new SparkMax(Constants.DriveConstants.LEFT_FRONT_ID, MotorType.kBrushed);

    private final SparkMax leftRear =
            new SparkMax(Constants.DriveConstants.LEFT_REAR_ID, MotorType.kBrushed);

    private final SparkMax rightFront = 
            new SparkMax(Constants.DriveConstants.RIGHT_FRONT_ID, MotorType.kBrushed);

    private final SparkMax rightRear =
            new SparkMax(Constants.DriveConstants.RIGHT_REAR_ID, MotorType.kBrushed);

    // =======================
    // Motor Groups
    // =======================

    @SuppressWarnings("removal")
    private final MotorControllerGroup leftGroup =
            new MotorControllerGroup(leftFront, leftRear);

    @SuppressWarnings("removal")
    private final MotorControllerGroup rightGroup =
            new MotorControllerGroup(rightFront, rightRear);

    private final DifferentialDrive drive =
            new DifferentialDrive(leftGroup, rightGroup);

    // =======================
    // Encoders (External Quadrature)
    // =======================

    private final RelativeEncoder leftEncoder =
            leftFront.getAlternateEncoder();

    private final RelativeEncoder rightEncoder =
            rightFront.getAlternateEncoder();

    // =======================
    // Gyro
    // =======================

    private final ADIS16470_IMU gyro2 = new ADIS16470_IMU();

    // =======================
    // Odometry
    // =======================

    private final DifferentialDriveOdometry odometry =
            new DifferentialDriveOdometry(
                    getHeading(),
                    0.0,
                    0.0
            );

    // =======================
    // Constructor
    // =======================

    @SuppressWarnings("removal")
    public DriveSubsystem() {

        rightGroup.setInverted(true);

        resetEncoders();
        zeroHeading();
    }

    // =======================
    // Drive Methods
    // =======================

    public void arcadeDrive(double forward, double rotation) {
        drive.arcadeDrive(forward, rotation);
    }

    public void tankDrive(double leftSpeed, double rightSpeed) {
        drive.tankDrive(leftSpeed, rightSpeed);
    }

    public void stop() {
        drive.stopMotor();
    }

    // =======================
    // Encoder Methods
    // =======================

    public void resetEncoders() {
        leftEncoder.setPosition(0.0);
        rightEncoder.setPosition(0.0);
    }

    public double getLeftDistanceMeters() {
        return leftEncoder.getPosition()
                * Constants.DriveConstants.METERS_PER_PULSE;
    }

    public double getRightDistanceMeters() {
        return rightEncoder.getPosition()
                * Constants.DriveConstants.METERS_PER_PULSE;
    }

    public DifferentialDriveWheelPositions getWheelPositions() {
        return new DifferentialDriveWheelPositions(
                getLeftDistanceMeters(),
                getRightDistanceMeters()
        );
    }

    // =======================
    // Gyro Methods
    // =======================

    public void zeroHeading() {
        gyro2.reset();
    }

    public Rotation2d getHeading() {
        return Rotation2d.fromDegrees(
                Constants.PoseConstants.GYRO_REVERSED
                        ? -gyro2.getAngle()
                        : gyro2.getAngle()
        );
    }

    // =======================
    // Odometry
    // =======================

    public void resetOdometry() {
        resetEncoders();
        odometry.resetPosition(
                getHeading(),
                0.0,
                0.0,
                odometry.getPoseMeters()
        );
    }

    public edu.wpi.first.math.geometry.Pose2d getPose() {
        return odometry.getPoseMeters();
    }

    public void updateDrivePID(double kP) {

}

public double getTurnRate() {
    return gyro2.getRate();
}

    @Override
    public void periodic() {
        odometry.update(
                getHeading(),
                getLeftDistanceMeters(),
                getRightDistanceMeters()
        );
    }
        public double getLeftVelocity() {
                return leftEncoder.getVelocity();
    }

        public double getRightVelocity() {
                return rightEncoder.getVelocity();
    }
}
