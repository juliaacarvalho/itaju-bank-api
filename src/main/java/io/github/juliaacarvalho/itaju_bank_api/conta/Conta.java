package io.github.juliaacarvalho.itaju_bank_api.conta;

import io.github.juliaacarvalho.itaju_bank_api.cliente.Cliente;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "contas")
public class Conta {

    public static final String AGENCIA_PADRAO = "0001";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String agencia;
    private String numero;

    @Column(precision = 19, scale = 2)
    private BigDecimal saldo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    private LocalDateTime criadaEm;

    protected Conta() {
    }

    public Conta(Cliente cliente, String numero) {
        this.cliente = cliente;
        this.agencia = AGENCIA_PADRAO;
        this.numero = numero;
        this.saldo = BigDecimal.ZERO;
        this.criadaEm = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getNumero() {
        return numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }
}
