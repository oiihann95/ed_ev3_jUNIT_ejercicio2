package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;


class GeneradorIpTest {
	GeneradorIp generador = new GeneradorIp();
	
	@RepeatedTest(1000)
	void testGenerarNumero() {
		int numero = generador.generarNumero(0, 254);
		assertTrue(numero >= 0 && numero<= 254);
	}
	@Test
	void testGeneraIp() {
		String ip = generador.generarIp();
		
		assertFalse(ip.startsWith("0"));
	    assertFalse(ip.endsWith(".0"));
	}

}
