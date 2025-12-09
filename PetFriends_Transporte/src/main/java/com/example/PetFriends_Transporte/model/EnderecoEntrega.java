package com.example.PetFriends_Transporte.model;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class EnderecoEntrega {

    private String logradouro;
    private String numero;
    private String cidade;
    private String estado;
    private String cep;

    protected EnderecoEntrega() {}

    public EnderecoEntrega(String logradouro, String numero, String cidade, String estado, String cep) {
        this.logradouro = logradouro;
        this.numero = numero;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    public String getLogradouro() { return logradouro; }
    public String getNumero() { return numero; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }
    public String getCep() { return cep; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        EnderecoEntrega that = (EnderecoEntrega) o;
        return Objects.equals(logradouro, that.logradouro)
                && Objects.equals(numero, that.numero)
                && Objects.equals(cidade, that.cidade)
                && Objects.equals(estado, that.estado)
                && Objects.equals(cep, that.cep);
    }

    @Override
    public int hashCode() {
        return Objects.hash(logradouro, numero, cidade, estado, cep);
    }
}
