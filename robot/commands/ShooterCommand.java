package frc.robot.commands;

import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.Constants;

import edu.wpi.first.wpilibj2.command.Command;

public class ShooterCommand extends Command {

    private final ShooterSubsystem shooter;

    public ShooterCommand(ShooterSubsystem shooter) {
        this.shooter = shooter;
        addRequirements(shooter);
    }

    @Override
    public void execute() {
        shooter.setRPM(Constants.ShooterConstants.TARGET_RPM);
    }

    @Override
    public void end(boolean interrupted) {
        shooter.stopShooter();
    }
}
