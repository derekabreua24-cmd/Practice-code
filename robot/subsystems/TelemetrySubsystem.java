package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.shuffleboard.*;
import edu.wpi.first.networktables.GenericEntry;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotController;

public class TelemetrySubsystem extends SubsystemBase {

    private final DriveSubsystem drive;
    private final ShooterSubsystem shooter;
    private final IntakeSubsystem intake;
    private final IndexerSubsystem indexer;
    private final LEDSubsystem leds;
    private final LimelightSubsystem limelight;

    private final ShuffleboardTab driveTab = Shuffleboard.getTab("Drive");
    private final ShuffleboardTab shooterTab = Shuffleboard.getTab("Shooter");
    private final ShuffleboardTab intakeTab = Shuffleboard.getTab("Intake");
    private final ShuffleboardTab visionTab = Shuffleboard.getTab("Vision");
    private final ShuffleboardTab systemTab = Shuffleboard.getTab("System");
    private final ShuffleboardTab tuningTab = Shuffleboard.getTab("Tuning");

    // ================= DRIVE =================
    private final GenericEntry leftDistance = driveTab.add("Left Distance (m)", 0).getEntry();
    private final GenericEntry rightDistance = driveTab.add("Right Distance (m)", 0).getEntry();
    private final GenericEntry leftVelocity = driveTab.add("Left Velocity", 0).getEntry();
    private final GenericEntry rightVelocity = driveTab.add("Right Velocity", 0).getEntry();
    private final GenericEntry heading = driveTab.add("Heading (deg)", 0).getEntry();
    private final GenericEntry gyroRate = driveTab.add("Gyro Rate", 0).getEntry();

    // ================= SHOOTER =================
    private final GenericEntry shooterRPM = shooterTab.add("RPM", 0).getEntry();
    private final GenericEntry shooterTarget = shooterTab.add("Target RPM", 4500)
            .withWidget(BuiltInWidgets.kNumberSlider).getEntry();
    private final GenericEntry shooterError = shooterTab.add("Velocity Error", 0).getEntry();
    private final GenericEntry shooterOutput = shooterTab.add("Motor Output", 0).getEntry();
    private final GenericEntry shooterCurrent = shooterTab.add("Current (A)", 0).getEntry();
    private final GenericEntry shooterAtTarget = shooterTab.add("At Target", false).getEntry();

    // ================= INTAKE =================
    private final GenericEntry intakeOutput = intakeTab.add("Motor Output", 0).getEntry();
    private final GenericEntry intakeCurrent = intakeTab.add("Current (A)", 0).getEntry();
    private final GenericEntry beamBreakRaw = intakeTab.add("Beam Break Raw", false).getEntry();
    private final GenericEntry hasGamePiece = intakeTab.add("Has Game Piece", false).getEntry();
    private final GenericEntry justAcquired = intakeTab.add("Just Acquired", false).getEntry();

    // ================= INDEXER =================
    private final GenericEntry indexerOutput = intakeTab.add("Indexer Output", 0).getEntry();
    private final GenericEntry indexerCurrent = intakeTab.add("Indexer Current", 0).getEntry();

    // ================= VISION =================
    private final GenericEntry tx = visionTab.add("TX", 0).getEntry();
    private final GenericEntry ty = visionTab.add("TY", 0).getEntry();
    private final GenericEntry ta = visionTab.add("TA", 0).getEntry();
    private final GenericEntry hasTarget = visionTab.add("Has Target", false).getEntry();

    // ================= SYSTEM =================
    private final GenericEntry batteryVoltage = systemTab.add("Battery Voltage", 0).getEntry();
    private final GenericEntry brownout = systemTab.add("Brownout", false).getEntry();
    private final GenericEntry matchTime = systemTab.add("Match Time", 0).getEntry();
    private final GenericEntry ledState = systemTab.add("LED State", "Unknown").getEntry();

    // ================= TUNING =================
    private final GenericEntry shooter_kP = tuningTab.add("Shooter kP", 0.0005).getEntry();
    private final GenericEntry shooter_kI = tuningTab.add("Shooter kI", 0.0).getEntry();
    private final GenericEntry shooter_kD = tuningTab.add("Shooter kD", 0.0).getEntry();

    public TelemetrySubsystem(
        DriveSubsystem drive,
        ShooterSubsystem shooter,
        IntakeSubsystem intake,
        IndexerSubsystem indexer,
        PoseEstimatorSubsystem poseEstimator,
        LimelightSubsystem limelight,
        LEDSubsystem leds ) {

        this.drive = drive;
        this.shooter = shooter;
        this.intake = intake;
        this.indexer = indexer;
        this.leds = leds;
        this.limelight = limelight;
    }

    @Override
    public void periodic() {

        // ===== DRIVE =====
        leftDistance.setDouble(drive.getLeftDistanceMeters());
        rightDistance.setDouble(drive.getRightDistanceMeters());
        leftVelocity.setDouble(drive.getLeftVelocity());   
        rightVelocity.setDouble(drive.getRightVelocity()); 
        heading.setDouble(drive.getHeading().getDegrees());
        gyroRate.setDouble(drive.getTurnRate());

        // ===== SHOOTER =====
        double currentRPM = shooter.getRPM();
        double targetRPM = shooterTarget.getDouble(4500);

        shooter.setRPM(targetRPM);

        shooterRPM.setDouble(currentRPM);
        shooterError.setDouble(targetRPM - currentRPM);
        shooterOutput.setDouble(shooter.getMotorOutput());
        shooterCurrent.setDouble(shooter.getMotorCurrent());
        shooterAtTarget.setBoolean(shooter.atTargetRPM());

        shooter.updatePID(
                shooter_kP.getDouble(0.0005),
                shooter_kI.getDouble(0.0),
                shooter_kD.getDouble(0.0)
        );

        // ===== INTAKE =====
        intakeOutput.setDouble(intake.getMotorOutput());
        intakeCurrent.setDouble(intake.getMotorCurrent());
        beamBreakRaw.setBoolean(intake.getBeamBreakRaw());
        hasGamePiece.setBoolean(intake.hasGamePiece());
        justAcquired.setBoolean(intake.justAcquiredGamePiece());

        // ===== INDEXER =====
        indexerOutput.setDouble(indexer.getMotorOutput());
        indexerCurrent.setDouble(indexer.getMotorCurrent());

        // ===== VISION =====
        tx.setDouble(limelight.getTX());
        ty.setDouble(limelight.getTY());
        ta.setDouble(limelight.getTA());
        hasTarget.setBoolean(limelight.hasTarget());

        // ===== SYSTEM =====
        batteryVoltage.setDouble(RobotController.getBatteryVoltage());
        brownout.setBoolean(RobotController.isBrownedOut());
        matchTime.setDouble(DriverStation.getMatchTime());
        ledState.setString(leds.getCurrentState());
    }
}
