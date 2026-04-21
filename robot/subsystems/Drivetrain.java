package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.Pigeon2;
import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Robot;


/** Represents a swerve drive style drivetrain. */
public class Drivetrain extends SubsystemBase{

  public final Limelight lime = new Limelight();

  public static final double kMaxSpeed =10; // 3 meters per second
  public static final double kMaxAngularSpeed = Math.PI; // 1/2 rotation per second

  private final Translation2d m_frontLeftLocation = new Translation2d(0.381, 0.381);
  private final Translation2d m_frontRightLocation = new Translation2d(0.381, -0.381);
  private final Translation2d m_backLeftLocation = new Translation2d(-0.381, 0.381);
  private final Translation2d m_backRightLocation = new Translation2d(-0.381, -0.381);




  public final SwerveModule m_frontLeft = new SwerveModule(10, 24, 9,false,false);
  public final SwerveModule m_frontRight = new SwerveModule(4, 35, 11,false,false);
  public final SwerveModule m_backLeft = new SwerveModule(6, 5, 12,false,false);
  public final SwerveModule m_backRight = new SwerveModule(45,27, 4,false,false);

  public Pigeon2 m_gyro = new Pigeon2(13);

  private final PIDController limePID = new PIDController(0.02, 0.01, 0);

  private final Field2d field2d = new Field2d();

  public final SwerveDriveKinematics m_kinematics =
      new SwerveDriveKinematics(
          m_frontLeftLocation, m_frontRightLocation, m_backLeftLocation, m_backRightLocation);

  /* Here we use SwerveDrivePoseEstimator so that we can fuse odometry readings. The numbers used
  below are robot specific, and should be tuned. */
  public final SwerveDrivePoseEstimator m_poseEstimator =
      new SwerveDrivePoseEstimator(
          m_kinematics,
          getGyro2d(),
          new SwerveModulePosition[] {
            m_frontLeft.getPosition(),
            m_frontRight.getPosition(),
            m_backLeft.getPosition(),
            m_backRight.getPosition()
          },
          new Pose2d(),
          VecBuilder.fill(0.05, 0.05, Units.degreesToRadians(5)),
          VecBuilder.fill(0.5, 0.5, Units.degreesToRadians(30)));

  public Drivetrain() {
    m_gyro.reset();

  }

  public double limePid(){

    if (lime.noTag()){
      return 0;
    }
    else{
      return limePID.calculate(lime.getX(), 0);
    }

    
    
  }

  public void ResetPoseEstimator(Pose2d newpose) {
    m_poseEstimator.resetPose(newpose);
    SmartDashboard.putString("ta resetando?", "ta");


    /* new SwerveDrivePoseEstimator(
          m_kinematics,
          getGyro2d(),
          new SwerveModulePosition[] {
            m_frontLeft.getPosition(),
            m_frontRight.getPosition(),
            m_backLeft.getPosition(),
            m_backRight.getPosition()
          },
          newpose,
          VecBuilder.fill(0.05, 0.05, Units.degreesToRadians(5)),
          VecBuilder.fill(0.5, 0.5, Units.degreesToRadians(30))); */
  }

  public void resetGyro(){
    m_gyro.reset();
  }

  public void ChassisSpeeds(){
    ChassisSpeeds();
  }

  /**
   * Method to drive the robot using joystick info.
   *
   * @param xSpeed Speed of the robot in the x direction (forward).
   * @param ySpeed Speed of the robot in the y direction (sideways).
   * @param rot Angular rate of the robot.
   * @param fieldRelative Whether the provided x and y speeds are relative to the field.
   */
  public void drive(
      double xSpeed, double ySpeed, double rot, boolean fieldRelative) {
    var swerveModuleStates =
        m_kinematics.toSwerveModuleStates(
            ChassisSpeeds.discretize(
                fieldRelative
                    ? ChassisSpeeds.fromFieldRelativeSpeeds(
                        xSpeed, ySpeed, rot, getGyro2d())
                    : new ChassisSpeeds(xSpeed, ySpeed, rot),
                Robot.kDefaultPeriod));
    SwerveDriveKinematics.desaturateWheelSpeeds(swerveModuleStates, kMaxSpeed);
    m_frontLeft.setDesiredState(swerveModuleStates[2]);
    m_frontRight.setDesiredState(swerveModuleStates[3]);
    m_backLeft.setDesiredState(swerveModuleStates[0]);
    m_backRight.setDesiredState(swerveModuleStates[1]);
  }


