package frc.robot;

import frc.robot.commands.AutoShootCmd;
import frc.robot.commands.AutonomousShoot;
//import frc.robot.commands.AutoClimbDownCmd;
//import frc.robot.commands.AutoClimbUpCmd;
import frc.robot.commands.AutoIndexCmd;
import frc.robot.commands.AutoIntakeCmd;
import frc.robot.commands.AutoShootCmd;
import frc.robot.commands.ShootCmd;
import frc.robot.commands.SwerveCmd;
//import frc.robot.subsystems.Camera;
//import frc.robot.subsystems.Climber;
import frc.robot.subsystems.Drivetrain;
import frc.robot.subsystems.Indexer;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Limelight;
import frc.robot.subsystems.Shooter;
//import frc.robot.subsystems.Storage;
//import frc.robot.subsystems.Vision;
import frc.robot.subsystems.deploy.path;

import com.fasterxml.jackson.annotation.ObjectIdGenerators.None;
import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
//import com.pathplanner.lib.auto.NamedCommands;
import com.pathplanner.lib.path.PathPlannerPath;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Timer;
//import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

@SuppressWarnings("unused")
public class RobotContainer {

  //String pathpath = "caminhoinho";
   
  
  //SendableChooser<Command> autoChooser;

   
  XboxController pilot   = new XboxController(Constants.DriverConstants.id_Pilot);
  XboxController copilot = new XboxController(Constants.DriverConstants.id_CoPilot);

  
  
  public final Drivetrain swerve = new Drivetrain();

  public final Limelight lime = new Limelight();

  private final Shooter shooter = new Shooter(lime, pilot);

  Intake intake = new Intake();

  //Timer timer  = new Timer();

  //Climber climber = new Climber();

  Indexer indexer = new Indexer();

  //private final ShooterCmd cmd = new ShooterCmd();

  
  //public Storage storage = new Storage();

  //Pose2d pose2 = new Pose2d(3.840, 7.369,swerve.getGyro2d());




  
  //Vision     vision       = new Vision();
  //Camera     camera       = new Camera();

   //private final PIDController limePID = new PIDController(0.03, 0.01, 0);


   public double pid;

  // Replace with CommandPS4Controller or CommandJoystick if needed
  //private final CommandXboxController m_driverController =
     // new CommandXboxController(OperatorConstants.kDriverControllerPort);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    

    

    
    
   NamedCommands.registerCommand(
  "AutoShoot",
    Commands.run(() -> shooter.Ashoot())
  );
 
   NamedCommands.registerCommand(
  "AutoIndex",
    Commands.run(() -> indexer.Aindexer(lime.noTag()))
  );
    NamedCommands.registerCommand(
  "AutoIntake",
    Commands.run(() -> intake.Aintake())
  );
  NamedCommands.registerCommand(
  "AutoIntakeArm",
    Commands.run(() -> intake.Aarmintake())
  );
  NamedCommands.registerCommand(
  "AutoIntakeArmBack",
    Commands.run(() -> intake.resenhamaster())
  );
    //NamedCommands.registerCommand("AutoClimbUp",new AutoClimbUpCmd(climber));
    //NamedCommands.registerCommand("AutoClimbDown",new AutoClimbDownCmd(climber));


    path caminho = new path(swerve);

    
    // Configure the trigger bindings
    //configureBindings();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  public void configureBindings() {
    
    
      
    
      swerve.setDefaultCommand(new SwerveCmd(
      swerve,
      () -> -pilot.getLeftX(),
      () -> pilot.getLeftY(),
      () ->( pilot.getRightX() * 2),
      true,
      () -> pilot.getAButton())
      );
    /* 
   


      shooter.setDefaultCommand(new RunCommand(() ->{
        if (copilot.getRightTriggerAxis() > 0){
          shooter.shoot();
        }
        else{
          shooter.shoot_stop();
        }
        
        if (copilot.getLeftTriggerAxis() > 0){
          SmartDashboard.putBoolean("tana", true);
          shooter.autoAim();
        }
        else{
          shooter.autoAimStop();
        }

        shooter.shootcali(copilot.getYButton(),copilot.getXButton());

      }, shooter));

      /*climber.setDefaultCommand(new RunCommand(() ->{
        if (copilot.getPOV() == 0){
          climber.climb_up();
        }
        else if (copilot.getPOV() == 180){
          climber.climb_down();
        }
      
      }, climber));*/

      /* 

      intake.setDefaultCommand(new RunCommand(() ->{
        if (copilot.getBButton()){
          intake.take();
          SmartDashboard.putBoolean("ta takando?", true);
          //|intake.intake_arm_front();
        }
        else if (copilot.getPOV() == 90){
          intake.intake_arm_front();
        } 
        else if (copilot.getPOV() == 270){
          intake.intake_arm_back();
        }    
        else{
          intake.take_stop();
          SmartDashboard.putBoolean("ta takando?", false);
          intake.intake_arm_stop();
        }
      
      }, intake));
      

      indexer.setDefaultCommand(new RunCommand(() ->{
        if (copilot.getAButton()){
          indexer.indexer();
        }
        else if (copilot.getYButton()){
          indexer.outdexer();
        }
        else{
          indexer.indexer_stop();
        }
      }, indexer));


    // Schedule `exampleMethodCommand` when the Xbox controller's B button is pressed,
    // cancelling on release.
    */
  }

  

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
      
      //return null;

     //return new AutonomousShoot(shooter,lime,indexer,intake);
     return null;
    
      
  




    
    
    /*autoChooser = AutoBuilder.buildAutoChooser();

    // Another option that allows you to specify the default auto by its name
    // autoChooser = AutoBuilder.buildAutoChooser("My Default Auto");

    SmartDashboard.putData("Auto Chooser", autoChooser);


    try{
      PathPlannerPath path = PathPlannerPath.fromPathFile(autoChooser.getSelected().getName());
      swerve.ResetPoseEstimator(path.getStartingHolonomicPose().get());
    } 
    catch (Exception e){

    }*/
    

    
    // An example command will be run in autonomous
    //return new PathPlannerAuto("New Auto");
    /*try{

      // Load the path you want to follow using its name in the GUI
      PathPlannerPath path = PathPlannerPath.fromPathFile("desespero");
      SmartDashboard.putString("ta no catch", "ta nao :()");
      
      swerve.ResetPoseEstimator(path .getStartingHolonomicPose().get());
      SmartDashboard.putNumber("x", path.getStartingHolonomicPose().get().getX());
      SmartDashboard.putNumber("y", path.getStartingHolonomicPose().get().getY());
      SmartDashboard.putNumber("z", path.getStartingHolonomicPose().get().getRotation().getDegrees());

        

        // Create a path following command using AutoBuilder. This will also trigger event markers.
        //return AutoBuilder.followPath(path);
        return AutoBuilder.buildAuto("New Auto");
    } catch (Exception e) {
      SmartDashboard.putString("ta no catch", "ta :(");
      SmartDashboard.putString("erro", e.getMessage() + " | " + e.getStackTrace());
      DriverStation.reportError("Big oops: " + e.getMessage(), e.getStackTrace());
      return Commands.none();
  }*/
  
}
}
