// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.arm;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class WheelSubsystem extends SubsystemBase {
  /** Creates a new ArmSubsystem. */
  private final TalonFX spindexerMotor =
    new TalonFX(0);
  private final PositionVoltage request =
    new PositionVoltage(0);
  public WheelSubsystem() {
    
    var cfg = new TalonFXConfiguration();
      cfg.Slot0.kV = WheelConstants.kV;
      cfg.Slot0.kS = WheelConstants.kS;
      cfg.CurrentLimits.StatorCurrentLimitEnable = true;
      cfg.CurrentLimits.StatorCurrentLimit = 70;
      cfg.CurrentLimits.StatorCurrentLimitEnable = true;
      cfg.CurrentLimits.SupplyCurrentLimit = 50;
      spindexerMotor.getConfigurator().apply(cfg);
  }

  public void goToPosition(double rotations) {
    spindexerMotor.setControl(
      request.withPosition(rotations));


  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
