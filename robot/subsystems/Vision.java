/* 
package frc.robot.subsystems;

import edu.wpi.first.cameraserver.CameraServer;
import edu.wpi.first.cscore.CvSource;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Vision extends SubsystemBase {

  public Vision() {
    
    CameraServer.startAutomaticCapture(0);
    //CvSink cv = CameraServer.getVideo();
    CvSource out = CameraServer.putVideo("Blur", 1280, 480);
    CameraServer.addCamera(out);
    /* 
    //Codigo da camera
    new Thread(() -> {

        // Criacao da camera
        UsbCamera vs_camera = CameraServer.startAutomaticCapture(0);
        //resolucao da camera
        vs_camera.setResolution(640, 480); 

    }).start(); 
  }

  @Override
  public void periodic() {}
}
  */