package frc.robot.commands;

import java.util.function.Supplier;
import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Drivetrain;

public class SwerveCmd extends Command {

  Drivetrain sb_swerve;

  Supplier<Double> xSpdFunction, ySpdFunction, turningSpdFunction;

  boolean fieldOrientedFunction;

  boolean resetG;

  String abubu;

  Supplier<Boolean> resetGyro;

  SlewRateLimiter m_xspeedLimiter, m_yspeedLimiter, m_rotLimiter;

  boolean resetBlock = false;

  public SwerveCmd(Drivetrain sb_swerve, Supplier<Double> xSpdFunction, Supplier<Double> ySpdFunction, 
  Supplier<Double> turningSpdFunction, boolean fieldOrientedFunction, Supplier<Boolean> resetGyro) {

    this.sb_swerve             = sb_swerve;
    this.xSpdFunction          = xSpdFunction;
    this.ySpdFunction          = ySpdFunction;
    this.turningSpdFunction    = turningSpdFunction;
    this.fieldOrientedFunction = fieldOrientedFunction;
    this.resetGyro             = resetGyro;

    //Quantidade de mudanças que podem ocorrer por segundo
    this.m_xspeedLimiter       = new SlewRateLimiter(3);
    this.m_yspeedLimiter       = new SlewRateLimiter(3);
    this.m_rotLimiter          = new SlewRateLimiter(3);

    addRequirements(sb_swerve);

  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {// Get the x speed. We are inverting this because Xbox controllers return
    // negative values when we push forward.
     double xSpeed = -m_xspeedLimiter.calculate(ySpdFunction.get()) * Drivetrain.kMaxSpeed;

    // Get the y speed or sideways/strafe speed. We are inverting this because
    // we want a positive value when we pull to the left. Xbox controllers
    // return positive values when you pull to the right by default.
     double ySpeed = -m_yspeedLimiter.calculate(xSpdFunction.get()) * Drivetrain.kMaxSpeed;

    // Get the rate of angular rotation. We are inverting this because we want a
    // positive value when we pull to the left (remember, CCW is positive in
    // mathematics). Xbox controllers return positive values when you pull to
    // the right by default.
     double rot = -m_rotLimiter.calculate(turningSpdFunction.get()) * Drivetrain.kMaxAngularSpeed;

    if (Math.abs(ySpdFunction.get()) < 0.1){
      xSpeed = 0;
    }
    if (Math.abs(xSpdFunction.get()) < 0.1){
      ySpeed = 0;
    }
    if (Math.abs(turningSpdFunction.get()) < 0.1){
      rot = 0;
    }


      sb_swerve.drive(xSpeed, ySpeed, rot, fieldOrientedFunction);
      SmartDashboard.putString("ta parado?", "TA nao :(");
    

    resetG = resetGyro.get();

    if (resetG && resetBlock) {
      sb_swerve.resetGyro();
    }
    resetBlock = !resetG;

    SmartDashboard.putNumber("giro", sb_swerve.getRotation2dPigeon());


  }

  @Override
  public void end(boolean interrupted) {
    //Para Módulos
    sb_swerve.drive(0, 0, 0, true);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

}
