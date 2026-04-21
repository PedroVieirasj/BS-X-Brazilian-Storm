package frc.robot.subsystems;

import java.util.Arrays;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.ctre.phoenix6.hardware.TalonFX;
//import com.ctre.phoenix.motorcontrol.ControlMode;
//import com.ctre.phoenix.motorcontrol.can.VictorSPX;
//import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
//import com.revrobotics.spark.ClosedLoopSlot;
//import com.revrobotics.spark.FeedbackSensor;
//import com.revrobotics.spark.SparkBase.ControlType;
//import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

@SuppressWarnings("unused")
public class Shooter extends SubsystemBase {
  double[] x = {0.3,0.4,0.52,0.7,1};
  double[] y = {-0.95,-0.75,-0.7,-0.67,-0.6};

  double turret_direction = 0.07;


  SparkMax shooter1;
  SparkMax shooter2;

  double boton = 0;

  DigitalInput limit1 = new DigitalInput(1); 

  DigitalInput limit2 = new DigitalInput(0); 
  
  //Encoder encoder_angle = new Encoder(8, 9);

 Encoder encoder_turret = new Encoder(4,5);

  //WPI_TalonSRX angle = new WPI_TalonSRX(12);

  SparkMax turret = new SparkMax(7 , MotorType.kBrushless);

  PIDController ShootPID = new PIDController(0.0002, 0, 0);

  PIDController TurretPID = new PIDController(0.0035, 0.000000002, 0);

  SparkClosedLoopController closedLoopController1;
   SparkClosedLoopController closedLoopController2;

  SparkMaxConfig motorConfig;

   SparkMaxConfig motorConfig2;

   double last_TA;

   
  Limelight lime;
  


