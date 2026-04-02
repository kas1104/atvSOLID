package atvBUILDER;

//Bibliotecas
import java.util.List;
import java.util.Scanner;

public class InterfacePrincipal {

    public static void main(String... args){

        //Classe Scanner
        Scanner sc = new Scanner(System.in);

        //Estrutura de tratamento
        try {
            //Mensagens que perguntam os dados do usuario
            System.out.println("Digite o seu nome: ");
            String nome = sc.nextLine();

            System.out.println("Digite sua idade: ");
            int idade = sc.nextInt();

            //Estrutura Condicional que caso a idade seja maior igual a 18 ele continuara a executar o codigo
            if (idade >= 18) {

                //Parametro que limpa o buffer da memoria
                sc.nextLine();

                //Mensagem que pergunta o email
                System.out.println("Digite seu email: ");
                String email = sc.nextLine();

                //Parametro Builder que recebe os dados do usuario sem a necessidade de instanciar a classe entidade na função principal
                PessoaCadastro cadastroObjeto = CadastroBuilder.create()
                        .nome(nome)
                        .idade(idade)
                        .email(email)
                        .dadosPublicos(List.of(CadastroBuilder.create().nome(nome).idade(idade).email(email).build()))
                        .build();

                //Mensagem que exibe os dados do usuario
                System.out.println(cadastroObjeto);

                //Caso ele seja menor que 18 ele lança esta eexception
            } else {
                throw new Exception("Menor de idade!!");
            }

        } catch(Exception excecaoVariavel){
            System.out.println(excecaoVariavel.getMessage());
        }

        sc.close();

    }



}
