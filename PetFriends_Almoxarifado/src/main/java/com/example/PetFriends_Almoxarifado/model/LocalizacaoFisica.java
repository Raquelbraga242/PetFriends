package com.example.PetFriends_Almoxarifado.model;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class LocalizacaoFisica {

    private String corredor;
    private String prateleira;
    private String setor;

    protected LocalizacaoFisica() {}

    public LocalizacaoFisica(String corredor, String prateleira, String setor) {
        this.corredor = corredor;
        this.prateleira = prateleira;
        this.setor = setor;
    }

    public String getCorredor() { return corredor; }
    public String getPrateleira() { return prateleira; }
    public String getSetor() { return setor; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        LocalizacaoFisica that = (LocalizacaoFisica) o;
        return Objects.equals(corredor, that.corredor)
                && Objects.equals(prateleira, that.prateleira)
                && Objects.equals(setor, that.setor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(corredor, prateleira, setor);
    }
}
