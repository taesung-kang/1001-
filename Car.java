/*
 * 현실속의 객체를 분석 -> 객체(클래스) : 속성(맴버필드), 기능(메소드) 
 * 
 * 객체와 객체는 메소드를 통해 상호작용
 * 
 * 자동차 객체분석
 * -속성 : 이름, 색상, 속도...
 * - 행위 : 전, 후, 좌, 우, 가, 감, 정, ....
 * 
 * class 클래스 {
 * 	맴버월드
 * 	메소드
 * 	생성자
 * }
 * 
 * - 생성자 :
 * 	1. 클래스로부터 new 연산자로 객체를 생성할때 호출되어 객체의 초기화를 담당하는 메소드
 *  2. 클래스의 이름과 동일한 메소드로 다른 메소드와 달리 반환 타입이 없다
 *  3. 객체초기화 : 필드를 초기화하거나 메소드를 호출해서 객체를 사용할 준비를 한다
 * 4. 클래스내의 생성자를 생략할 경우 내부적으로 디폴트 생성자를 자동 생성한다.
 */
public class Car {

	String CarName;
	String CarColor;
	int velocity;
	
	public Car() { // 생성자 : 클래스명과 동일하고 리턴타입이 없다
		CarColor = "흰색";
		velocity = 50;
	}
	
	// 오버로딩 : 동일 클래스내의 같은 이름으로 여려개의 메소드나 생성자가 여러개 정의 되어 있는 것
	// 오버로딩 구분 : 메소드의 파라미터의 갯수와 데이터 타입으로 구분
	public Car(String color) {
		CarColor = color;
		CarName = "포터";
		velocity = 80;
	}
	
	
	public Car(String color, String name) {
		CarColor = color;
		CarName = 
	}
	public void speedUp(int speed) {
		velocity += speed;
	}
	
	public void speedDown(int speed) {
		if (velocity <= 0) {
			stop();
		} else {
			velocity -= speed;
		}
	}
	
	public void stop() {
		velocity = 0;
	}
}
