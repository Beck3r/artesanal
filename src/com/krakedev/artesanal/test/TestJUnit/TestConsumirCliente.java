package com.krakedev.artesanal.test.TestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Cliente;
import com.krakedev.artesanal.Maquina;
import com.krakedev.artesanal.Negocio;

public class TestConsumirCliente {
	@Test
	public void probarConsumi() {
		
		
		Maquina maq = new Maquina("Pilsener","Rubia", 0.002, 8000.0,"1");
		
		Negocio b1 = new Negocio("Bar de Moe", maq);
		
		Cliente cli = new Cliente("Andres", "0123456789");
		
		b1.cargarMaquina();
		
		b1.consumirCervezaMaquinaA(cli, 100);
		
		assertEquals(7700, maq.getCapacidadActual(),0.001);
		assertEquals(0.2, cli.getTotalConsumido(),0.001);
		
		b1.consumirCervezaMaquinaA(cli, 200);
		
		assertEquals(7500, maq.getCapacidadActual(),0.001);
		assertEquals(0.6, cli.getTotalConsumido(),0.001);
	}
}
