package io.github.juliaacarvalho.itaju_bank_api.conta;

import io.github.juliaacarvalho.itaju_bank_api.cliente.Cliente;
import io.github.juliaacarvalho.itaju_bank_api.cliente.ClienteRepository;
import io.github.juliaacarvalho.itaju_bank_api.shared.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class ContaService {

    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;

    public ContaService(ContaRepository contaRepository, ClienteRepository clienteRepository) {
        this.contaRepository = contaRepository;
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public ContaResponse abrir(ContaRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente " + request.clienteId() + " não encontrado"));
        Conta conta = new Conta(cliente, gerarNumero());
        return ContaResponse.from(contaRepository.save(conta));
    }

    @Transactional(readOnly = true)
    public ContaResponse buscarPorId(Long id) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Conta " + id + " não encontrada"));
        return ContaResponse.from(conta);
    }

    private String gerarNumero() {
        String numero;
        do {
            numero = String.format("%08d", ThreadLocalRandom.current().nextInt(100_000_000));
        } while (contaRepository.existsByNumero(numero));
        return numero;
    }
}
