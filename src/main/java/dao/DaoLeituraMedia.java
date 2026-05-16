package dao;

import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;

import modelo.LeituraMedia;
import modelo.leituras.DirecaoVento;
import modelo.leituras.PontoOrvalho;
import modelo.leituras.Pressao;
import modelo.leituras.Temperatura;
import modelo.leituras.Umidade;
import modelo.leituras.VelocidadeVento;
import modelo.leituras.VolumeChuva;

/*
		Criar FUNCTIONS no banco de dados que vão realizar os cadastros das entidades fracas da
	da LeituraMedia, estas FUNCTIONS terão a seguinte estrutura:
	
	FUNCTION(idLeituraMedia, dataHora, param1, param2){
		INSERT INTO LeituraMedia(idLeituraMedia, dataHora)
		INSERT INTO X(param1, param2)
	}
 */
public class DaoLeituraMedia extends Dao {
	private String PARAMETROS = "dataHora, idEstacao";

	private void preparar(LeituraMedia l) {
		try {
			index = 0;

			pst.setTimestamp(++index, new Timestamp(l.getDataHora().getTimeInMillis()));
			pst.setInt(++index, l.getEstacao().getId());
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}

	public void inserir(Temperatura t) {
		try {
			PARAMETROS += ", DHT11temp, BMP180temp";

			pst = abreConexao().prepareStatement("inserirTemperatura(" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);

			preparar(t);
			pst.setFloat(++index, t.getDHT11temp());
			pst.setFloat(++index, t.getBMP180temp());
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}

	private void carregar(LeituraMedia l) {
		try {
			l.setId(rs.getInt("id"));

			GregorianCalendar cal = new GregorianCalendar();
			cal.setTime(rs.getDate("dataHora"));
			l.setDataHora(cal);

			DaoEstacao daoE = new DaoEstacao();
			l.setEstacao(daoE.selecionar(rs.getInt("idEstacao")));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<Temperatura> consultaTemperatura(String data1, String data2, String nome) {
		List<Temperatura> lista = new ArrayList<>();

		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery(
					"SELECT l.id, l.dataHora, l.idEstacao, l.DHT11temp, l.BMP180temp"
					+ " FROM LeituraBruta l"
					+ " INNER JOIN Estacao e ON e.id = l.idEstacao"
					+ " WHERE l.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
					+ " AND e.nomeLocal = '" + nome + "'"
				);

			while (rs.next()) {
				Temperatura t = new Temperatura();

				carregar(t);
				t.setDHT11temp(rs.getFloat("DHT11temp"));
				t.setBMP180temp(rs.getFloat("BMP180temp"));

				lista.add(t);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}

		return lista;
	}

	public void inserir(Pressao p) {
		try {
			PARAMETROS += ", pressaoAbsoluta, pressaoRelativa";

			pst = abreConexao().prepareStatement("inserirPressao(" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);

			preparar(p);
			pst.setFloat(++index, p.getPressaoAbsoluta());
			pst.setFloat(++index, p.getPressaoRelativa());

			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	public List<Pressao> consultaPressao(String data1, String data2, String nome){
		List<Pressao> lista = new ArrayList<>();

		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery(
					"SELECT l.id, l.dataHora, l.idEstacao, l.pressaoRelativa, l.pressaoAbsoluta"
					+ " FROM LeituraBruta l"
					+ " INNER JOIN Estacao e ON e.id = l.idEstacao"
					+ " WHERE l.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
					+ " AND e.nomeLocal = '" + nome + "'"
				);

			while (rs.next()) {
				Pressao p = new Pressao();

				carregar(p);
				p.setPressaoRelativa(rs.getFloat("pressaoRelativa"));
				p.setPressaoAbsoluta(rs.getFloat("pressaoAbsoluta"));

				lista.add(p);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}

		return lista;
	}

	public void inserir(DirecaoVento d) {
		try {
			PARAMETROS += ", direcaoVento";

			pst = abreConexao().prepareStatement("inserirDirecaoVento(" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);

			preparar(d);
			pst.setString(++index, d.getDirecaoVento());

			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	public DirecaoVento consultaDirecaoVento(String data1, String data2, String nome){
		DirecaoVento d = new DirecaoVento();

		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery(
					"SELECT l.id, l.dataHora, l.idEstacao, l.direcaoVento, COUNT(l.direcaoVento) AS qtd"
					+ " FROM LeituraBruta l"
					+ " INNER JOIN Estacao e ON e.id = l.idEstacao"
					+ " WHERE l.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
					+ " AND e.nomeLocal = '" + nome + "'"
					+ " GROUP BY l.id ORDER BY qtd DESC LIMIT 1"
				);

			while (rs.next()) {
				carregar(d);
				d.setDirecaoVento(rs.getString("direcaoVento"));
				d.setQtd(rs.getInt("qtd"));
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}

		return d;
	}

	public void inserir(VelocidadeVento v) {
		try {
			PARAMETROS += ", velocidadeVento";

			pst = abreConexao().prepareStatement("inserirVelocidadeVento(" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);

			preparar(v);
			pst.setFloat(++index, v.getVelocidadeVento());

			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	public List<VelocidadeVento> consultaVelocidadeVento(String data1, String data2, String nome){
		List<VelocidadeVento> lista = new ArrayList<>();

		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery(
					"SELECT l.id, l.dataHora, l.idEstacao, l.velocidadeVento"
					+ " FROM LeituraBruta l"
					+ " INNER JOIN Estacao e ON e.id = l.idEstacao"
					+ " WHERE l.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
					+ " AND e.nomeLocal = '" + nome + "'"
				);

			while (rs.next()) {
				VelocidadeVento v = new VelocidadeVento();

				carregar(v);
				v.setVelocidadeVento(rs.getFloat("velocidadeVento"));

				lista.add(v);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}

		return lista;
	}

	public void inserir(VolumeChuva v) {
		try {
			PARAMETROS += ", volumeChuva";

			pst = abreConexao().prepareStatement("inserirVolumeChuva(" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);

			preparar(v);
			pst.setFloat(++index, v.getVolumeChuva());

			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	public List<VolumeChuva> consultaVolumeChuva(String data1, String data2, String nome){
		List<VolumeChuva> lista = new ArrayList<>();

		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery(
					"SELECT l.id, l.dataHora, l.idEstacao, l.volumeChuva"
					+ " FROM LeituraBruta l"
					+ " INNER JOIN Estacao e ON e.id = l.idEstacao"
					+ " WHERE l.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
					+ " AND e.nomeLocal = '" + nome + "'"
				);

			while (rs.next()) {
				VolumeChuva v = new VolumeChuva();

				carregar(v);
				v.setVolumeChuva(rs.getFloat("volumeChuva"));

				lista.add(v);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}

		return lista;
	}

	public void inserir(Umidade u) {
		try {
			PARAMETROS += ", umidade";

			pst = abreConexao().prepareStatement("inserirUmidade(" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);

			preparar(u);
			pst.setFloat(++index, u.getUmidade());

			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	public List<Umidade> consultaUmidade(String data1, String data2, String nome){
		List<Umidade> lista = new ArrayList<>();

		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery(
					"SELECT l.id, l.dataHora, l.idEstacao, l.umidade"
					+ " FROM LeituraBruta l"
					+ " INNER JOIN Estacao e ON e.id = l.idEstacao"
					+ " WHERE l.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
					+ " AND e.nomeLocal = '" + nome + "'"
				);

			while (rs.next()) {
				Umidade u = new Umidade();

				carregar(u);
				u.setUmidade(rs.getFloat("umidade"));

				lista.add(u);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}

		return lista;
	}

	public void inserir(PontoOrvalho p) {
		try {
			PARAMETROS += ", pontoOrvalho";

			pst = abreConexao().prepareStatement("inserirPontoOrvalho(" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);

			preparar(p);
			pst.setFloat(++index, p.getPontoOrvalho());

			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	public List<PontoOrvalho> consultaPontoOrvalho(String data1, String data2, String nome){
		List<PontoOrvalho> lista = new ArrayList<>();

		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery(
					"SELECT l.id, l.dataHora, l.idEstacao, l.pontoOrvalho"
					+ " FROM LeituraBruta l"
					+ " INNER JOIN Estacao e ON e.id = l.idEstacao"
					+ " WHERE l.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
					+ " AND e.nomeLocal = '" + nome + "'"
				);

			while (rs.next()) {
				PontoOrvalho p = new PontoOrvalho();

				carregar(p);
				p.setPontoOrvalho(rs.getFloat("pontoOrvalho"));

				lista.add(p);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}

		return lista;
	}
}