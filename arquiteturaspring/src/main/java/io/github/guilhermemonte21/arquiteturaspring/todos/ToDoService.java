package io.github.guilhermemonte21.arquiteturaspring.todos;

import org.springframework.stereotype.Service;

@Service
public class ToDoService {

    private ToDoRepository repository;
    public ToDoService(ToDoRepository todo){
        this.repository = todo;
    }
    public ToDoEntity Salvar(ToDoEntity newToDo){
        return repository.save(newToDo);
    }
    public void AtualizarStatus(ToDoEntity todo){
        repository.save(todo);
    }
    public ToDoEntity buscarPorId(Integer id){
        return repository.findById(id).orElse(null);
    }
}
