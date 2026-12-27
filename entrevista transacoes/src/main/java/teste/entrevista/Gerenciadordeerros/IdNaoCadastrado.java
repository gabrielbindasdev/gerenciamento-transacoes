package teste.entrevista.Gerenciadordeerros;

public class IdNaoCadastrado extends RuntimeException{

    public IdNaoCadastrado(String message){
        super(message);
    }
}
