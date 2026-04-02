package atvFactory;

//Principio SOLID que usa o pradão Factory na qual pemite com que novas extensões sejam adicionadas ao sistema sem a necesside de alterar o codigo principal
public class SalvarArquivoFactory {

    //Função que recebe como parametro a classe enum com os formatos dos arquivos
    public static ArquivoTabela getArquivo(ExtensaoArquivo type){

        //Estrutura condicional que retorna o o formato da arquivo condizente com o tipo que o usuario escolheu
        if(type.equals(ExtensaoArquivo.PDF)){
            return new PDF();
        }
        else if(type.equals(ExtensaoArquivo.XLSX)){
            return new XLSX();
        }
        else{
            return new DOCX();
        }
    }
}
