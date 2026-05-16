package modelo;

public class Usuario {
	private int id;
	private String nome;
	private Tipo tipo;
	private String email;
	private String login;
	private String senha;
	
	public enum Tipo{
		ADM, COMUM
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Tipo getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		if(tipo.equals("ADM"))
			this.tipo = Tipo.ADM;
		else if(tipo.equals("COMUM"))
			this.tipo = Tipo.COMUM;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
}