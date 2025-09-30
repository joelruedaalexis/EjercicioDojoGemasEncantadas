package main;

import java.util.Arrays;

import gema.Gema;

public class Main {

	public static void main(String[] args) {
		Gema[] vec = { new Gema(1), new Gema(3), new Gema(4), new Gema(6), new Gema(8), new Gema(9), new Gema(2) };
		int poderObjetivo;

		poderObjetivo = 10;
		System.out.println("Entrada: " + Arrays.toString(vec));
		System.out.println("Salida: " + Gema.getCantDeGemasQueLleganAlPoderObjetivo(vec, poderObjetivo));
	}

}
