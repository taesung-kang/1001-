
public class CarMain {

	public static void main(String[] args) {
		Car car = new Car();
		car.CarName = "람보르기니";
		//car.carColor = "노랑색";
		car.speedUp(80);
		car.speedDown(15);
		System.out.println(car.CarName + "의 색상은 " + car.CarColor + "이고, \n자동차의 속도는 " + car.velocity);
		
		Car truck = new Car("파랑");
		
		System.out.println(truck.CarName + "의 색상은 " + truck.CarColor + "이고, \n자동차의 속도는 " + truck.velocity);
		
		Car bus = new Car("초록", "마을버스"); 
		System.out.println(bus.CarName + "의 색상은 " + bus.CarColor + "이고, \n자동차의 속도는 " + bus.velocity);
	}

}
