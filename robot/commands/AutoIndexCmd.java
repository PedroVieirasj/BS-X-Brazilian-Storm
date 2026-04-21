package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Indexer;

public class AutoIndexCmd extends Command {

  Indexer indexer;


  public AutoIndexCmd(Indexer indexer) {

    this.indexer      = indexer;

  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    indexer.indexer();

  }

  @Override
  public void end(boolean interrupted) {
    indexer.indexer_stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }

}
