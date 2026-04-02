package atvStrategy;

import java.util.Random;

//Principio SOLID que tiliza o padrão Strategy
public class IdadeStrategy {

    //O padrão Strategy permite com que as classes possam ser expandidas e receberem adições
    //Sem a necessidade de modifica o código principal
    //Com a Strategy é possível apenas implementar a interface e a injetar no método
    public static int calcular(idadeCalcular Calculoidade, int idadePessoa){
        return Calculoidade.idade(idadePessoa);
    }

}

