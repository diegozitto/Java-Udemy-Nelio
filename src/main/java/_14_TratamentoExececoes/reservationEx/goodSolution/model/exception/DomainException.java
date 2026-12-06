package _14_TratamentoExececoes.reservationEx.goodSolution.model.exception;

public class DomainException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DomainException(String msg) {
        super(msg);
    }
}
