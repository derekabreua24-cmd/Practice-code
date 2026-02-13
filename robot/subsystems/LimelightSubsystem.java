package frc.robot.subsystems;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;


import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LimelightSubsystem extends SubsystemBase {

    // =========================
    // NetworkTables
    // =========================

    private final NetworkTable limelightTable =
            NetworkTableInstance.getDefault().getTable("limelight");

    private final NetworkTableEntry tx = limelightTable.getEntry("tx");
    private final NetworkTableEntry ty = limelightTable.getEntry("ty");
    private final NetworkTableEntry ta = limelightTable.getEntry("ta");
    private final NetworkTableEntry tv = limelightTable.getEntry("tv");

    // =========================
    // Existing Core Methods
    // =========================

    public double getTX() {
        return tx.getDouble(0.0);
    }

    public double getTY() {
        return ty.getDouble(0.0);
    }

    public double getTA() {
        return ta.getDouble(0.0);
    }

    public boolean hasTarget() {
        return tv.getDouble(0.0) == 1.0;
    }

    // =========================
    // ✅ ADDED (Safe Extensions)
    // =========================

    /**
     * Returns horizontal offset in degrees.
     */
    public double getHorizontalOffset() {
        return getTX();
    }

    /**
     * Returns vertical offset in degrees.
     */
    public double getVerticalOffset() {
        return getTY();
    }

    /**
     * Returns target area (useful for distance estimation).
     */
    public double getTargetArea() {
        return getTA();
    }

    public Pose2d getEstimatedPose() {
    // Placeholder until you implement full LL pose parsing
        return new Pose2d(0, 0, new Rotation2d());
    }

    public double getTimestamp() {
    // Placeholder timestamp
        return edu.wpi.first.wpilibj.Timer.getFPGATimestamp();
    }   


    /**
     * Returns a simple distance estimate based on vertical angle.
     * (Requires mounting angle + height constants to be tuned later)
     */
    public double getEstimatedDistanceMeters(
            double mountingAngleDegrees,
            double lensHeightMeters,
            double targetHeightMeters) {

        double angleToTargetDegrees =
                mountingAngleDegrees + getTY();

        double angleToTargetRadians =
                Math.toRadians(angleToTargetDegrees);

        return (targetHeightMeters - lensHeightMeters)
                / Math.tan(angleToTargetRadians);
    }

    /**
     * LED Modes
     */
    public void setLEDOn() {
        limelightTable.getEntry("ledMode").setNumber(3);
    }

    public void setLEDOff() {
        limelightTable.getEntry("ledMode").setNumber(1);
    }

    public void setLEDBlink() {
        limelightTable.getEntry("ledMode").setNumber(2);
    }

    /**
     * Camera Modes
     */
    public void setVisionMode() {
        limelightTable.getEntry("camMode").setNumber(0);
    }

    public void setDriverMode() {
        limelightTable.getEntry("camMode").setNumber(1);
    }

    @Override
    public void periodic() {
        // Nothing removed
        // No behavior changed
    }
}
