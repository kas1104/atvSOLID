package atvBUILDER;

import java.util.List;

//Principio SOLID utilizando o padrão builder
public class CadastroBuilder {

    //Atributos da classe PessoaCadastro que são utilizados na classe Builder
    //Eles são colocados aqui para receberem os valores do usuario
    private String nome;
    private String email;
    private int idade;
    private List<PessoaCadastro> dadosPublicos;

    //Função que permite com que não haja necessidade de instancia da classe entidade na classe principal
    //EX: não há necessidade de PessoaCadastro cadastroObjeto = new PessoaCadastro();
    //E tambem não há necessidade de setter na classe entidade
    public static CadastroBuilder create(){
        return new CadastroBuilder();
    }

    //Metodo que atribuem o valor digitado pelo usurario ao nome
    public CadastroBuilder nome(String nome){
        this.nome = nome;
        return this;
    }

    //Metodo que atribuem o valor digitado pelo usurario ao email
    public CadastroBuilder email(String email){
        this.email = email;
        return this;
    }

    //Metodo que atribuem o valor digitado pelo usurario a idade
    public CadastroBuilder idade(int idade){
        this.idade = idade;
        return this;
    }

    //Metodo que atribuem o valor digitados pelo usuario a lista de dados publicos
    public CadastroBuilder dadosPublicos(List<PessoaCadastro> dadosPublicos){
        this.dadosPublicos = dadosPublicos;
        return this;
    }

    //Metodo que retorna os dados de cada atributo
    public PessoaCadastro build(){
        return new PessoaCadastro(nome, email, idade, dadosPublicos);
    }
}
