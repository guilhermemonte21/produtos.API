package io.github.guilhermemonte21.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class ToDoValidator {
    //Repository declarado pois iremos fazer operações no bd
    private ToDoRepository repository;

    //Construtor
    public ToDoValidator(ToDoRepository repository) {
        this.repository = repository;
    }

    public void Validar(ToDoEntity entity){
        if(ExisteToDo(entity.getDescricao()))
        {
            throw new IllegalArgumentException("Já existe toDo com essa descricao");
        }
    }

    private boolean ExisteToDo(String Descricao){

        return repository.existsByDescricao(Descricao);
    }
}
