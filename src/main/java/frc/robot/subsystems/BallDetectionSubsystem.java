// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.DutyCycle;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.VisionConstants;

/**
 * Subsystem for counting balls using a Swyft Ranger distance sensor
 * connected to a roboRIO DIO port (PWM/duty cycle output).
 */
public class BallDetectionSubsystem extends SubsystemBase {
  private final DigitalInput digitalInput;
  private final DutyCycle dutyCycle;

  private int ballCount = 0;
  private boolean ballPresent = false;
  private boolean lastBallPresent = false;

  public BallDetectionSubsystem() {
    digitalInput = new DigitalInput(VisionConstants.kRangerDioPort);
    dutyCycle = new DutyCycle(digitalInput);
  }

  @Override
  public void periodic() {
    // Swyft Ranger outputs duty cycle proportional to distance
    double output = dutyCycle.getOutput();
    double distance = output * VisionConstants.kRangerScaleFactor;

    // Ball is present if distance is less than threshold
    ballPresent = distance < VisionConstants.kBallDetectionThreshold && distance > 0.01;

    // Count on rising edge (ball just entered detection zone)
    if (ballPresent && !lastBallPresent) {
      ballCount++;
    }

    lastBallPresent = ballPresent;

    // Publish to SmartDashboard
    SmartDashboard.putNumber("Vision/DutyCycle", output);
    SmartDashboard.putNumber("Vision/Distance", distance);
    SmartDashboard.putNumber("Vision/BallCount", ballCount);
    SmartDashboard.putBoolean("Vision/BallPresent", ballPresent);
  }

  /**
   * @return true if a ball is currently detected
   */
  public boolean isBallPresent() {
    return ballPresent;
  }

  /**
   * @return the total number of balls counted
   */
  public int getBallCount() {
    return ballCount;
  }

  /**
   * Reset the ball counter to zero.
   */
  public void resetCount() {
    ballCount = 0;
  }

  /**
   * @return current distance reading in meters
   */
  public double getDistance() {
    return dutyCycle.getOutput() * VisionConstants.kRangerScaleFactor;
  }
}