  public void drive(ChassisSpeeds speed) {
    var swerveModuleStates =
        m_kinematics.toSwerveModuleStates(
            ChassisSpeeds.discretize(speed,Robot.kDefaultPeriod));
    SwerveDriveKinematics.desaturateWheelSpeeds(swerveModuleStates, kMaxSpeed);
    m_frontLeft.setDesiredState(swerveModuleStates[2]);
    m_frontRight.setDesiredState(swerveModuleStates[3]);
    m_backLeft.setDesiredState(swerveModuleStates[0]);
    m_backRight.setDesiredState(swerveModuleStates[1]);
  }
  

  /** Updates the field relative position of the robot. */
  public void updateOdometry() {
    m_poseEstimator.update(
      getGyro2d(),
      //m_gyro.getRotation2d(),
        new SwerveModulePosition[] {
          m_frontLeft.getPosition(),
          m_frontRight.getPosition(),
          m_backLeft.getPosition(),
          m_backRight.getPosition()
        });    



    boolean useMegaTag2 = false; //set to false to use MegaTag1
    boolean doRejectUpdate = true;
    if(useMegaTag2 == false)
    {
      LimelightHelpers.PoseEstimate mt1 = LimelightHelpers.getBotPoseEstimate_wpiBlue("limelight");
      
      if(mt1.tagCount == 1 && mt1.rawFiducials.length == 1)
      {
        if(mt1.rawFiducials[0].ambiguity > .7)
        {
          doRejectUpdate = true;
        }
        if(mt1.rawFiducials[0].distToCamera > 3)
        {
          doRejectUpdate = true;
        }
      }
      if(mt1.tagCount == 0)
      {
        doRejectUpdate = true;
      }

      if(!doRejectUpdate)
      {
        m_poseEstimator.setVisionMeasurementStdDevs(VecBuilder.fill(.5,.5,9999999));
        m_poseEstimator.addVisionMeasurement(
            mt1.pose,
            mt1.timestampSeconds);
      }
    }
    else if (useMegaTag2 == true)
    {
      LimelightHelpers.SetRobotOrientation("limelight", m_poseEstimator.getEstimatedPosition().getRotation().getDegrees(), 0, 0, 0, 0, 0);
      LimelightHelpers.PoseEstimate mt2 = LimelightHelpers.getBotPoseEstimate_wpiBlue_MegaTag2("limelight");
      if(Math.abs(m_gyro.getAngularVelocityZWorld().getValueAsDouble()) > 720) // if our angular velocity is greater than 720 degrees per second, ignore vision updates
      {
        doRejectUpdate = true;
      }
      if(mt2.tagCount == 0)
      {
        doRejectUpdate = true;
      }
      if(!doRejectUpdate)
      {
        m_poseEstimator.setVisionMeasurementStdDevs(VecBuilder.fill(.7,.7,9999999));
        m_poseEstimator.addVisionMeasurement(
            mt2.pose,
            mt2.timestampSeconds);
      }
    }    
  }

  public double getRotation2dPigeon(){
    return -m_gyro.getRotation2d().getDegrees();/////////////////////
    }

  public Rotation2d getGyro2d(){
    return Rotation2d.fromDegrees(Math.IEEEremainder((getRotation2dPigeon()) % 360, 360.0));
  } 


  @Override
  public void periodic() {

    field2d.setRobotPose(m_poseEstimator.getEstimatedPosition());
    SmartDashboard.putData(field2d);

    SmartDashboard.putNumber("X", m_poseEstimator.getEstimatedPosition().getX());
    SmartDashboard.putNumber("Y", m_poseEstimator.getEstimatedPosition().getY());
    SmartDashboard.putNumber("rotation", m_poseEstimator.getEstimatedPosition().getRotation().getDegrees());
    SmartDashboard.putNumber("limelight id", LimelightHelpers.getBotPoseEstimate_wpiBlue("limelight").tagCount);



    
  }
}