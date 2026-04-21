package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;
//import com.ctre.phoenix6.sim.TalonFXSimState.MotorType;
//import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.revrobotics.spark.SparkLowLevel.MotorType;
//import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.controller.PIDController;
//import com.revrobotics.spark.SparkMax;
//import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

@SuppressWarnings("unused")
public class Intake extends SubsystemBase {

  boolean autob = false;

  //DigitalInput limit1 = new DigitalInput(1); 

  //DigitalInput limit2 = new DigitalInput(5); 

  SparkMax intake;

  VictorSPX intake_arm = new VictorSPX(15);

  DutyCycleEncoder encoder = new DutyCycleEncoder(3);

  PIDController pid = new PIDController(0.975, 0.000000002, 0);

  


  public Intake() {

    intake = new SparkMax(58 , MotorType.kBrushless);

    //encoder
    //encoder.setInverted(true);
    //encoder.reset();
    intake_arm.setNeutralMode(NeutralMode.Brake);
    SmartDashboard.putNumber("intakecoder",encoder.get());
    
  }

  public void intake_arm_front(){
      //SmartDashboard.putNumber("intakecoder",encoder.get());
      intake_arm.set(VictorSPXControlMode.PercentOutput, 0.5);
    
  }
  public void Aarmintake(){


      if (!autob){
      intake_arm.set(VictorSPXControlMode.PercentOutput, 0.3);
      intake.set(-1);
      }
      else {
        intake_arm.set(VictorSPXControlMode.PercentOutput, -0.3);
      intake.set(-1);
      }
    
    
  }

  public void resenhamaster(){
    autob = true;
  }

  public void Aintake(){
    
      intake.set(-1);
    
    
  }
  
  

  public void intake_arm_back(){
      intake_arm.set(VictorSPXControlMode.PercentOutput, -0.5);
      SmartDashboard.putNumber("intakecoder",encoder.get());
    
  }

  public void intake_arm_stop(){
   
    intake_arm.set(VictorSPXControlMode.PercentOutput,0);
    SmartDashboard.putNumber("intakecoder",encoder.get());
    
  }

  public void take(){
    SmartDashboard.putBoolean("ta takando msm?", true);
    SmartDashboard.putNumber("intakev", intake.get());
    intake.set(-1);
    intake_arm.set(VictorSPXControlMode.PercentOutput, 0.2);
  }

  public void take_stop(){
    SmartDashboard.putNumber("intakev", intake.get());
    intake.set(0);
    SmartDashboard.putBoolean("ta takando msm?", false);
    //intake.set(0);
  }

  @Override
  public void periodic() {
  }
}
