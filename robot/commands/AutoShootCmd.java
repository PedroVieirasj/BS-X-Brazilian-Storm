package frc.robot.commands;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Limelight;
import frc.robot.subsystems.Shooter;

public class AutoShootCmd extends Command {

  Shooter shooter;

  Limelight lime;

  Supplier<Double> angle;
  
 
  boolean shootButton;

  XboxController pilot;


  public AutoShootCmd(Shooter shooter, Limelight lime, XboxController pilot) {

    this.shooter      = shooter;
    this.lime         = lime;

  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {

     shooter.autoAim();
      
      if (!lime.noTag()){
        shooter.shoot();
      }
  }

  @Override
  public void end(boolean interrupted) {
    shooter.shoot_stop();
    //shooter.angle(0);
    shooter.autoAimStop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }

}
