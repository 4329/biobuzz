package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.command.RampDoorCloseCommand;
import org.firstinspires.ftc.teamcode.command.RampDoorOpenCommand;
import org.firstinspires.ftc.teamcode.subsystem.RampDoorSubsystem;
import org.firstinspires.ftc.teamcode.util.Alliance;

@Utility(name = "Rd teste")
public class RampDoorTest extends OpModeBase {
  private GamepadEx operator;
  private RampDoorSubsystem rampDoorSubsystem;
  private RampDoorOpenCommand rampDoorOpenCommand;
  private RampDoorCloseCommand rampDoorClosedCommand;

  @Override
  public void setupOpMode() {
    rampDoorSubsystem = new RampDoorSubsystem(hardwareMap, telemetry);
    rampDoorOpenCommand = new RampDoorOpenCommand(rampDoorSubsystem, telemetry);
    rampDoorClosedCommand = new RampDoorCloseCommand(rampDoorSubsystem, telemetry);

    operator = new GamepadEx(gamepad2);
    operator.getGamepadButton(GamepadKeys.Button.A).whenPressed(rampDoorOpenCommand);
    operator.getGamepadButton(GamepadKeys.Button.B).whenPressed(rampDoorClosedCommand);
  }

  @Override
  public Alliance getAlliance() {
    return Alliance.RED;
  }
}
