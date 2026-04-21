package frc.robot.commands;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Limelight;
import frc.robot.subsystems.Shooter;

public class ShootCmd extends Command {

  Shooter shooter;

  Limelight lime;

  Supplier<Double> angle;
  
  boolean shootButton;

  boolean resetBlock = false;

  XboxController pilot;

  public ShootCmd(Shooter shooter, Limelight lime , boolean shootButton, XboxController pilot) {

    this.shooter      = shooter;
    this.shootButton  = shootButton;
    //this.angle        = angle;
    this.lime         = lime;
    this.pilot        = pilot;

    addRequirements(shooter);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    if (shootButton){
      shooter.shoot();
      shooter.autoAim();
    }

    //shooter.angle(angle.get());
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
