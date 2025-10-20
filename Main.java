public class Main {
	public static void main(String[] args) {
		Car[] cars = {
			new Car(1, "Toyota", "Camry", 2020, "Black", 25000, "AA111AA"),
			new Car(2, "Honda", "Civic", 2019, "Grey", 22000, "BB222BB"),
			new Car(3, "Kia", "Rio", 2021, "White", 20000, "CC333CC")
		};
		Car[] toyotaCars = getCarByBrend(cars, "Toyota");
		System.out.println("F1OUND Toyota: ") + toyotaCars.length);	
	}
	public static Car[] getCarByBrend(Car[] cars, String brend) {
		int count = o;
		for (Car car : cars) {
			if (car.getBrand().equalsIgnoreCase(brend)) {
				count++;
			}
		}
		Car[] result = new Car[count];
		int index = 0;
		for (Car car : cars) {
			if (car.getBrend().equalsIgnoreCase(brend)) {
				result[index++] = car;
			}
		}
		return result;
	}
}
