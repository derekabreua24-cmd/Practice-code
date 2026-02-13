// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.Constants;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.IndexerSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

public class AutoShootCommand extends Command {

    private final ShooterSubsystem shooter;
    private final IndexerSubsystem indexer;

    public AutoShootCommand(ShooterSubsystem shooter,
                            IndexerSubsystem indexer) {

        this.shooter = shooter;
        this.indexer = indexer;

        addRequirements(shooter, indexer);
    }

    @Override
    public void execute() {

        shooter.setTargetRPM(Constants.ShooterConstants.TARGET_RPM);

        if (shooter.atShooterSpeed()) {
            indexer.feed();
        }
    }

    @Override
    public void end(boolean interrupted) {
        shooter.stop();
        indexer.stop();
    }
}