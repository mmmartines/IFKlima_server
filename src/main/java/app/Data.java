package app;

import java.util.GregorianCalendar;
import java.util.Timer;
import java.util.TimerTask;

public class Data{
	public static void main(String[] args){
		GregorianCalendar data = new GregorianCalendar();
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		
		System.out.println(new java.sql.Timestamp(data.getTimeInMillis()));
		
		Data d = new Data();
		d.iniciar();
	}
	
	private void iniciar(){
		Timer time = new Timer();
		Agendamento a = new Agendamento();
		time.schedule(a, 0, 5000);
		
	}
	
	private class Agendamento extends TimerTask{
		public void run(){
			System.out.println("Hue");
		}
	}
}