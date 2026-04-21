package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;

public class AutoIntakeCmd extends Command {

  Intake intake;


  public AutoIntakeCmd(Intake intake) {

    this.intake      = intake;

  }

  @Override
  public void initialize() {
   
  }

  @Override
  public void execute() {
     intake.intake_arm_front();
     intake.take();
  }

  @Override
  public void end(boolean interrupted) {
    intake.take_stop();
    intake.intake_arm_stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }

}
