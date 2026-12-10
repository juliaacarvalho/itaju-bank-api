package io.github.juliaacarvalho.itaju_bank_api.cliente;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ClienteResponse cadastrar(ClienteRequest request) {
        if (repository.existsByCpf(request.cpf())) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }
        Cliente cliente = new Cliente(request.nome(), request.cpf(), request.email());
        Cliente salvo = repository.save(cliente);
        return ClienteResponse.from(salvo);
    }
}
