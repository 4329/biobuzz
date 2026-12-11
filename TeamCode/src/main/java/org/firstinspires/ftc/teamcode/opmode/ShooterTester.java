package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.command.ShooterCommand;
import org.firstinspires.ftc.teamcode.subsystem.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.util.Alliance;

@Utility(name = "ST teste")
public class ShooterTester extends OpModeBase {
  private GamepadEx operator;
  private ShooterSubsystem shooterSubsystem;


  @Override
  public void setupOpMode() {
    shooterSubsystem = new ShooterSubsystem(hardwareMap, telemetry);

    operator = new GamepadEx(gamepad2);
    operator.getGamepadButton(GamepadKeys.Button.A).whileHeld(new ShooterCommand(shooterSubsystem));

    register(shooterSubsystem);
  }

  @Override
  public Alliance getAlliance() {
    return Alliance.RED;
  }
}
