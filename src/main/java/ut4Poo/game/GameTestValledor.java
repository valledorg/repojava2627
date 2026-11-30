package ut4Poo.game;

import java.util.Random;

import pio.daw.catalog.game.GameException;
import pio.daw.catalog.game.GameUtil;
import pio.daw.catalog.game.GameUtil.GameOptions;

public class GameTestValledor {

	public static void main(String[] args) {
		Random random = new Random();

		for (int i = 1; i <= 10; i++) {
			// 0 = piedra, 1 = papel, 2 = tijeras
			int num1 = random.nextInt(3);
			int num2 = random.nextInt(3);

			GameOptions jugador1 = convertir(num1);
			GameOptions jugador2 = convertir(num2);

			System.out.println("Partida " + i);
			System.out.println("Jugador 1: " + jugador1 + " | Jugador 2: " + jugador2);

			try {
				int resultado = GameUtil.rockPaperScissors(jugador1, jugador2);

				if (resultado == 0) {
					System.out.println("Resultado: Empate");
				} else {
					System.out.println("Resultado: Gana el jugador " + resultado);
				}
			} catch (GameException e) {
				e.printStackTrace();
			}

			System.out.println("-----------------------------");
		}
	}

	private static GameOptions convertir(int numero) {
		switch (numero) {
		case 0:
			return GameOptions.rock;
		case 1:
			return GameOptions.paper;
		default:
			return GameOptions.scissors;
		}
	}
}
