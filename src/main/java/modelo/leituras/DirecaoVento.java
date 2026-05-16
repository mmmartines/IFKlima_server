package modelo.leituras;

import modelo.LeituraMedia;

public class DirecaoVento extends LeituraMedia {
	private String direcaoVento;
	private int qtd;

	public String getDirecaoVento() {
		return direcaoVento;
	}

	public void setDirecaoVento(String direcaoVento) {
		this.direcaoVento = direcaoVento;
	}

	public int getQtd() {
		return qtd;
	}

	public void setQtd(int qtd) {
		this.qtd = qtd;
	}
}