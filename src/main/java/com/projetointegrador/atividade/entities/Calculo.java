package com.projetointegrador.atividade.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_CALCULO")
public class Calculo implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantidadePags;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "texto_id", nullable = false)
    private Texto texto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "padrao_id", nullable = false)
    private Padrao padrao;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getQuantidadePags() { return quantidadePags; }
    public void setQuantidadePags(Integer quantidadePags) { this.quantidadePags = quantidadePags; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Texto getTexto() { return texto; }
    public void setTexto(Texto texto) { this.texto = texto; }

    public Padrao getPadrao() { return padrao; }
    public void setPadrao(Padrao padrao) { this.padrao = padrao; }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Calculo other = (Calculo) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}