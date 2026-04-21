package frc.robot.subsystems;

import org.opencv.core.Mat.Tuple2;

//import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
//import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
//import com.revrobotics.spark.SparkLowLevel.MotorType;
//import com.revrobotics.spark.SparkMax;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.Timer;
//import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

@SuppressWarnings("unused")
public class Indexer extends SubsystemBase {
  boolean trava = false;

  Timer timer = new Timer();

  //PWMSparkMax mini_shooter = new PWMSparkMax(8);

  //VictorSPX indexer = new VictorSPX(2);

  TalonFX horizontalIndexer;
  WPI_TalonSRX rightIndexer;
  WPI_TalonSRX leftIndexer;

  TalonFX mini_shooter;

   Encoder encoder_indexer = new Encoder(9, 8);
 
  public Indexer() {

    horizontalIndexer = new TalonFX(50);
    rightIndexer = new WPI_TalonSRX(21);
    leftIndexer = new WPI_TalonSRX(18);

    mini_shooter = new TalonFX(33);

    rightIndexer.setInverted(true);



  }

  public void Aindexer(Boolean tag){

    if (!tag){
    
       horizontalIndexer.set(-1);
    rightIndexer.set(-1);
    leftIndexer.set(-1);
    //indexer.set(ControlMode.PercentOutput,1);
    mini_shooter.set(-1);
    }
      
    
  }

  public void indexer(){

    SmartDashboard.putNumber("indexervel", encoder_indexer.getRate());
    //SmartDashboard.putNumber("voltageindex", indexer.getBusVoltage());


    

    /*if (encoder_indexer.getRate() > -300 && indexer.getBusVoltage() >=10 && !trava){
      indexer.set(ControlMode.PercentOutput,-1);
      if (timer.get() > 0.03){
        trava = false;
      }
      else {
        trava = true;
      }
    }
    else {
      if (encoder_indexer.getRate() < -900){
      trava = false;
      }*/
    horizontalIndexer.set(-1);
    rightIndexer.set(-0.75);
    leftIndexer.set(-1);
    //indexer.set(ControlMode.PercentOutput,1);
    mini_shooter.set(-1);
    //}
  }

  public void outdexer(){
    horizontalIndexer.set(0.4);
    rightIndexer.set(0.6);
    leftIndexer.set(0.6);
    mini_shooter.set(0);
    //indexer.set(ControlMode.PercentOutput,-0.5);
    //mini_shooter.set(-1);
  }

  public void indexer_stop(){
    //indexer.set(ControlMode.PercentOutput,0);
    //mini_shooter.set(0);
    //mini_shooter.disable();
    horizontalIndexer.set(0);
    rightIndexer.set(0);
    leftIndexer.set(0);
    mini_shooter.set(0);

  }

  @Override
  public void periodic() {
  }
}
