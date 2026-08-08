package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

@Logged(name = "HopperFloor")
public class HopperFloorSubsystem extends SubsystemBase {
  private static final int CAN_ID = 17;
  private static final double GEAR_RATIO = 15.0;
  private static final double TOGGLE_VOLTAGE = 4.0;

  private final TalonFX motor = new TalonFX(CAN_ID);
  private boolean spinning = false;

  public HopperFloorSubsystem() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.Feedback.SensorToMechanismRatio = GEAR_RATIO;
    motor.getConfigurator().apply(config);
  }

  public void toggleSpin() {
    spinning = !spinning;
    motor.setVoltage(spinning ? TOGGLE_VOLTAGE : 0.0);
  }

  @Logged(name = "Spinning")
  public boolean isSpinning() {
    return spinning;
  }

  @Logged(name = "Voltage")
  public double getVoltage() {
    return motor.getMotorVoltage().getValueAsDouble();
  }
}