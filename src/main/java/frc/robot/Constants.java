// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class VisionConstants {
    // DIO port on roboRIO for Swyft Ranger PWM signal
    public static final int kRangerDioPort = 0;

    // Distance threshold for ball detection (meters)
    // When distance reads below this, a ball is present
    public static final double kBallDetectionThreshold = 0.15;

    // Scale factor to convert duty cycle (0-1) to meters
    // Calibrate this value based on your sensor setup
    public static final double kRangerScaleFactor = 0.3;
  }
}
