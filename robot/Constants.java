// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.util.Units;
import edu.wpi.first.math.kinematics.DifferentialDriveKinematics;

public final class Constants {

    /* ============================================================
     * DRIVE CONSTANTS
     * ============================================================ */
    public static final class DriveConstants {

        // CAN IDs
        public static final int LEFT_FRONT_ID  = 1;
        public static final int LEFT_REAR_ID   = 2;
        public static final int RIGHT_FRONT_ID = 3;
        public static final int RIGHT_REAR_ID  = 4;

        // External Quadrature Encoder DIO Ports
        public static final int LEFT_ENCODER_A  = 0;
        public static final int LEFT_ENCODER_B  = 1;
        public static final int RIGHT_ENCODER_A = 2;
        public static final int RIGHT_ENCODER_B = 3;

        public static final int ENCODER_CPR = 1024;

        public static final double WHEEL_DIAMETER_METERS =
                Units.inchesToMeters(6);

        public static final double GEAR_RATIO = 8.46;

        public static final double WHEEL_CIRCUMFERENCE_METERS =
                WHEEL_DIAMETER_METERS * Math.PI;

        public static final double METERS_PER_PULSE =
                (WHEEL_CIRCUMFERENCE_METERS / GEAR_RATIO) / ENCODER_CPR;

        public static final double TRACK_WIDTH_METERS =
                Units.inchesToMeters(24);

        // Required by PoseEstimatorSubsystem
        public static final DifferentialDriveKinematics KINEMATICS =
                new DifferentialDriveKinematics(TRACK_WIDTH_METERS);

        // Drive PID
        public static final double DRIVE_kP = 0.1;
        public static final double DRIVE_kI = 0.0;
        public static final double DRIVE_kD = 0.0;

        // Feedforward
        public static final double DRIVE_kS = 0.2;
        public static final double DRIVE_kV = 2.0;
        public static final double DRIVE_kA = 0.3;

        public static final int DRIVE_CURRENT_LIMIT = 40;

        public static final double MAX_SPEED_METERS_PER_SECOND = 3.0;
    }

    /* ============================================================
     * SHOOTER CONSTANTS
     * ============================================================ */
    public static final class ShooterConstants {

        public static final int SHOOTER_MOTOR_ID = 5;
        public static final int SHOOTER_CURRENT_LIMIT = 40;

        public static final double TARGET_RPM = 4500.0;
        public static final double TOLERANCE_RPM = 100.0;

        public static final double SHOOTER_kP = 0.0005;
        public static final double SHOOTER_kI = 0.0;
        public static final double SHOOTER_kD = 0.0;
        public static final double SHOOTER_kFF = 0.0002;
    }

    /* ============================================================
     * INDEXER CONSTANTS
     * ============================================================ */
    public static final class IndexerConstants {

        public static final int INDEXER_MOTOR_ID = 6;
        public static final int INDEXER_CURRENT_LIMIT = 30;

        public static final double INDEXER_RUN_PERCENT = 0.5;

        // Restored because your subsystem references them
        public static final double INDEXER_kP = 0.0;
        public static final double INDEXER_kI = 0.0;
        public static final double INDEXER_kD = 0.0;
    }

    /* ============================================================
     * INTAKE CONSTANTS
     * ============================================================ */
    public static final class IntakeConstants {

        public static final int INTAKE_MOTOR_ID = 7;
        public static final int INTAKE_CURRENT_LIMIT = 30;

        public static final double INTAKE_RUN_PERCENT = 0.7;

        public static final int BEAM_BREAK_PORT = 4;

        public static final double GAME_PIECE_CURRENT_THRESHOLD = 25.0;
    }

    /* ============================================================
     * LED CONSTANTS
     * ============================================================ */
    public static final class LEDConstants {

        public static final int LED_PWM_PORT = 0;

        public static final double COLOR_RED = 0.61;
        public static final double COLOR_GREEN = 0.77;
    }

    /* ============================================================
     * POSE / ODOMETRY CONSTANTS
     * ============================================================ */
    public static final class PoseConstants {

        public static final boolean GYRO_REVERSED = false;

        public static final double ODOMETRY_STD_DEV_X = 0.02;
        public static final double ODOMETRY_STD_DEV_Y = 0.02;
        public static final double ODOMETRY_STD_DEV_THETA =
                Units.degreesToRadians(1);
        
        public static final DifferentialDriveKinematics KINEMATICS =
                DriveConstants.KINEMATICS;
    }

    /* ============================================================
     * AUTO CONSTANTS
     * ============================================================ */
    public static final class AutoConstants {

        public static final double MAX_SPEED_METERS_PER_SECOND = 3.0;
        public static final double MAX_ACCEL_METERS_PER_SECOND_SQUARED = 3.0;

        public static final double AUTO_DRIVE_kP = 1.5;
        public static final double AUTO_DRIVE_kI = 0.0;
        public static final double AUTO_DRIVE_kD = 0.0;

        public static final double AUTO_TURN_kP = 2.0;
        public static final double AUTO_TURN_kI = 0.0;
        public static final double AUTO_TURN_kD = 0.0;
    }

    /* ============================================================
     * TELEMETRY CONSTANTS
     * ============================================================ */
    public static final class TelemetryConstants {

        public static final boolean ENABLE_SMARTDASHBOARD = true;
        public static final boolean ENABLE_FIELD2D = true;
    }

    /* ============================================================
     * OPERATOR CONSTANTS
     * ============================================================ */
    public static final class OperatorConstants {

        public static final int DRIVER_CONTROLLER_PORT = 0;
        public static final int OPERATOR_CONTROLLER_PORT = 1;

        public static final double JOYSTICK_DEADBAND = 0.05;

        public static final double RUMBLE_INTENSITY = 1.0;
        public static final double RUMBLE_DURATION_SECONDS = 0.5;
    }
}
