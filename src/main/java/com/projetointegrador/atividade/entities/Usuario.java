package com.projetointegrador.atividade.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_USUARIO")
public class Usuario implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;    
    private String nome;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Padrao> padroes = new ArrayList<>();

    public List<Padrao> getPadroes() { return padroes; }
    public void setPadroes(List<Padrao> padroes) { this.padroes = padroes; }

    public void addPadrao(Padrao padrao) {
        padroes.add(padrao);
        padrao.setUsuario(this);
    }

    public void removePadrao(Padrao padrao) {
        padroes.remove(padrao);
        padrao.setUsuario(null);
    }

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Texto> textos = new ArrayList<>();

    public List<Texto> getTextos() { return textos; }
    public void setTextos(List<Texto> textos) { this.textos = textos; }

    public void addTexto(Texto texto) {
        textos.add(texto);
        texto.setUsuario(this);
    }

    public void removeTexto(Texto texto) {
        textos.remove(texto);
        texto.setUsuario(null);
    }

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Calculo> calculos = new ArrayList<>();

    public List<Calculo> getCalculos() { return calculos; }
    public void setCalculos(List<Calculo> calculos) { this.calculos = calculos; }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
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
        Usuario other = (Usuario) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    
    
}
