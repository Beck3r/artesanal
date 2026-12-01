package com.krakedev.artesanal.test.TestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Cliente;
import com.krakedev.artesanal.Negocio;

public class TestAsignarCodigoCliente {
	
	
	@Test
	public void asignarCodigo() {
		
		Negocio barDeMoe = new Negocio();
		Cliente Mario = new Cliente("Mario","0987654321");
		Cliente Andres = new Cliente("Andres","1234567890");
		
		
		barDeMoe.asignarCodigoCliente(Mario);
		barDeMoe.asignarCodigoCliente(Andres);
		
		
		assertEquals(100, Mario.getCodigo());
		assertEquals(101, Andres.getCodigo());
		
	}
}
