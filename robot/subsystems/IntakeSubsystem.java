package frc.robot.subsystems;

import frc.robot.Constants;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {

    // ======================
    // Motor
    // ======================

    private final SparkMax intakeMotor =
            new SparkMax(
                    Constants.IntakeConstants.INTAKE_MOTOR_ID,
                    MotorType.kBrushless);

    private final SparkMaxConfig config = new SparkMaxConfig();

    // ======================
    // Beam Break Sensor
    // ======================

    private final DigitalInput beamBreak =
            new DigitalInput(Constants.IntakeConstants.BEAM_BREAK_PORT);

    // ======================
    // Game Piece State
    // ======================

    private boolean hasGamePiece = false;
    private boolean previousHasGamePiece = false;

    // ======================
    // Constructor
    // ======================

    @SuppressWarnings("removal")
    public IntakeSubsystem() {

        config.smartCurrentLimit(
                Constants.IntakeConstants.INTAKE_CURRENT_LIMIT);

        intakeMotor.configure(
                config,
                SparkBase.ResetMode.kResetSafeParameters,
                SparkBase.PersistMode.kPersistParameters);
    }

    /* ============================================================
     * Motor Control
     * ============================================================ */

    public void runPercent(double percent) {
        intakeMotor.set(percent);
    }

    public void intake() {
        intakeMotor.set(Constants.IntakeConstants.INTAKE_RUN_PERCENT);
    }

    public void stop() {
        intakeMotor.set(0.0);
    }

    /* ============================================================
     * Game Piece Detection
     * ============================================================ */

    public boolean hasGamePiece() {
        return hasGamePiece;
    }

    public boolean justAcquiredGamePiece() {
        return hasGamePiece && !previousHasGamePiece;
    }

    public double getMotorOutput() {
        return intakeMotor.get();
}

    public double getMotorCurrent() {
        return intakeMotor.getOutputCurrent();
}

public boolean getBeamBreakRaw() {
    return !beamBreak.get(); // true when beam broken
}

    /* ============================================================
     * Periodic
     * ============================================================ */

    @Override
    public void periodic() {

        // Beam break (true when beam broken)
        boolean beamDetected = !beamBreak.get();

        // Current spike fallback
        double current = intakeMotor.getOutputCurrent();
        boolean currentDetected =
                current > Constants.IntakeConstants.GAME_PIECE_CURRENT_THRESHOLD;

        boolean detected = beamDetected || currentDetected;

        previousHasGamePiece = hasGamePiece;
        hasGamePiece = detected;
    }
}
