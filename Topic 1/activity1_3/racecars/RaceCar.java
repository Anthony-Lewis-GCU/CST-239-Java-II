package racecars;

import car.Car;
import car.Engine;
import car.Tire;


import java.util.List;

public class RaceCar extends Car {
	private String driverName;
	private String model;


	public RaceCar(String model, String driverName) {
		super();
		this.model = model;
		this.driverName = driverName;
	}


	public RaceCar(String model, String driverName, Engine engine, List<Tire> tires) {
		super(engine, tires);
		this.model = model;
		this.driverName = driverName;
	}


	public String getDriverName() {
		return driverName;
	}


	public String getModel() {
		return model;
	}


	@Override
	public String toString() {
		return String.format("RaceCar[model=%s,driver=%s,running=%s,speed=%d]",
							  model, driverName, engine.isRunning(), speed);
	}
}
