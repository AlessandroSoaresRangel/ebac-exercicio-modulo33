package org.example.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "TB_CARRO")
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "modelo", nullable = false)
    private String modelo;

    @OneToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "fk_marca", referencedColumnName = "id", nullable = false)
    private Marca marca;

    @Column(name = "cor", nullable = false)
    private String cor;

    @ManyToMany
    @JoinTable(name = "TB_CARRO_ACESSORIO", joinColumns = {
            @JoinColumn(name = "carro_id", referencedColumnName = "id")
    },
            inverseJoinColumns = {
            @JoinColumn(name = "acessorio_id", referencedColumnName = "id")
            }
    )
    private List<Acessorio> acessorios;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public List<Acessorio> getAcessorios() {
        return acessorios;
    }

    public void setAcessorios(List<Acessorio> acessorios) {
        this.acessorios = acessorios;
    }
}
