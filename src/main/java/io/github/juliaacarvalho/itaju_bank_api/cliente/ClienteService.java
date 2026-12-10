package io.github.juliaacarvalho.itaju_bank_api.cliente;

import io.github.juliaacarvalho.itaju_bank_api.shared.ConflitoException;
import io.github.juliaacarvalho.itaju_bank_api.shared.RecursoNaoEncontradoException;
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
            throw new ConflitoException("CPF já cadastrado");
        }
        if (repository.existsByEmail(request.email())) {
            throw new ConflitoException("E-mail já cadastrado");
        }
        Cliente cliente = new Cliente(request.nome(), request.cpf(), request.email());
        Cliente salvo = repository.save(cliente);
        return ClienteResponse.from(salvo);
    }

    @Transactional(readOnly = true)
    public ClienteResponse buscarPorId(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente " + id + " não encontrado"));
        return ClienteResponse.from(cliente);
    }
}
