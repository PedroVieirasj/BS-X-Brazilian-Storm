package frc.robot.subsystems.deploy;
import java.util.function.Supplier;
import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.config.PIDConstants;
import com.pathplanner.lib.config.RobotConfig;
import com.pathplanner.lib.controllers.PPHolonomicDriveController;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;

public class path extends SubsystemBase {


  public path(Drivetrain swerve) {
    // All other subsystem initialization
    // ...

    // Load the RobotConfig from the GUI settings. You should probably
    // store this in your Constants file
    RobotConfig config = null;
    try{
      SmartDashboard.putString("ta no try?","ta" );
      config = RobotConfig.fromGUISettings();
    } catch (Exception e) {
      SmartDashboard.putString("ta no try?","ta nao :(" );
      // Handle exception as needed
      e.printStackTrace();
    }

    
    // Configure AutoBuilder last
    AutoBuilder.configure(
            getEstimatePosition(swerve), // Robot pose supplier
            (pose) -> swerve.ResetPoseEstimator(pose), // Method to reset odometry (will be called if your auto has a starting pose)
            getRobotRelativeSpeeds(swerve), // ChassisSpeeds supplier. MUST BE ROBOT RELATIVE
            (speeds, feedforwards) -> swerve.drive(speeds), // Method that will drive the robot given ROBOT RELATIVE ChassisSpeeds. Also optionally outputs individual module feedforwards
            new PPHolonomicDriveController( // PPHolonomicController is the built in path following controller for holonomic drive trains
                    new PIDConstants(5.0, 0.0, 0.0), // Translation PID constants
                    new PIDConstants(0.2, 0.0, 0.0) // Rotation PID constants
            ),
            config, // The robot configuration
            () -> {
              // Boolean supplier that controls when the path will be mirrored for the red alliance
              // This will flip the path being followed to the red side of the field.
              // THE ORIGIN WILL REMAIN ON THE BLUE SIDE

              var alliance = DriverStation.getAlliance();
              if (alliance.isPresent()) {
                return alliance.get() == DriverStation.Alliance.Red;
              }
              return false;
            },
            swerve // Reference to this subsystem to set requirements
    );
  }

  public Supplier<Pose2d> getEstimatePosition(Drivetrain swerve){
    Supplier<Pose2d> getEstimatePosition = () -> {
        return swerve.m_poseEstimator.getEstimatedPosition();
    };
    
    return getEstimatePosition;
  } 

  public Supplier<ChassisSpeeds> getRobotRelativeSpeeds(Drivetrain swerve){
    Supplier<ChassisSpeeds> getRobotRelativeSpeeds = () -> {
        return ChassisSpeeds.fromRobotRelativeSpeeds(swerve.m_kinematics.toChassisSpeeds(swerve.m_frontLeft.getState(),swerve.m_frontRight.getState(),swerve.m_backLeft.getState(),swerve.m_backRight.getState()),swerve.getGyro2d());
    };
    
    return getRobotRelativeSpeeds;
  } 
}