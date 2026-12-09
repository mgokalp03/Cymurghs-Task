package first.robot.subsystems;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import first.robot.Constants.DriveConstants;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.drive.DifferentialDrive;

public class Drivetrain extends SubsystemBase {
  private final SparkMax leftLeader =
      new SparkMax(DriveConstants.LEFT_LEADER_ID, MotorType.kBrushless);
  private final SparkMax leftFollower =
      new SparkMax(DriveConstants.LEFT_FOLLOWER_ID, MotorType.kBrushless);
  private final SparkMax rightLeader =
      new SparkMax(DriveConstants.RIGHT_LEADER_ID, MotorType.kBrushless);
  private final SparkMax rightFollower =
      new SparkMax(DriveConstants.RIGHT_FOLLOWER_ID, MotorType.kBrushless);

  private final DifferentialDrive drive = new DifferentialDrive(leftLeader, rightLeader);

  public Drivetrain() {
    SparkMaxConfig baseConfig = new SparkMaxConfig();
    baseConfig.idleMode(IdleMode.kBrake).smartCurrentLimit(DriveConstants.CURRENT_LIMIT_AMPS);

    // Sol taraf
    SparkMaxConfig leftLeaderConfig = new SparkMaxConfig();
    leftLeaderConfig.apply(baseConfig).inverted(false);
    leftLeader.configure(
        leftLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    SparkMaxConfig leftFollowerConfig = new SparkMaxConfig();
    leftFollowerConfig.apply(baseConfig).follow(leftLeader);
    leftFollower.configure(
        leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Sağ taraf (ters monte edildiği için inverted)
    SparkMaxConfig rightLeaderConfig = new SparkMaxConfig();
    rightLeaderConfig.apply(baseConfig).inverted(true);
    rightLeader.configure(
        rightLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    SparkMaxConfig rightFollowerConfig = new SparkMaxConfig();
    rightFollowerConfig.apply(baseConfig).follow(rightLeader);
    rightFollower.configure(
        rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  /** Arcade sürüş: ileri/geri ve dönüş. */
  public void arcadeDrive(double forward, double rotation) {
    drive.arcadeDrive(forward, rotation);
  }

  public void stop() {
    drive.stopMotor();
  }
}