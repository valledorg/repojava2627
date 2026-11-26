package ut4Poo.game;

import pio.daw.catalog.game.*;
import pio.daw.catalog.game.GameUtil.GameOptions;

public class Juego {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 0-empate, 1-gana judagor 1, 2- gana jug2
		System.out.println("Empieza el juego...");

		try {
			System.out.println("Gana jugador: " + GameUtil.rockPaperScissors(GameOptions.scissors, GameOptions.paper));
		} catch (GameException e) {
			e.printStackTrace();
		}
	}

}
