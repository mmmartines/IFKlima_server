package dao;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Estacao;

public class DaoEstacao extends Dao {
	private final String TABELA = "Estacao";
	private final String PARAMETROS = "nomeLocal, descLocal, altitude, latitude, longitude, estado";
	private final String ASTERISCO = "id, " + PARAMETROS;
	
	private void preparar(Estacao estacao){
		try {
			index = 0;
			
			pst.setString(++index, estacao.getNomeLocal());
			pst.setString(++index, estacao.getDescLocal());
			pst.setFloat(++index, estacao.getAltitude());
			pst.setString(++index, estacao.getLatitude());
			pst.setString(++index, estacao.getLongitude());
			pst.setBoolean(++index, estacao.getEstado());
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		}
	}
	
	public void inserir(Estacao estacao){
		try {
			pst = abreConexao().prepareStatement(
					"INSERT INTO " + TABELA + " (" + PARAMETROS + ") VALUES (" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);
			
			preparar(estacao);
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	private void carregar(Estacao estacao, ResultSet rs){
		try {
			estacao.setId(rs.getInt("id"));
			estacao.setNomeLocal(rs.getString("nomeLocal"));
			estacao.setDescLocal(rs.getString("descLocal"));
			estacao.setAltitude(rs.getFloat("altitude"));
			estacao.setLatitude(rs.getString("latitude"));
			estacao.setLongitude(rs.getString("longitude"));
			estacao.setEstado(rs.getBoolean("estado"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Estacao selecionar(int id){
		Estacao estacao = new Estacao();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE id = " + id);
			
			while (rs.next()) {
				carregar(estacao, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return estacao;
	}
	
	public Estacao selecionar(String nomeLocal){
		Estacao estacao = new Estacao();
		
		try{
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE nomeLocal = '" + nomeLocal + "' LIMIT 1");
			
			while(rs.next())
				carregar(estacao, rs);
		}catch(Exception e){
			e.printStackTrace();
		}finally{
			fechar(stm);
		}
		
		return estacao;
	}
	
	public List<Estacao> listar(){
		List<Estacao> lista = new ArrayList<Estacao>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA);
			
			while (rs.next()) {
				Estacao estacao = new Estacao();
				carregar(estacao, rs);
				lista.add(estacao);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}
	
	public void alterar(Estacao estacao) {
		try {
			pst = abreConexao().prepareStatement(
					"UPDATE " + TABELA + " SET " + sets(PARAMETROS) + " WHERE id = ?");
			
			preparar(estacao);
			pst.setInt(++index, estacao.getId());
			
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
				System.out.println("Estação excluída!");
			else
				System.out.println("Não encontrado.");
		} catch (Exception e) {
			System.out.println("Erro ao excluir: " + e.getMessage());
		} finally {
			fechar(stm);
		}
	}
}