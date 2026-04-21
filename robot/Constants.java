package frc.robot;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;

public final class Constants {

  public static class DriverConstants {
    // Pilots IDs
    public static final int id_Pilot   = 0;
    public static final int id_CoPilot = 1;
  }


  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

   // Swerve Drive constants
  public static class SwerveConstants {
    // Comprimento do robô
    public static final double length = 0.75;
    // Largura do robô
    public static final double width  = 0.75;
    // Criação da posição dos módulos em relação ao centro do robô
    public static final SwerveDriveKinematics kinematics = new SwerveDriveKinematics(
                new Translation2d(width  / 2, -length / 2),
                new Translation2d(width  / 2, length  / 2),
                new Translation2d(-width / 2, -length / 2),
                new Translation2d(-width / 2, length  / 2));
  }

  


}
