package app;


import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement
public class Sensores {
	@XmlElement
	private float a;
	@XmlElement
	private float b;
	@XmlElement
	private float c;
	@XmlElement
	private float d;
	@XmlElement
	private String e;
	@XmlElement
	private float f;
	@XmlElement
	private float g;
	@XmlElement
	private float h;
	@XmlElement
	private float i;
	@XmlElement
	private float j;
	@XmlElement
	private String k;
	
	public Sensores() {}
	
	public Sensores(float _dht11temp, float _lm35, float _bmp180temp, float _velocidadeVento, 
			String _direcaoVento, float _pressaoA, float _pressaoR, float _umidade,
			float _volumeChuva,float _pontoOrvalho, String _nome){
		this.a = _dht11temp; //Temperatura externa 1
		this.b = _lm35; //Temperatura interna
		this.c = _bmp180temp; //Temperatura externa 2
		this.d = _velocidadeVento;
		this.e = _direcaoVento;
		this.f = _pressaoA;
		this.g = _pressaoR;
		this.h = _umidade;
		this.i = _volumeChuva;
		this.j = _pontoOrvalho;
		this.k = _nome;
	}


	public float getDHT11temp() {
		return a;
	}


	public void setDHT11temp(float dHT11temp) {
		a = dHT11temp;
	}


	public float getLM35() {
		return b;
	}


	public void setLM35(float lM35) {
		b = lM35;
	}


	public float getBMP180temp() {
		return c;
	}


	public void setBMP180temp(float bMP180temp) {
		c = bMP180temp;
	}


	public float getVelocidadeVento() {
		return d;
	}


	public void setVelocidadeVento(float velocidadeVento) {
		this.d = velocidadeVento;
	}


	public String getDirecaoVento() {
		return e;
	}


	public void setDirecaoVento(String direcaoVento) {
		this.e = direcaoVento;
	}


	public float getPressaoAbsoluta() {
		return f;
	}


	public void setPressaoAbsoluta(float pressaoAbsoluta) {
		this.f = pressaoAbsoluta;
	}


	public float getPressaoRelativa() {
		return g;
	}


	public void setPressaoRelativa(float pressaoRelativa) {
		this.g = pressaoRelativa;
	}


	public float getPontoOrvalho() {
		return h;
	}


	public void setPontoOrvalho(float pontoOrvalho) {
		this.h = pontoOrvalho;
	}


	public float getVolumeChuva() {
		return i;
	}


	public void setVolumeChuva(float volumeChuva) {
		this.i = volumeChuva;
	}


	public float getUmidade() {
		return j;
	}


	public void setUmidade(float umidade) {
		this.j = umidade;
	}


	public String getNome(){
		return k;
	}
	
	public void setNome(String nome){
		this.k = nome;
	}


	@Override
	public String toString() {
		return "Sensores [DHT11temp=" + a + ", LM35=" + b + ", BMP180temp=" + c
				+ ", velocidadeVento=" + d + ", direcaoVento=" + e + ", pressaoAbsoluta="
				+ f + ", pressaoRelativa=" + g + ", altitude=" + h + ", volumeChuva="
				+ i + ", umidade=" + j + ", pontoOrvalho=" + k + "]";
	}
}


