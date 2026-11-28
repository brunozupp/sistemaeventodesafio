package br.com.novelitech.sistemaeventodesafio.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tb_categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    // Uma categoria pode estar presente em várias atividades
    @OneToMany(mappedBy = "categoria")
    private List<Atividade> atividades = new ArrayList<>();

    public Categoria() {}

    public Categoria(Integer id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Atividade> getAtividades() {
        return atividades;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return Objects.equals(id, categoria.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

/**
 * Diferença entre OneToMany e ManyToOne
 * Os dois descrevem a mesma relação vista de lados opostos:
 * - Muitos X para um Y -> @ManyToOne, escrito na classe X
 * - Um Y tem muitos X -> @OneToMany, escrito na classe Y
 *
 * A chave estrangeira fica sempre no lado de "muitos" (X). O lado @ManyToOne é o dono da relação, pois é ele que mapeia
 * a coluna
 */