package car;

public class Tire {
	private double psi;


	public Tire(double psi) {
	this.psi = psi;
	}


	public double getPsi() {
	return psi;
	}


	public void setPsi(double psi) {
	this.psi = psi;
	}


	public boolean hasMinimumPressure() {
	return psi >= 32.0;
	}


	@Override
	public String toString() {
	return String.format("Tire(%.1f psi)", psi);
	}
}
