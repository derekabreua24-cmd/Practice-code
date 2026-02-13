package frc.robot.commands;

import frc.robot.subsystems.LEDSubsystem;
import frc.robot.subsystems.IntakeSubsystem;

import edu.wpi.first.wpilibj2.command.Command;

public class LedCommand extends Command {

    private final LEDSubsystem leds;
    private final IntakeSubsystem intake;

    public LedCommand(LEDSubsystem leds, IntakeSubsystem intake) {
        this.leds = leds;
        this.intake = intake;

        addRequirements(leds);
    }

    @Override
    public void execute() {
        if (intake.hasGamePiece()) {
            leds.setGreen();
        } else {
            leds.setRed();
        }
    }
}
