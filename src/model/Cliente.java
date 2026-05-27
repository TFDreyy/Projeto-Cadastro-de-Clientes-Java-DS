package model;

import java.time.LocalDate;

public class Cliente {
	private int id;
    private String nome;
    private String sobrenome;
    private String nomeMae;
    private String nomePai;
    private String endereco;
    private String cpf;
    private LocalDate dataNascimento;
    private String cep;

    public Cliente() {
    }

    public Cliente(String nome, String sobrenome, String nomeMae, String nomePai, String endereco, String cpf, LocalDate dataNascimento,
    		String cep) {

        this.nome = nome;
        this.sobrenome = sobrenome;
        this.nomeMae = nomeMae;
        this.nomePai = nomePai;
        this.endereco = endereco;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.cep = cep;
    
    }

    public Cliente(int id, String nome, String sobrenome, String nomeMae, String nomePai, String endereco, String cpf, LocalDate dataNascimento,
    		String cep) {

    	this.id = id;
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.nomeMae = nomeMae;
        this.nomePai = nomePai;
        this.endereco = endereco;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.cep = cep;
    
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

	
	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getSobrenome() {
		return sobrenome;
	}

	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}

	public String getNomePai() {
		return nomePai;
	}

	public void setNomePai(String nomePai) {
		this.nomePai = nomePai;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}
	
	
}
