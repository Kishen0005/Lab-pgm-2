package Car;

public class Showroom {

	public static void main(String[] args) {
		Car c1=new Car("Range Rover","velar",30000,13);
		Car c2=new Car("Ferrari","viva roma",50000,11.5);
		Car c3=new Car("Rolls royce","cullinan",90000,16);
		c1.displayDetails();
		c2.displayDetails();
		c3.displayDetails();
		c1.setOwnerName("Stewie Griffin");
		c1.UpdatePrice(35000);
		System.out.println("After Updates");
		c1.displayDetails();
		Car.showShowroomName();
		Car.showTotalCars();

	}

}
