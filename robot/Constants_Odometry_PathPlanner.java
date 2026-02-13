// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.kinematics.DifferentialDriveKinematics;

public final class Constants_Odometry_PathPlanner {

  public static final class Drive {

    public static final int FL = 1;
    public static final int RL = 2;
    public static final int FR = 3;
    public static final int RR = 4;

    public static final double WHEEL_DIAMETER_METERS = 0.1524; // 6 in wheels
    public static final double GEAR_RATIO = 10.71;

    public static final double TRACK_WIDTH_METERS = 0.6;

    public static final DifferentialDriveKinematics KINEMATICS =
        new DifferentialDriveKinematics(TRACK_WIDTH_METERS);

    public static final double SLOW_SCALE = 0.4;
  }

  public static final class Controller {
    public static final int DRIVER = 0;
  }
}
