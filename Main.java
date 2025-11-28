public class Main {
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
				result[index] = car;
				index++;
			}
		}
		return result;
	}
	public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
		int currentYear = java.time.Year.now().getValue();
		int count = 0;
		for (Car car : cars) {
			int yearsOperational = currentYear - car.getYear();
			if (car.getBrand().equalsIgnoreCase(brend) && yearsOperational > years) {
				count++;
			}
		}
		Car[] result = new Car[count];
		int index = 0;
		for (Car car : cars) {
			int yearOperational = currentYear - car.getYear();
			if(car.getBrand().equalsIgnoreCase(brend) && yearsOperational > years) {
				result[index] = car;
				index++;
			}
		}
		return result;
	}
	public static void main(String[] args) {
		Car[] cars = {
			new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "AA123AA"),
			new Car(2, "Honda", "Civic", 2019, "White", 22000.0, "BB456BB"),
			new Car(3, "Toyota", "Corolla", 2021, "Red", 20000.0, "CC789CC"),
			new Car(4, "BMW", "X5", 2018, "Blue", 45000.0, "DD012DD"),
			new Car(5, "Toyota", "RAV4", 2022, "Grey", 30000.0, "EE345EE"),
			new Car(6, "Toyota", "Prius", 2015, "Green", 18000.0, "FF678FF")
		};
		System.out.println("=== Test method getCarByBrend ===");
		System.out.println("Toyota:");
		Car[] toyotaCars = getCarByBrend(cars, "Toyota");
		for (Car car : toyotaCars) {
			System.out.println(car);
		}
		System.out.println("\nFord:");
		Car[] fordCars = getCarByBrend(cars, "Ford");
		for (Car car : fordCars ) {
			System.out.println(car);
		}
		System.out.println("Fount Ford: " + fordCars.length);
		System.out.println("\n=== Test method getCarByBrendAndYearOperational ===");
		System.out.println("Toyota older 3 :");
		Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 3);
		for (Car car : oldToyotaCars) {
			int currentYear = java.time.Year.now().getValue();
			int age = currentYear - car.getYear();
			System.out.println(car + " (age: " + age + " years)");
		}
		System.out.println("\nToyota over 5 yers:");
		Car[] veryOldToyotaCars = getCarsByBrendAndYearOperational(cars, "Toyota", 5);
		for (Car car : veryOldToyotaCars) {
			int currentYear = java.time.Year.now().getValue();
			int age = currentYear - car.getYear();
			System.out.println(car + " (age: " + age + " years)");
		}
	}
}
