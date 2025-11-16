package car;

public class Engine {
	private boolean running = false;


	public boolean isRunning() {
		return running;
	}


	void start() {
		running = true;
		System.out.println("Engine: started");
	}


	void stop() {
		running = false;
		System.out.println("Engine: stopped");
	}
}
