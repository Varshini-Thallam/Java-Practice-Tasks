// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Trigger;
import org.wpilib.math.controller.ArmFeedforward;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;

import virst.robot.constants.RobotConstants;
import yams.commands3.config.SmartMotorControllerConfig;
import yams.core.motorcontrollers.enums.ControlMode;

/** An example class demonstrating basic use of mechanisms and commands. */
public class PivotMechanism implements Mechanism {

  private final TalonFX pivotMotor = new TalonFX(RobotConstants.pivotMotorID, new CANBus("rio"));

  private final SmartMotorControllerConfig smcConfig = new SmartMotorControllerConfig(this)
  .withControlMode(ControlMode.CLOSED_LOOP)
  .withClosedLoopController(50,0,0)
  .withSimClosedLoopController(50,0,0)
  .withFeedforward(new ArmFeedforward(0,0,0))
  .withSimFeedforward(new ArmFeedforward(0,0,0));
  .withTrapezoidalProfile(DegreesPerSecond.of(90), DegreesPerSecondPerSecond.of(45 ));
  .withGearing(new MechanismGearing(12));
  .withMotorInverted(false)
  .withZeroPower(MotorMode.BRAKE)
  .withStatorCurrentLimit(Amps.of(40));
  .withStartingPositiong(Degrees.of(-5))
  .withSoftLimits(Degrees.of(0),Degrees.of(90))
  .withTelemetry("PivotMotor", TelemetryVerbosity.HIGH);

  private SmartMotorController pivotSmartMotorController = new TalonFXWrapper(pivotMotor, DCMotor.getKrakenX60(1),
    pivotSmcConfig);

  private finalPivotConfig pivotConfig = new PivotConfig()
  .withHardLimits(Degrees.of(-30), Degrees.of(40))
  .withTelemetry("Pivot", TelemetryVerbosity.HIGH);

  private final Pivot pivot = new Pivot(pivotConfig, pivotSmartMotorController);

  public void periodic() {
    pivot.updateTelemtry();
  }

  public void simulationPeriodic(){
    pivot.simIterate();
  }

  public Command setAngle(Angle angle){
    return pivot.setAngle(angle);
  }

  public Command moveTo(Angle angle, Angle tolerance){
    return pivot.runTo(angle, tolerance);
  }

  public Command set(double dutycycle){
    return arm.set(dutycycle);
  }

  public void setPivotVolate(double voltage){
    pivotMotor.setVoltage(voltage);
  }

  public Command holdPivot(Angle angle){
    return run(coroutine -> coroutine.await(pivot.setAngle(angle)))
    .withPriority(Command.LOWEST_PRIORITY)
    .named("Pivot Hold");
  }
  




}
  /**
   * An example command that requires this mechanism. Only one command that requires this mechanism
   * may run at a time - if a command is already running, this command will interrupt it.
   *
   * <p>This example runs indefinitely and prints a message every time it executes.
   *
   * @return An example command.
   */
  // public Command exampleCommand() {
  //   return run(coroutine -> {
  //         int runCount = 0;
  //         while (true) {
  //           runCount++;
  //           System.out.println("Example command run #" + runCount);
  //           coroutine.yield();
  //         }
  //       })
  //       .named("Example Command");
  // }

