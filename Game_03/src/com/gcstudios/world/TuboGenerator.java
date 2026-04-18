package com.gcstudios.world;

import com.gcstudios.entities.Entity;
import com.gcstudios.entities.Tubo;
import com.gcstudios.main.Game;

public class TuboGenerator {
	
	public int time = 0;
	public int targetTime = 60;
	
	public void tick() {
		time ++; 
		if(time == targetTime) {
			//Criamos um tubo novo e resetamos nosso contador 
			time = 0;
			int altura1 = Entity.rand.nextInt((50-30)+30);
			Tubo tubo1 = new Tubo(Game.WIDTH, 0,20,altura1,1, Game.spritesheet.getSprite(32, 0, 16, 16)); 
			
			Game.entities.add(tubo1);
			
			int altura2 = Entity.rand.nextInt((50-30)+30);
			Tubo tubo2 = new Tubo(Game.WIDTH, Game.HEIGHT-altura2,20,altura2,1, Game.spritesheet.getSprite(16, 0, 16, 16)); 
			
			Game.entities.add(tubo2);
		}
	}
	
}
