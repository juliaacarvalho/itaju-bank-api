package io.github.juliaacarvalho.itaju_bank_api.cliente;

import java.time.LocalDateTime;

public record ClienteResponse(Long id, String nome, String email, LocalDateTime criadoEm) {

    public static ClienteResponse from(Cliente cliente) {
        return new ClienteResponse(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getCriadoEm()
        );
    }
}
