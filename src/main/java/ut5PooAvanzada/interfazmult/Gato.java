package ut5PooAvanzada.interfazmult;

public class Gato implements NoiseMaker, FoodEater {

	@Override
	public void eat(String comida) {
		System.out.println("Vamos a comer" + comida);
	}

	@Override
	public String makeNoise() {
		// TODO Auto-generated method stub
		return "miau que hambre";
	}
	
	

}
