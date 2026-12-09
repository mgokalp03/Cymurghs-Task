package first.robot;

import org.wpilib.command2.button.CommandXboxController;
import first.robot.Constants.OperatorConstants;
import first.robot.subsystems.Drivetrain;
import first.robot.subsystems.ShooterSubsystem;

public class RobotContainer {
  private final Drivetrain drivetrain = new Drivetrain();
  private final ShooterSubsystem shooter = new ShooterSubsystem();

  private final CommandXboxController driver =
      new CommandXboxController(OperatorConstants.DRIVER_CONTROLLER_PORT);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    drivetrain.setDefaultCommand(
   drivetrain.run(() -> drivetrain.arcadeDrive(-driver.getLeftY(), -driver.getRightX())));
   
  driver.rightBumper().whileTrue(shooter.launchCommand());
  driver.leftBumper().whileTrue(shooter.intakeCommand());
  }
  
}