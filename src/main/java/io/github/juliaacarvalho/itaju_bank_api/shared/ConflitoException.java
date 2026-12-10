package io.github.juliaacarvalho.itaju_bank_api.shared;

public class ConflitoException extends RuntimeException {

    public ConflitoException(String mensagem) {
        super(mensagem);
    }
}
