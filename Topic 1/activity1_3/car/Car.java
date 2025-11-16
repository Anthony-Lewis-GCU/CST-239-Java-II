package car;

import java.util.ArrayList;
import java.util.List;

public class Car {
	protected Engine engine;
	protected List<Tire> tires;
	protected int speed = 0; // current speed in mph

	public Car() {
		this.engine = new Engine();
		this.tires = new ArrayList<>();
		
		// initialize with 4 tires defaulting to 32 psi
		for (int i = 0; i < 4; i++) {
			tires.add(new Tire(32.0));
		}
	}

	// Allow injecting tires and engine (useful for testing)
	public Car(Engine engine, List<Tire> tires) {
		if (tires == null || tires.size() != 4) {
			throw new IllegalArgumentException("A car must have exactly 4 tires");
		}
		this.engine = engine == null ? new Engine() : engine;
		this.tires = new ArrayList<>(tires);
	}

	public List<Tire> getTires() {
		return tires;
	}

	public Engine getEngine() {
		return engine;
	}

	/**
	 * Checks all tires have at least 32 psi
	 */
	public boolean tiresHaveMinimumPressure() {
		for (Tire tire : tires) {
			if (!tire.hasMinimumPressure())
				return false;
		}
		
		return true;
	}

	/**
	 * Start the car: checks tire pressure, starts the engine.
	 */
	public void start() {
		if (engine.isRunning()) {
			System.out.println("Car: engine already running");
			return;
		}
		
		if (!tiresHaveMinimumPressure()) {
			System.out.println("Car: cannot start - one or more tires below 32 psi");
			return;
		}
		engine.start();
		System.out.println("Car: started");
	}

	/**
	 * Drive the car at a given speed (1..60 mph). Engine must be running.
	 */
	public void drive(int mph) {
		if (!engine.isRunning()) {
			System.out.println("Car: cannot drive - engine is not running");
			return;
		}
		if (mph < 1 || mph > 60) {
			System.out.println("Car: speed must be between 1 and 60 mph (requested: " + mph + ")");
			return;
		}
		speed = mph;
		System.out.println("Car: driving at " + speed + " mph");
	}

	/**
	 * Stop the car: set speed to 0 and stop engine.
	 */
	public void stop() {
		if (speed > 0) {
			System.out.println("Car: slowing down from " + speed + " to 0 mph");
			speed = 0;
		}
		if (engine.isRunning()) {
			engine.stop();
		}
		System.out.println("Car: stopped");
	}

	/**
	 * Restart the car: stop then start again (respects tire pressure checks).
	 */
	public void restart() {
		System.out.println("Car: restarting...");
		stop();
		start();
	}

	@Override
	public String toString() {
		return String.format("Car[running=%s,speed=%d,tires=%s]", engine.isRunning(), speed, tires);
	}
}
