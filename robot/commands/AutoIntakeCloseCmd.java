package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;

public class AutoIntakeCloseCmd extends Command {

  Intake intake;


  public AutoIntakeCloseCmd(Intake intake) {

    this.intake      = intake;

  }

  @Override
  public void initialize() {
   
  }

  @Override
  public void execute() {
     intake.intake_arm_back();
  }

  @Override
  public void end(boolean interrupted) {
    intake.intake_arm_stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }

}
