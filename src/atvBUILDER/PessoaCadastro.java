package atvBUILDER;

import java.util.List;

public class PessoaCadastro {

    private String nome;
    private String email;
    private int idade;
    private List<PessoaCadastro> dadosPublicos;

    public PessoaCadastro(String nome, String email, int idade, List<PessoaCadastro> dadosPublicos) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.dadosPublicos = dadosPublicos;
    }

    //Getter do nome
    public String getNome() {
        return nome;
    }

    //Getter email
    public String getEmail() {
        return email;
    }

    //Getter idade
    public int getIdade() {
        return idade;
    }

    //Getter da lista dos dados publicos
    public List<PessoaCadastro> getDadosPublicos() {
        return dadosPublicos;
    }

    //Metodo ToString que exibe os dados de forma legivel para o usuario
    @Override
    public String toString() {
        return "\nnome: " + nome +
                "\nemail: " + email +
                "\nidade=" + idade +
                "\ndadosPublicos{" + dadosPublicos +
                '}';
    }
}
