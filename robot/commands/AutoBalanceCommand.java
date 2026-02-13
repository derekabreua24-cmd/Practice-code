package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveSubsystem;

public class AutoBalanceCommand extends Command {

    private final DriveSubsystem drive;

    public AutoBalanceCommand(DriveSubsystem drive) {
        this.drive = drive;
        addRequirements(drive);
    }

    @Override
    public void execute() {
        // Temporary stub
        drive.arcadeDrive(0, 0);
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}