package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.CANcoder;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;


public class SwerveModule {
  private static final double kWheelRadius = 0.038;
  //private static final int kEncoderResolution = 42;

  //private static final double kModuleMaxAngularVelocity = 2;
  //private static final double kModuleMaxAngularAcceleration = 4; // radians per second squared
  
  SparkMax m_driveMotor;
  SparkMax m_turningMotor;

  RelativeEncoder driveEnc, turningEnc;

  SparkMaxConfig driveConfig, turningConfig;

  //AlternateEncoderConfig driveConfig = new AlternateEncoderConfig();

  //private final AnalogGyro m_gyro = new AnalogGyro(0);


  private CANcoder m_turningEncoder;

  //RelativeEncoder m_driveEncoder;

  double turningenc = 0;

  double driveenc = 0;
  

  // Gains are for example purposes only - must be determined for your own robot!
  private final PIDController m_drivePIDController = new PIDController(1.7, 0, 0);

  // Gains are for example purposes only - must be determined for your own robot!
  private final PIDController m_turningPIDController =
      new PIDController(
        0.15,
          0.0007,
          0);
          
          //new TrapezoidProfile.Constraints(kModuleMaxAngularVelocity, kModuleMaxAngularAcceleration)

  // Gains are for example purposes only - must be determined for your own robot!
  //private final SimpleMotorFeedforward m_driveFeedforward = new SimpleMotorFeedforward(1,3);
  //private final SimpleMotorFeedforward m_turnFeedforward = new SimpleMotorFeedforward(1, 0.5);

  

  /**
   * Constructs a SwerveModule with a drive motor, turning motor, drive encoder and turning encoder.
   *
   * @param driveMotorChannel PWM output for the drive motor.
   * @param turningMotorChannel PWM output for the turning motor.
   * @param driveEncoderChannelA DIO input for the drive encoder channel A
   * @param driveEncoderChannelB DIO input for the drive encoder channel B
   * @param turningEncoderChannelA DIO input for the turning encoder channel A
   * @param turningEncoderChannelB
   */
  @SuppressWarnings("removal")
  public SwerveModule(int driveMotorChannel, int turningMotorChannel, int turningEncoderChannelA,boolean inverted,boolean invertedt) {
    m_driveMotor = new SparkMax(driveMotorChannel, MotorType.kBrushless);
    m_turningMotor = new SparkMax(turningMotorChannel, MotorType.kBrushless);

    driveConfig = new SparkMaxConfig();
    turningConfig = new SparkMaxConfig();

    
    driveConfig.smartCurrentLimit(20);
    turningConfig.smartCurrentLimit(20);

    driveConfig.inverted(inverted);
    turningConfig.inverted(invertedt);
    

    driveConfig.encoder
    .positionConversionFactor(kWheelRadius)
    .velocityConversionFactor(kWheelRadius);

    driveEnc = m_driveMotor.getEncoder();

    driveEnc.setPosition(0);

   
    m_driveMotor.configure(driveConfig, SparkMax.ResetMode.kResetSafeParameters, SparkMax.PersistMode.kNoPersistParameters);
    m_turningMotor.configure(turningConfig, SparkMax.ResetMode.kResetSafeParameters, SparkMax.PersistMode.kNoPersistParameters);
    

    m_turningEncoder = new CANcoder(turningEncoderChannelA);

    //m_turningEncoder.getAbsolutePosition().getValue().in(Radians);
    // Set the distance per pulse for the drive encoder. We can simply use the
    // distance traveled for one rotation of the wheel divided by the encoder
    // resolution.
    //driveenc = m_driveMotor.getEncoder().getPosition() * (2 * Math.PI * kWheelRadius / kEncoderResolution);
    
    // Set the distance (in this case, angle) in radians per pulse for the turning encoder.
    // This is the the angle through an entire rotation (2 * pi) divided by the
    // encoder resolution.
    //turningenc = m_turningEncoder.getPosition().getValueAsDouble() * (2 * Math.PI / kEncoderResolution);

    // Limit the PID Controller's input range between -pi and pi and set the input
    // to be continuous.
    m_turningPIDController.enableContinuousInput(-90,90);
  }

  /**
   * Returns the current state of the module.
   *
   * @return The current state of the module.
   */
  public SwerveModuleState getState() {
    return new SwerveModuleState(
      driveEnc.getVelocity() / 60, getRot2DTurningPosition());
  }

  public double getSpeed() {
    return driveEnc.getVelocity();
  }


  public double getTurningPosition() {
    return -m_turningEncoder.getAbsolutePosition().getValueAsDouble() * 360;
  }
  public Rotation2d getRot2DTurningPosition() {
    return new Rotation2d(Units.degreesToRadians(getTurningPosition()));
  }

  /**
   * Returns the current position of the module.
   *
   * @return The current position of the module.
   */
  public SwerveModulePosition getPosition() {
    return new SwerveModulePosition(
      driveEnc.getPosition(), getRot2DTurningPosition());
  }

  /**
   * Sets the desired state for the module.
   *
   * @param desiredState Desired state with speed and angle.
   */
  public void setDesiredState(SwerveModuleState desiredState) {
    var encoderRotation = getRot2DTurningPosition();


   
    // Optimize the reference state to avoid spinning further than 90 degrees

    // Scale speed by cosine of angle error. This scales down movement perpendicular to the desired
    // direction of travel that can occur when modules change directions. This results in smoother
    // driving.
    desiredState.speedMetersPerSecond *= desiredState.angle.minus(encoderRotation).getCos();


     desiredState.optimize(desiredState.angle);


    // Calculate the drive output from the drive PID controller.
    final double driveOutput =
        m_drivePIDController.calculate(driveEnc.getVelocity() / 60, desiredState.speedMetersPerSecond);

    //final double driveFeedforward = m_driveFeedforward.calculate(desiredState.speedMetersPerSecond);

    // Calculate the turning motor output from the turning PID controller.
    final double turnOutput =
        m_turningPIDController.calculate(getTurningPosition(), desiredState.angle.getDegrees());

    //final double turnFeedforward =
      //  m_turnFeedforward.calculate(m_turningPIDController.getSetpoint().velocity);

      if (desiredState.speedMetersPerSecond / 3.5 > 0.1){
        m_driveMotor.stopMotor();
      }
      else{
        m_driveMotor.set((desiredState.speedMetersPerSecond / 3.5));
      }
    m_driveMotor.setVoltage(driveOutput);// + driveFeedforward

    m_turningMotor.setVoltage(turnOutput * 0.5);//  + turnFeedforward 

    SmartDashboard.putNumber("turning goal", desiredState.angle.getDegrees());
    SmartDashboard.putNumber("turning", getTurningPosition());

    SmartDashboard.putNumber("drive goal", desiredState.speedMetersPerSecond);
    SmartDashboard.putNumber("drive", driveOutput);

    
  }
}