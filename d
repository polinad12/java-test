commit 9656287031f7474937d6e70aaec3d6be50d1415f
Author: DmitrievaPolina <dpolina373@gmail.com>
Date:   Mon Oct 20 22:43:13 2025 +0000

    ADDED A METHOD getCarByBrend TO SEARCH FOR CARS BY BRAND

diff --git a/Main.java b/Main.java
index c6d054e..3112e1e 100644
--- a/Main.java
+++ b/Main.java
@@ -1,5 +1,27 @@
 public class Main {
 	public static void main(String[] args) {
-		
+		Car[] cars = {
+			new Car(1, "Toyota", "Camry", 2020, "Black", 25000, "AA111AA"),
+			new Car(2, "Honda", "Civic", 2019, "Grey", 22000, "BB222BB"),
+			new Car(3, "Kia", "Rio", 2021, "White", 20000, "CC333CC")
+		};
+		Car[] toyotaCars = getCarByBrend(cars, "Toyota");
+		System.out.println("F1OUND Toyota: ") + toyotaCars.length);	
+	}
+	public static Car[] getCarByBrend(Car[] cars, String brend) {
+		int count = o;
+		for (Car car : cars) {
+			if (car.getBrand().equalsIgnoreCase(brend)) {
+				count++;
+			}
+		}
+		Car[] result = new Car[count];
+		int index = 0;
+		for (Car car : cars) {
+			if (car.getBrend().equalsIgnoreCase(brend)) {
+				result[index++] = car;
+			}
+		}
+		return result;
 	}
 }

commit d87e5a0961fe9b62b3c3664cf1571eaaef691f7a
Author: DmitrievaPolina <dpolina373@gmail.com>
Date:   Mon Oct 20 22:24:53 2025 +0000

    ADDED A CLASS CAR

diff --git a/Car.java b/Car.java
new file mode 100644
index 0000000..417311c
--- /dev/null
+++ b/Car.java
@@ -0,0 +1,32 @@
+public class Car {
+	private int id;
+	private String brand;
+	private String model;
+	private int year;
+	private String color;
+	private double price
+	private String registrationNum;
+	public Car(int id, String brand, String model, int year, String color, double price, String registrarionNum) {
+		this.id = id;
+		this.brand = brand;
+		this.model = model;
+		this.year = year;
+		this.color = color;
+		this.price = price;
+		this.registrationNum = registrationNum;
+	}
+	public int getId() { return id; }
+	public String getBrand() { return brand; }
+	public String getModel() { return model; }
+	public int getYear() { return year; }
+	public String getColor() { return color; }
+	public double getPrice() { return price; }
+	public String getRegistrationNum() { return registrationNum; }
+	public void setId(int id) {this.id = id; }
+	public void setBrand(String brand) { this.brand = brand; }
+	public void setModel(String model) { this.model = model; }
+	public void setYear(int year) { this.year = year; }
+	public void setColor(String color) { this.color = color; }
+	public void setPrice(double price) { this.price; }
+	public void setRegistrationNum(String registrationNum) { this.registrationNum = registrationNum; }
+}

commit 64cc0b9fc3e3d90451e66320f9628aaa5e2bd3df
Author: Live session user <ubuntu@ubuntu.(none)>
Date:   Mon Oct 20 21:15:38 2025 +0000

    INITIAL COMMIT

diff --git a/.gitignore b/.gitignore
new file mode 100644
index 0000000..6b468b6
--- /dev/null
+++ b/.gitignore
@@ -0,0 +1 @@
+*.class
diff --git a/Main.java b/Main.java
new file mode 100644
index 0000000..c6d054e
--- /dev/null
+++ b/Main.java
@@ -0,0 +1,5 @@
+public class Main {
+	public static void main(String[] args) {
+		
+	}
+}
