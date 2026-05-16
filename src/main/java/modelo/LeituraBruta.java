package modelo;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class LeituraBruta {
	private int id;
	private float DHT11temp;
	private float BMP180temp;
	private float velocidadeVento;
	private String direcaoVento;
	private float pressaoAbsoluta;
	private float pressaoRelativa;
	private float volumeChuva;
	private float umidade;
	private float pontoOrvalho;
	private GregorianCalendar dataHora;
	private Estacao estacao;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public float getDHT11temp() {
		return DHT11temp;
	}

	public void setDHT11temp(float dHT11temp) {
		DHT11temp = dHT11temp;
	}

	public float getBMP180temp() {
		return BMP180temp;
	}

	public void setBMP180temp(float bMP180temp) {
		BMP180temp = bMP180temp;
	}

	public float getVelocidadeVento() {
		return velocidadeVento;
	}

	public void setVelocidadeVento(float velocidadeVento) {
		this.velocidadeVento = velocidadeVento;
	}

	public String getDirecaoVento() {
		return direcaoVento;
	}

	public void setDirecaoVento(String direcaoVento) {
		this.direcaoVento = direcaoVento;
	}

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

	public float getVolumeChuva() {
		return volumeChuva;
	}

	public void setVolumeChuva(float volumeChuva) {
		this.volumeChuva = volumeChuva;
	}

	public float getUmidade() {
		return umidade;
	}

	public void setUmidade(float umidade) {
		this.umidade = umidade;
	}

	public float getPontoOrvalho() {
		return pontoOrvalho;
	}

	public void setPontoOrvalho(float pontoOrvalho) {
		this.pontoOrvalho = pontoOrvalho;
	}

	public GregorianCalendar getDataHora() {
		return dataHora;
	}

	public String getDataString() {
		String dia = String.valueOf(dataHora.get(Calendar.DAY_OF_MONTH));
		String mes = String.valueOf(dataHora.get(Calendar.MONTH) + 1);
		String ano = String.valueOf(dataHora.get(Calendar.YEAR));
		return dia + "/" + mes + "/" + ano;
	}

	public String getHora() {
		String hora = String.valueOf(dataHora.get(Calendar.HOUR_OF_DAY));
		String minuto = String.valueOf(dataHora.get(Calendar.MINUTE));
		String segundo = String.valueOf(dataHora.get(Calendar.SECOND));
		return (hora + ":" + minuto + ":" + segundo);
	}

	public void setDataHora(GregorianCalendar dataHora) {
		this.dataHora = dataHora;
	}

	public Estacao getEstacao() {
		return estacao;
	}

	public void setEstacao(Estacao estacao) {
		this.estacao = estacao;
	}
}