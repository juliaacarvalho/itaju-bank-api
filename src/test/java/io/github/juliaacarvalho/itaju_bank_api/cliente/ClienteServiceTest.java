package io.github.juliaacarvalho.itaju_bank_api.cliente;

import io.github.juliaacarvalho.itaju_bank_api.shared.ConflitoException;
import io.github.juliaacarvalho.itaju_bank_api.shared.RecursoNaoEncontradoException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository repository;

    @InjectMocks
    private ClienteService service;

    private final ClienteRequest request = new ClienteRequest("Maria Teste", "12345678901", "maria@teste.com");

    @Test
    void deveCadastrarClienteQuandoCpfEEmailSaoNovos() {
        when(repository.existsByCpf("12345678901")).thenReturn(false);
        when(repository.existsByEmail("maria@teste.com")).thenReturn(false);
        when(repository.save(any(Cliente.class))).thenAnswer(invocacao -> invocacao.getArgument(0));

        ClienteResponse resposta = service.cadastrar(request);

        assertThat(resposta.nome()).isEqualTo("Maria Teste");
        assertThat(resposta.email()).isEqualTo("maria@teste.com");
        verify(repository).save(any(Cliente.class));
    }

    @Test
    void deveLancarConflitoQuandoCpfJaExiste() {
        when(repository.existsByCpf("12345678901")).thenReturn(true);

        assertThatThrownBy(() -> service.cadastrar(request))
                .isInstanceOf(ConflitoException.class)
                .hasMessage("CPF já cadastrado");
        verify(repository, never()).save(any());
    }

    @Test
    void deveLancarConflitoQuandoEmailJaExiste() {
        when(repository.existsByCpf("12345678901")).thenReturn(false);
        when(repository.existsByEmail("maria@teste.com")).thenReturn(true);

        assertThatThrownBy(() -> service.cadastrar(request))
                .isInstanceOf(ConflitoException.class)
                .hasMessage("E-mail já cadastrado");
        verify(repository, never()).save(any());
    }

    @Test
    void deveBuscarClientePorId() {
        Cliente cliente = new Cliente("Maria Teste", "12345678901", "maria@teste.com");
        when(repository.findById(1L)).thenReturn(Optional.of(cliente));

        ClienteResponse resposta = service.buscarPorId(1L);

        assertThat(resposta.nome()).isEqualTo("Maria Teste");
    }

    @Test
    void deveLancarNaoEncontradoQuandoClienteNaoExiste() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.buscarPorId(999L))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Cliente 999 não encontrado");
    }
}
