package atvStrategy;


//Classe que recebe os parametros da classe idadeCalcular
public class participante2 implements idadeCalcular {

    //Metodo que retorna a soma da idade mais um numero definido pelo sistema
    @Override
    public int idade(int idadeCalcular) {
        return idadeCalcular + 5;
    }
}
