package com.krakedev.artesanal.testNegocio;

import com.krakedev.artesanal.Maquina;
import com.krakedev.artesanal.Negocio;

public class TestNegocio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Maquina mNueva = new Maquina("Pilsener", "Cerveza Fría", 0.02,8000, "");
		Negocio negocio1 = new Negocio("Mi negocio",mNueva);
		
		System.out.println("Nombre: " + negocio1.getNombre());
		System.out.println("Maquina: " + negocio1.getMaquinaA());
		
		Maquina maquina1 = negocio1.getMaquinaA();
		double capacidad = maquina1.getCapacidadMaxima();
		
	}

}
