package app;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import dao.DaoEstacao;
import dao.DaoLeituraBruta;
import dao.DaoLeituraMedia;
import modelo.Estacao;
import modelo.LeituraBruta;
import modelo.leituras.DirecaoVento;
import modelo.leituras.PontoOrvalho;
import modelo.leituras.Pressao;
import modelo.leituras.Temperatura;
import modelo.leituras.Umidade;
import modelo.leituras.VelocidadeVento;
import modelo.leituras.VolumeChuva;

@Path("/server")
public class Server {
	private GregorianCalendar data;
	private Sensores sensores;
	private DaoLeituraMedia daolm = new DaoLeituraMedia();
	private DaoEstacao daoE = new DaoEstacao();

	public Server() {
		Timer time = new Timer();

		time.schedule((new AgTUPo()), 0, 30 * 60 * 1000); // 1000 -> mil milisegundos = 1 segundo
		time.schedule((new AgVento()), 0, 5 * 60 * 1000);
		time.schedule((new AgPr()), 0, 60 * 60 * 1000);
		time.schedule((new AgC()), 0, 6 * 60 * 60 * 1000);
//		time.schedule((new Revisao()), 0, 7 * 24 * 60 * 60 * 1000);
	}

	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/sensores")
	public void lerSensor(Sensores sensores) {
		this.sensores = sensores;
		System.out.println("AQUI >>>> " + sensores.toString());
		
		Estacao estacao = daoE.selecionar(sensores.getNome());

		data = new GregorianCalendar();

		salvarLeituraBruta(estacao);

	}

	/**
	 * Método que salva os dados na tabela LeituraBruta (quando recebe da
	 * Estação)
	 */
	private void salvarLeituraBruta(Estacao estacao) {
		LeituraBruta lb = new LeituraBruta();

		lb.setDHT11temp(sensores.getDHT11temp());
		lb.setBMP180temp(sensores.getBMP180temp());
		lb.setDirecaoVento(sensores.getDirecaoVento());
		lb.setPontoOrvalho(sensores.getPontoOrvalho());
		lb.setPressaoAbsoluta(sensores.getPressaoAbsoluta());
		lb.setPressaoRelativa(sensores.getPressaoRelativa());
		lb.setUmidade(sensores.getUmidade());
		lb.setVelocidadeVento(sensores.getVelocidadeVento());
		lb.setVolumeChuva(sensores.getVolumeChuva());
		lb.setEstacao(estacao);
		lb.setDataHora(data);

		DaoLeituraBruta daolb = new DaoLeituraBruta();
		daolb.inserir(lb);
	}
	
	private String calculaTempo(int x){
		GregorianCalendar agora = new GregorianCalendar();
		
		agora.add(Calendar.MINUTE, x);
		Timestamp dataSql = new Timestamp(agora.getTimeInMillis());
		
		return (String.valueOf(dataSql));
	}

	private class AgTUPo extends TimerTask {
		/**
		 * Método que calcula da LeituraBruta e salva a cada 30 minutos nas
		 * tabelas de Média de Temperatura, Umidade e Ponto de Orvalho
		 */
		public void run() {
			List<Estacao> listaEstacoes = daoE.listar();
			
			for(Estacao estacao: listaEstacoes){
				List<Temperatura> listaT = daolm.consultaTemperatura
						(calculaTempo(0), calculaTempo(-30), estacao.getNomeLocal());
				
				Temperatura temp = new Temperatura();
				
				float totalBMP = 0;
				float totalDHT = 0;
				for(Temperatura t: listaT){
					totalBMP += t.getBMP180temp();
					totalDHT += t.getDHT11temp();
				}
				
				temp.setBMP180temp(totalBMP/listaT.size());
				temp.setDHT11temp(totalDHT/listaT.size());
				
				temp.setDataHora(new GregorianCalendar());
				temp.setEstacao(estacao);
				
				daolm.inserir(temp);
				//-------------------------------
				List<PontoOrvalho> listaP = daolm.consultaPontoOrvalho
						(calculaTempo(0), calculaTempo(-30), estacao.getNomeLocal());
				
				PontoOrvalho pon = new PontoOrvalho();
				
				float total = 0;
				for(PontoOrvalho p: listaP){
					total += p.getPontoOrvalho();
				}
				
				pon.setPontoOrvalho(total/listaP.size());
				
				pon.setDataHora(new GregorianCalendar());
				pon.setEstacao(estacao);
				
				daolm.inserir(pon);
				//-------------------------------
				List<Umidade> listaU = daolm.consultaUmidade
						(calculaTempo(0), calculaTempo(-30), estacao.getNomeLocal());
				
				Umidade umi = new Umidade();

				total = 0;
				for(Umidade u: listaU){
					total += u.getUmidade();
				}
				
				umi.setUmidade(total/listaU.size());
				
				temp.setDataHora(new GregorianCalendar());
				temp.setEstacao(estacao);
				
				daolm.inserir(umi);
			}
		}
	}
	
