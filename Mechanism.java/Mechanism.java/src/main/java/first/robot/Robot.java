// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import java.util.ArrayList;
import java.util.List;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.framework.OpModeRobot;
import first.robot.constants.DriverConstants;
import first.robot.mechanisms.PivotMechanism;

import first.robot.constants.DriverConstants;
import first.robot.mechanisms.PivotMechanisms;

public class Robot extends OpModeRobot {
  final PivotMechanism pivotMechanism = new PivotMechanism();
  final CommandGamepad driverController =
      new CommandGamepad(DriverConstants.DRIVER_CONTROLLER_PORT);

  private final Scheduler scheduler = Scheduler.getDefault();

  private final List<Notifier> simulationNotifiers = new ArrayList<>();





  public Robot() {
    pivotMechanism.setDefaultCommand(pivotMechanism.holdPivot(Degrees.of(0)));
  }

  @Override
  public void robotPeriodic() {
    pivotMechanism.periodic();
    scheduler.run();
    Telemetry.log("Scheduler", scheduler, Scheduler.proto);
  }

  @Override
  public void simulationInit(){
    startSimulation("Pivot", pivotMechanism::simulationPeriodic);
  }

  private void startSimulation(String name, Runnable simulationPeriodic) {
    Notifier simulationNotifier = new Notifier(simulationPeriodic);
    simulationNotifer.setName(name + "Simulation Notifier");
    simulationNotifier.startPeriodic(getPeriod());
    simulationNotifiers.add(simulationNotifier);
  
  }
}