  public Shooter(Limelight lime, XboxController pilot) {

    this.lime = lime;

    

    //turret.setInverted(true);
    shooter1 = new SparkMax(1, MotorType.kBrushless);
    shooter2 = new SparkMax(2, MotorType.kBrushless);

     motorConfig = new SparkMaxConfig();

     motorConfig2 = new SparkMaxConfig();


    closedLoopController1 = shooter1.getClosedLoopController();
    closedLoopController2 = shooter2.getClosedLoopController();

    

     motorConfig.encoder
        .positionConversionFactor(1)
        .velocityConversionFactor(1);

      motorConfig.voltageCompensation(12);

      motorConfig2.voltageCompensation(12);

      //motorConfig2.follow(shooter2);
      motorConfig2.inverted(true);


      shooter1.configure(motorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
      shooter2.configure(motorConfig2, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

  }

  public void shootcali(boolean boto,boolean boto2){
    if (boto){
      boton += 0.01;
    }
    else if (boto2){
      boton -= 0.01;
    }
    SmartDashboard.putNumber("boton", boton);
  }

  public void Ashoot(){
    
    shooter2.set(interpolarPontos(x,y,last_TA));
    shooter1.set(interpolarPontos(x,y,last_TA));
    autoAim();
    
  }
  
  public void shoot() {

    //shooter1.set(boton);
    //shooter2.set(boton);

    SmartDashboard.putNumber("boton", boton);
    SmartDashboard.putNumber("ta",lime.getArea());
    
    shooter2.set(interpolarPontos(x,y,last_TA));
    //shooter1.set(-0.2);
    shooter1.set(interpolarPontos(x,y,last_TA));
    //closedLoopController1.setSetpoint(interpolarPontos(x,y,last_TA), ControlType.kVelocity, ClosedLoopSlot.kSlot1);
    //shooter2.resumeFollowerMode();

    SmartDashboard.putNumber("shoooter1", shooter1.get());
    SmartDashboard.putNumber("shoooter2", shooter2.get());

    SmartDashboard.putNumber("shoooter2", shooter2.get());

    SmartDashboard.putNumber("interpolar", interpolarPontos(x,y,last_TA));

    SmartDashboard.putNumber("shooter1rpm", shooter1.getEncoder().getVelocity());
    SmartDashboard.putNumber("shooter2rpm", shooter2.getEncoder().getVelocity());

    if (lime.id == 9 || lime.id == 10 || lime.id == 11 || lime.id == 2 || lime.id == 8 || lime.id == 5 || lime.id == 26 || lime.id == 25 || lime.id == 18 || lime.id == 27 || lime.id == 26 || lime.id == 25 || lime.id == 17|| lime.id == 3  || lime.id == 4){
      last_TA = lime.getArea();
    }

    
    //closedLoopController2.setSetpoint(-interpolarPontos(x,y,lime.getX()), ControlType.kVelocity, ClosedLoopSlot.kSlot1);
    //shooter1.set(ShootPID.calculate(shooter1.getEncoder().getVelocity(), ((lime.area * 800) + (pilot.getLeftY() * 2000))));
    //shooter2.set(ShootPID.calculate(shooter2.getEncoder().getVelocity(), ((lime.area * 800) + (pilot.getLeftY() * 2000))));
  }

  public void shoot_stop(){
    shooter1.set(0);
    shooter2.set(0);
  }

  /*public void angle(double vel) {
    angle.set(vel * 0.3);
  }*/

  public void autoAim(){
    

    

  
    SmartDashboard.putNumber("TX", lime.getX());
    //SmartDashboard.putNumber("turretpower", turret.getMotorOutputPercent());
    //SmartDashboard.putNumber("turretPID", TurretPID.calculate(lime.getX()));
    SmartDashboard.putNumber("turret encoder", encoder_turret.get());


    
    
   if (lime.id == 10||lime.id == 9 || lime.id == 11 || lime.id == 2 || lime.id == 8 || lime.id == 5 || lime.id == 26 || lime.id == 25 || lime.id == 18 || lime.id == 27 || lime.id == 26 || lime.id == 25  || lime.id == 17 || lime.id == 3  || lime.id == 4){
    SmartDashboard.putBoolean("taveno", true);
    double pidt = TurretPID.calculate(lime.getX());
    if ((limit1.get() && pidt  > 0)){
      turret.set(pidt);
    }
    else if (encoder_turret.get() > -4600 && pidt < 0){
      turret.set(pidt);
    }
    else if (!limit1.get() && !limit2.get()){
      turret.set(pidt);
    }
    else {
      turret.set(0);
    }
  }
  else{

    SmartDashboard.putBoolean("tano else", true);

    SmartDashboard.putBoolean("limit1", !limit1.get());
    SmartDashboard.putBoolean("limit2", !limit2.get());
    SmartDashboard.putNumber("turret_direction", turret_direction);
    //SmartDashboard.putNumber("turret_power", turret.getE);
    
    turret.set(turret_direction);

    SmartDashboard.putBoolean("taveno", false);

  if (!limit1.get()){
      encoder_turret.reset();
      turret_direction = -0.07;
    }
    else if (encoder_turret.get() >= 4600) {
      turret_direction = 0.07;
    }
  }
}

public void autoAimStop() {
  SmartDashboard.putBoolean("limit1", !limit1.get());
    SmartDashboard.putBoolean("limit2", !limit2.get());
    SmartDashboard.putNumber("turret_direction", turret_direction);
    turret.set(0);
  }

  public static double interpolarPontos(double[] x, double[] y, double xVal) {
        // Encontra a posição do valor xVal no array x
        int pos = Arrays.binarySearch(x, xVal);
        
        // Se o valor já existe no array, retorna o y correspondente
        if (pos >= 0) return y[pos];
        
        // Se pos < 0, a posição de inserção é -(pos + 1)
        int index = -(pos + 1);
        
        // Verifica limites
        if (index <= 0) return y[0];
        if (index >= x.length) return y[y.length - 1];
        
        // Interpola entre index-1 e index
        double x0 = x[index - 1];
        double y0 = y[index - 1];
        double x1 = x[index];
        double y1 = y[index];
        
        return y0 + (y1 - y0) * (xVal - x0) / (x1 - x0);
    }

    /*public double shooter_speed() {
        double pontoInterp = 1.5;
        double resultado = interpolarPontos(x, y, pontoInterp);
        return resultado;
    }*/




  @Override
  public void periodic() {
  }
}
