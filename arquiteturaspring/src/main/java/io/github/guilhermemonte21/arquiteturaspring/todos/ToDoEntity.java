package io.github.guilhermemonte21.arquiteturaspring.todos;

import jakarta.persistence.*;

@Entity
@Table(name = "todo_Db")
public class ToDoEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "fl_concluido")
    //Boolean com B maiusculo é usado qndo o valor pode ser nulo, caso o valor seja nulo e esteja boolean, vai dar erro
    private Boolean concluido;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getConcluido() {
        return concluido;
    }

    public void setConcluido(Boolean concluido) {
        this.concluido = concluido;
    }
}
