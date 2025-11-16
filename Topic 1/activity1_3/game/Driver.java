package game;

import racecars.RaceCar;

public class Driver {

	public static void main(String[] args) {
		System.out.println("=== RaceCar Demo ===");


		RaceCar racecar = new RaceCar("Falcon-X", "Anthony");
		System.out.println(racecar);


		System.out.println("\n-- Attempt to start with default tires (32 psi) --");
		racecar.start();


		System.out.println("\n-- Drive at 45 mph --");
		racecar.drive(45);


		System.out.println("\n-- Stop the car --");
		racecar.stop();


		System.out.println("\n-- Reduce one tire below 32 psi and attempt start --");
		// lower one tire's pressure
		racecar.getTires().get(0).setPsi(30.0);
		racecar.start();


		System.out.println("\n-- Inflate that tire to 35 and restart --");
		racecar.getTires().get(0).setPsi(35.0);
		racecar.restart();
		racecar.drive(60);


		System.out.println("\n-- Attempt to drive at invalid speed (100) --");
		racecar.drive(100);


		System.out.println("\n-- Final stop --");
		racecar.stop();


		System.out.println("\nFinal state: " + racecar);
	}

}
