package coderarmy2;
///abstraction

public class abstractioncar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car = new FuelCarA();
		car.start();
		car.accelerate();
		car.brake();

	}

}

abstract class Car {

	void start() {
		System.out.println("Car started");
	}

	abstract void accelerate();

	abstract void brake();

}

class FuelCarA extends Car {
	public	void accelerate() {
		System.out.println("Fuel carA is accelarate");
	}

	public	void brake() {
		System.out.println("Fuel carA is stopped");
	}
	

}

class ElectriccarA extends Car {

	public void accelerate() {
		System.out.println("electric car is accelarate");
	}

	public void brake() {
		System.out.println("electric car is stopeed");
	}
}
