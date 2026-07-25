// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.arm;


import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class WheelSubsystem extends SubsystemBase {
  /** Creates a new ArmSubsystem. */
  public final static TalonFX spindexerMotor =
    new TalonFX(43);
  private final VelocityVoltage request =
    new VelocityVoltage(0);
  
  
  public WheelSubsystem() {
    var cfg = new TalonFXConfiguration();
      cfg.Slot0.kV = WheelConstants.kV;
      cfg.Slot0.kS = WheelConstants.kS;
      cfg.CurrentLimits.StatorCurrentLimit = 70;
      cfg.CurrentLimits.StatorCurrentLimitEnable = true;
      cfg.CurrentLimits.SupplyCurrentLimit = 50;
      cfg.CurrentLimits.SupplyCurrentLimitEnable = true;
      spindexerMotor.getConfigurator().apply(cfg);
  }

  public void setVelocity(double velocity) {
    spindexerMotor.setControl(
      request.withVelocity(velocity));


  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
