package frc.robot;

import com.ctre.phoenix6.CANBus;

import choreo.auto.AutoFactory;
import edu.wpi.first.wpilibj.RobotBase;


public class RobotConstants {

	private static boolean simExtensionSelected() {
    	String ext = System.getenv("HALSIM_EXTENSIONS");
    	return ext != null && !ext.isBlank();
	}

	public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : (simExtensionSelected() ? Mode.SIM : Mode.REPLAY);

	public static enum Mode {
		REAL,
		SIM,
		REPLAY
	}

	static {
		RobotConstants.isRedAlliance = false;
	}

	public static boolean isRedAlliance;
	public static AutoFactory mAutoFactory;
	public static CANBus superstructureBus = new CANBus("superstructure");
}