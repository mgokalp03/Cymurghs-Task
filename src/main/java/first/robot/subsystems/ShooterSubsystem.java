package first.robot.subsystems;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import first.robot.Constants.ShooterConstants;
import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {
  private final SparkMax launcher =
      new SparkMax(ShooterConstants.LAUNCHER_MOTOR_ID, MotorType.kBrushless);
  private final SparkMax feeder =
      new SparkMax(ShooterConstants.FEEDER_MOTOR_ID, MotorType.kBrushless);

  public ShooterSubsystem() {
    SparkMaxConfig launcherConfig = new SparkMaxConfig();
    launcherConfig
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(ShooterConstants.LAUNCHER_CURRENT_LIMIT_AMPS);
    launcher.configure(
        launcherConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    SparkMaxConfig feederConfig = new SparkMaxConfig();
    feederConfig
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(ShooterConstants.FEEDER_CURRENT_LIMIT_AMPS);
    feeder.configure(
        feederConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Hiçbir komut çalışmıyorsa motorlar durur
    setDefaultCommand(run(this::stop).withName("Idle"));
  }

  private void stop() {
    launcher.stopMotor();
    feeder.stopMotor();
  }

  /** Atış: launcher hızlanır, süre dolunca feeder parçayı iter. */
  public Command launchCommand() {
    return Commands.sequence(
            run(() -> launcher.set(ShooterConstants.LAUNCHER_POWER))
                .withTimeout(ShooterConstants.SPIN_UP_SECONDS),
            run(
                () -> {
                  launcher.set(ShooterConstants.LAUNCHER_POWER);
                  feeder.set(ShooterConstants.FEEDER_POWER);
                }))
        .withName("Launch");
  }

  /** Parçayı içeri alır (iki tekerlek ters döner). */
  public Command intakeCommand() {
    return run(
            () -> {
              launcher.set(ShooterConstants.INTAKE_POWER);
              feeder.set(ShooterConstants.INTAKE_POWER);
            })
        .withName("Intake");
  }
}