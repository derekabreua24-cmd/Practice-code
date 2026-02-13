package frc.robot.commands.Shoot_Commands;

import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.IndexerSubsystem;
import frc.robot.Constants;

import edu.wpi.first.wpilibj2.command.Command;

public class SmartShootCommand extends Command {

    private final ShooterSubsystem shooter;
    private final IndexerSubsystem indexer;

    public SmartShootCommand(
            ShooterSubsystem shooter,
            IndexerSubsystem indexer) {

        this.shooter = shooter;
        this.indexer = indexer;

        addRequirements(shooter, indexer);
    }

    @Override
    public void initialize() {
        shooter.setRPM(Constants.ShooterConstants.TARGET_RPM);
    }

    @Override
    public void execute() {

        // Keep shooter spinning
        shooter.setRPM(Constants.ShooterConstants.TARGET_RPM);

        // Only feed when at speed
        if (shooter.atTargetRPM()) {
            indexer.runPercent(
                    Constants.IndexerConstants.INDEXER_RUN_PERCENT);
        } else {
            indexer.stop();
        }
    }

    @Override
    public void end(boolean interrupted) {
        shooter.stop();
        indexer.stop();
    }

    @Override
    public boolean isFinished() {
        return false; // runs until button released
    }
}
