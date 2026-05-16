package modelo.leituras;

import modelo.LeituraMedia;

public class Temperatura extends LeituraMedia {
	private float DHT11temp;
	private float BMP180temp;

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
}