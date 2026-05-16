package modelo.leituras;

import modelo.LeituraMedia;

public class Pressao extends LeituraMedia{
	private float pressaoAbsoluta;
	private float pressaoRelativa;

	public float getPressaoAbsoluta() {
		return pressaoAbsoluta;
	}

	public void setPressaoAbsoluta(float pressaoAbsoluta) {
		this.pressaoAbsoluta = pressaoAbsoluta;
	}

	public float getPressaoRelativa() {
		return pressaoRelativa;
	}

	public void setPressaoRelativa(float pressaoRelativa) {
		this.pressaoRelativa = pressaoRelativa;
	}
}
