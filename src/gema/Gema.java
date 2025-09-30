package gema;

public class Gema {
	int poderMistico;

	public Gema(int poderMistico) {
		this.poderMistico = poderMistico;
	}

	public int getPoderMistico() {
		return poderMistico;
	}

	@Override
	public String toString() {
		return poderMistico + "";
	}

	public static int getCantDeGemasQueLleganAlPoderObjetivo(Gema[] vec, int poderObjetivo) {
		if (vec == null || vec.length == 0)
			throw new IllegalArgumentException();
		int combinacionesPosiblesConPoderObjetivo = 0;

		for (int i = 0; i < vec.length - 1; i++) {
			Gema gemaAComparar = vec[i];
			for (int j = i + 1; j < vec.length; j++) {
				Gema gemaCursor = vec[j];
				if (gemaAComparar.poderMistico + gemaCursor.poderMistico == poderObjetivo)
					combinacionesPosiblesConPoderObjetivo++;
			}
		}

		return combinacionesPosiblesConPoderObjetivo;
	}
}
