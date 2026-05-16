package dao;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;

import modelo.LeituraBruta;

public class DaoLeituraBruta extends Dao {
	private final String TABELA = "LeituraBruta";
	private final String PARAMETROS = "DHT11temp, BMP180temp, "
			+ "velocidadeVento, direcaoVento, pressaoAbsoluta, pressaoRelativa, "
			+ "volumeChuva, umidade, pontoOrvalho, dataHora, idEstacao";
	private final String ASTERISCO = "id, " + PARAMETROS;
	
	private void preparar(LeituraBruta leitura){
		try {
			index = 0;
			
			pst.setFloat(++index, leitura.getDHT11temp());
			pst.setFloat(++index, leitura.getBMP180temp());
			pst.setFloat(++index, leitura.getVelocidadeVento());
			pst.setString(++index, leitura.getDirecaoVento());
			pst.setFloat(++index, leitura.getPressaoAbsoluta());
			pst.setFloat(++index, leitura.getPressaoRelativa());
			pst.setFloat(++index, leitura.getVolumeChuva());
			pst.setFloat(++index, leitura.getUmidade());
			pst.setFloat(++index, leitura.getPontoOrvalho());
			pst.setTimestamp(++index, new Timestamp(leitura.getDataHora().getTimeInMillis()));
			pst.setInt(++index, leitura.getEstacao().getId());
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		}
	}
	
	public void inserir(LeituraBruta leitura){
		try {
			pst = abreConexao().prepareStatement(
					"INSERT INTO " + TABELA + " (" + PARAMETROS + ") VALUES (" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);
			
			preparar(leitura);
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	private void carregar(LeituraBruta leitura, ResultSet rs){
		try {
			leitura.setId(rs.getInt("id"));
			leitura.setDHT11temp(rs.getFloat("DHT11temp"));
			leitura.setBMP180temp(rs.getFloat("BMP180temp"));
			leitura.setVelocidadeVento(rs.getFloat("velocidadeVento"));
			leitura.setDirecaoVento(rs.getString("direcaoVento"));
			leitura.setPressaoAbsoluta(rs.getFloat("pressaoAbsoluta"));
			leitura.setPressaoRelativa(rs.getFloat("pressaoRelativa"));
			leitura.setVolumeChuva(rs.getFloat("volumeChuva"));
			leitura.setUmidade(rs.getFloat("umidade"));
			leitura.setPontoOrvalho(rs.getFloat("pontoOrvalho"));
			
			GregorianCalendar cal = new GregorianCalendar();
			cal.setTime(rs.getDate("dataHora"));
			leitura.setDataHora(cal);
			
			DaoEstacao daoE = new DaoEstacao();
			leitura.setEstacao(daoE.selecionar(rs.getInt("idEstacao")));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public LeituraBruta selecionar(int id){
		LeituraBruta leitura = new LeituraBruta();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE id = " + id);
			
			while (rs.next()) {
				carregar(leitura, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return leitura;
	}
	
	public List<LeituraBruta> listar(){
		List<LeituraBruta> lista = new ArrayList<LeituraBruta>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " ORDER BY idEstacao");
			
			while (rs.next()) {
				LeituraBruta leitura = new LeituraBruta();
				carregar(leitura, rs);
				lista.add(leitura);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}
	
	public void alterar(LeituraBruta leitura) {
		try {
			pst = abreConexao().prepareStatement(
					"UPDATE " + TABELA + " SET " + sets(PARAMETROS) + " WHERE id = ?");
			
			preparar(leitura);
			pst.setInt(++index, leitura.getEstacao().getId());
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao atualizar: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}

	public void deletar(int id) {
		try {
			stm = abreConexao().createStatement();
			stm.executeUpdate("DELETE FROM " + TABELA + " WHERE id = " + id + "");
			//stm.executeUpdate("UPDATE " + TABELA + " SET ativo = 0 WHERE id = " + id + "");
			
			if(stm.getUpdateCount() > 0)
				System.out.println("LeituraBruta excluída!");
			else
				System.out.println("Não encontrado.");
		} catch (Exception e) {
			System.out.println("Erro ao excluir: " + e.getMessage());
		} finally {
			fechar(stm);
		}
	}
}