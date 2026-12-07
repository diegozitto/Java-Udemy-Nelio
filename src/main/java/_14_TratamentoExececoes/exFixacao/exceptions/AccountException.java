package _14_TratamentoExececoes.exFixacao.exceptions;

public class AccountException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public AccountException(String msg) {
        super(msg);
    }
}
