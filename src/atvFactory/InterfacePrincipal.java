package atvFactory;

//Bibliotecas
import java.util.Scanner;

public class InterfacePrincipal {

    //Classe Principal
    public static void main(String... args){
        //Classe Scanner
        Scanner sc = new Scanner(System.in);

        //Instanciação da interface ArquivoTabela
        ArquivoTabela salvarArquivo;

        //Mensagem que pergunta ao usuario como ele deseja salvvar o arquivo
        System.out.println("Deseja salvar seu arquivo em: " +
                "\n1- PDF" +
                "\n2-XLSX" +
                "\n3-DOCX");
        int decidir = sc.nextInt();

        //Esturutra condicional que verifica qual o tipo de forma ele deseja salvar o arquivo
        switch(decidir){

            //Caso ele escolha salvar como PDF ele exibirá uma mensagem que o arquivo está sendo salvo em PDF
            case 1:
                //Parametro que recebe a variavel que instancia a interface, na qual é possivel chamar o metodo da classe Factory para exibir
                //a mensagem sobre qual tipo de formato o arquivo está sendo salvo
                 salvarArquivo = SalvarArquivoFactory.getArquivo(ExtensaoArquivo.PDF);

                 //Parametro que puxa o metodo de exibir a mensagem de salvar
                salvarArquivo.salvar();
                break;

            //Caso ele escolha salvar como XLSX ele exibirá uma mensagem que o arquivo está sendo salvo em XLSX
            case 2:
                //Parametro que recebe a variavel que instancia a interface, na qual é possivel chamar o metodo da classe Factory para exibir
                //a mensagem sobre qual tipo de formato o arquivo está sendo salvo
                salvarArquivo = SalvarArquivoFactory.getArquivo(ExtensaoArquivo.XLSX);

                //Parametro que puxa o metodo de exibir a mensagem de salvar
                salvarArquivo.salvar();
                break;

            //Caso ele escolha salvar como DOCX ele exibirá uma mensagem que o arquivo está sendo salvo em DOCX
            case 3:
                //Parametro que recebe a variavel que instancia a interface, na qual é possivel chamar o metodo da classe Factory para exibir
                //a mensagem sobre qual tipo de formato o arquivo está sendo salvo
                salvarArquivo = SalvarArquivoFactory.getArquivo(ExtensaoArquivo.XLSX);

                //Parametro que puxa o metodo de exibir a mensagem de salvar
                salvarArquivo.salvar();
                break;
        }

        //Parametro que fecha o Scanner impedindo o vazamento de memoria
        sc.close();

    }
}
