package atvStrategy;


public class InterfacePrincipal {
    public static void main(String... args){

        int idade = 10;

        //Mensagens que reotrnam o calculo feito na classe IdadeStrategy
        System.out.println(IdadeStrategy.calcular(new participante1(), idade));
        System.out.println(IdadeStrategy.calcular(new participante2(), idade));
        System.out.println(IdadeStrategy.calcular(new participante3(), idade));

    }
}
