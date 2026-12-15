package io.github.juliaacarvalho.itaju_bank_api.conta;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ContaResponse(Long id, String agencia, String numero, BigDecimal saldo,
                            Long clienteId, LocalDateTime criadaEm) {

    public static ContaResponse from(Conta conta) {
        return new ContaResponse(
                conta.getId(),
                conta.getAgencia(),
                conta.getNumero(),
                conta.getSaldo(),
                conta.getCliente().getId(),
                conta.getCriadaEm()
        );
    }
}
