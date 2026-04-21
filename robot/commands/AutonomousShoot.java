package frc.robot.commands;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Indexer;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Limelight;
import frc.robot.subsystems.Shooter;

public class AutonomousShoot extends Command {

  Shooter shooter;

  Limelight lime;

  Supplier<Double> angle;

  Indexer indexer;

  Intake intake;
 
  boolean shootButton;

  XboxController pilot;

  Timer timer;

  Timer timer2;


  public AutonomousShoot(Shooter shooter, Limelight lime,Indexer indexer, Intake intake) {

    this.shooter      = shooter;
    this.lime         = lime;
    this.indexer      = indexer;
    this.intake       = intake;
    this.timer        = new Timer();
    this.timer2       = new Timer();

  }

  @Override
  public void initialize() {
    timer.reset();
    timer2.reset();
    timer.start();
    timer2.start();
  }

  @Override
  public void execute() {

    intake.take();
   
       shooter.autoAim();
       shooter.shoot();

       if (timer.get() > 5){
      
      if (!lime.noTag()){
      if (timer.get() < 10){
        
       
        intake.intake_arm_front();
        indexer.indexer();
      }
      else{
        
        indexer.indexer();
        intake.intake_arm_back();
      } 
    }
    }
  }
  

    

  

  @Override
  public void end(boolean interrupted) {
    shooter.shoot_stop();
    indexer.indexer_stop();
    shooter.autoAimStop();
    intake.intake_arm_stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }

}
