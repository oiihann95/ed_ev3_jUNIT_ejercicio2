package org.cuatrovientos.ed;
import java.util.Random;
public class GeneradorIp {
	Random rnd = new Random();
	public int generarNumero(int min, int max) {
		
		int numero = rnd.nextInt(max - min + 1) + min;
		
		return numero;
	}
	
	public String generarIp() {
		String ip = "";
		for(int i = 0; i<4; i++) {
			int numero = generarNumero(0,255);
			ip += numero;
			if(i<3) {
				ip += ".";
			}
		}
		return ip;
	}
}
