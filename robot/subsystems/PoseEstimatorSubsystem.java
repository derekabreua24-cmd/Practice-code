// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.math.kinematics.DifferentialDriveKinematics;
import edu.wpi.first.math.estimator.DifferentialDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;


 // Fuses encoder + gyro + vision into a single pose estimate.
 
public class PoseEstimatorSubsystem extends SubsystemBase {

    private final DriveSubsystem drive;
    private final LimelightSubsystem vision;
    
    private final DifferentialDriveKinematics kinematics = Constants.PoseConstants.KINEMATICS;
    private final DifferentialDrivePoseEstimator estimator;

    public PoseEstimatorSubsystem(DriveSubsystem drive) {

        this.drive = drive;
        this.vision = new LimelightSubsystem();

        estimator = new DifferentialDrivePoseEstimator(
        kinematics,
        drive.getHeading(),
        drive.getLeftDistanceMeters(),
        drive.getRightDistanceMeters(),
        new Pose2d());
    }

    @Override
    public void periodic() {

        estimator.update(
                drive.getHeading(),
                drive.getWheelPositions()
        );

        if (vision.hasTarget()) {
            estimator.addVisionMeasurement(
                    vision.getEstimatedPose(),
                    vision.getTimestamp()
            );
        }
    }

    public Pose2d getPose() {
        return estimator.getEstimatedPosition();
    }

    public void resetPose(Pose2d pose) {
        estimator.resetPosition(
                drive.getHeading(),
                drive.getWheelPositions(),
                pose
        );
    }
}
    