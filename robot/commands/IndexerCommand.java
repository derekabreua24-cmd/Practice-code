package frc.robot.commands;

import frc.robot.subsystems.IndexerSubsystem;
import frc.robot.Constants;

import edu.wpi.first.wpilibj2.command.Command;

public class IndexerCommand extends Command {

    private final IndexerSubsystem indexer;

    public IndexerCommand(IndexerSubsystem indexer) {
        this.indexer = indexer;
        addRequirements(indexer);
    }

    @Override
    public void execute() {
        indexer.runPercent(Constants.IndexerConstants.INDEXER_RUN_PERCENT);
    }

    @Override
    public void end(boolean interrupted) {
        indexer.stop();
    }
}