	private class AgVento extends TimerTask {
		/**
		 * Método que calcula da LeituraBruta e salva a cada 5 minutos na
		 * tabela de Média de DirecaoVento e VelocidadeVento
		 */
		public void run() {
			List<Estacao> listaEstacoes = daoE.listar();
			
			for(Estacao estacao: listaEstacoes){
				List<VelocidadeVento> listaV = daolm.consultaVelocidadeVento
						(calculaTempo(0), calculaTempo(-5), estacao.getNomeLocal());
				
				VelocidadeVento vel = new VelocidadeVento();
				
				float total = 0;
				for(VelocidadeVento v: listaV){
					total += v.getVelocidadeVento();
				}
				
				vel.setVelocidadeVento(total/listaV.size());
				
				vel.setDataHora(new GregorianCalendar());
				vel.setEstacao(estacao);
				
				daolm.inserir(vel);
				//-------------------------------
				DirecaoVento dir = daolm.consultaDirecaoVento
						(calculaTempo(0), calculaTempo(-5), estacao.getNomeLocal());
				
				daolm.inserir(dir);
			}
		}
	}
	
	private class AgPr extends TimerTask {
		/**
		 * Método que calcula da LeituraBruta e salva a cada 1 hora na
		 * tabela de Média de Pressão
		 */
		public void run() {
			List<Estacao> listaEstacoes = daoE.listar();
			
			for(Estacao estacao: listaEstacoes){
				List<Pressao> listaP = daolm.consultaPressao
						(calculaTempo(0), calculaTempo(-60), estacao.getNomeLocal());
				
				Pressao pres = new Pressao();
				
				float totalRel = 0;
				float totalAbs = 0;
				for(Pressao p: listaP){
					totalRel += p.getPressaoRelativa();
					totalAbs += p.getPressaoAbsoluta();
				}
				
				pres.setPressaoRelativa(totalRel/listaP.size());
				pres.setPressaoAbsoluta(totalAbs/listaP.size());
				
				pres.setDataHora(new GregorianCalendar());
				pres.setEstacao(estacao);
				
				daolm.inserir(pres);
			}
		}
	}

	private class AgC extends TimerTask {
		/**
		 * Método que calcula da LeituraBruta e salva a cada 6 horas na
		 * tabela de Média de VolumeChuva
		 */
		public void run(){
			List<Estacao> listaEstacoes = daoE.listar();
			
			for(Estacao estacao: listaEstacoes){
				List<VolumeChuva> listaV = daolm.consultaVolumeChuva
						(calculaTempo(0), calculaTempo(6*-60), estacao.getNomeLocal());
				
				VolumeChuva vol = new VolumeChuva();
				
				float total = 0;
				for(VolumeChuva v: listaV){
					total += v.getVolumeChuva();
				}
				
				vol.setVolumeChuva(total);
				
				vol.setDataHora(new GregorianCalendar());
				vol.setEstacao(estacao);
				
				daolm.inserir(vol);
			}
		}
	}
	
	/*private class Revisao extends TimerTask {
		/**
		 * Método que percorre a tabela LeituraBruta a cada 7 dias
		 * e apaga os dados que datem de antes do dia anterior ao atual
		 *
		public void run(){
			
		}
	}*/
}