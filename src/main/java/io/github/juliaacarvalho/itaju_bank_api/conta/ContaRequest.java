package io.github.juliaacarvalho.itaju_bank_api.conta;

import jakarta.validation.constraints.NotNull;

public record ContaRequest(@NotNull Long clienteId) {
}
