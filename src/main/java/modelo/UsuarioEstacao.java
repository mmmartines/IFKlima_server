package modelo;

public class UsuarioEstacao {
	private int idUsuario;
	private int idEstacao;
	
	public UsuarioEstacao(int idUsuario, int idEstacao){
		this.idUsuario = idUsuario;
		this.idEstacao = idEstacao;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public int getIdEstacao() {
		return idEstacao;
	}
}