package game;

import java.util.Random;

public class Subclass extends Game {
	
	public Subclass(String name) {
	   super(name,
			 getRandomValue(),
			 getRandomValue(),
			 getRandomValue(),
			 getRandomValue(),
			 getRandomValue()
			 );
	}

	private static int getRandomValue() {
		Random rand = new Random();
		return rand.nextInt(1000);
	}
}
