package first.robot;

public final class Constants {
  public static class OperatorConstants {
    public static final int DRIVER_CONTROLLER_PORT = 0;
  }

  public static class DriveConstants {
    // CAN ID'leri: REV Hardware Client'taki gerçek değerlere göre değiştirin
    public static final int LEFT_LEADER_ID = 1;
    public static final int LEFT_FOLLOWER_ID = 2;
    public static final int RIGHT_LEADER_ID = 3;
    public static final int RIGHT_FOLLOWER_ID = 4;

    public static final int CURRENT_LIMIT_AMPS = 50;
  }
    public static class ShooterConstants {
    public static final int LAUNCHER_MOTOR_ID = 5;
    public static final int FEEDER_MOTOR_ID = 6;

    public static final int LAUNCHER_CURRENT_LIMIT_AMPS = 60;
    public static final int FEEDER_CURRENT_LIMIT_AMPS = 60;

    // Güç değerleri -1.0 ile 1.0 arası; robotta deneyerek ayarlanır
    public static final double LAUNCHER_POWER = 1.0;
    public static final double FEEDER_POWER = 1.0;
    public static final double INTAKE_POWER = -0.5;

    // Feeder başlamadan önce launcher'ın hızlanma süresi (saniye)
    public static final double SPIN_UP_SECONDS = 1.0;
  }
}