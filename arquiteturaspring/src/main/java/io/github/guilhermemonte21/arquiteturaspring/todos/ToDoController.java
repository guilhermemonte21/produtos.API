package io.github.guilhermemonte21.arquiteturaspring.todos;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todos")
public class ToDoController {
    private ToDoService service;

    public ToDoController(ToDoService service) {
        this.service = service;
    }

    @PostMapping
    public ToDoEntity Salvar(@RequestBody ToDoEntity todo){
        return this.service.Salvar(todo);

    }
    @PutMapping("{id}")
    public void AtualizarStatus(@PathVariable("id") Integer id, @RequestBody ToDoEntity todo){
        todo.setId(id);
        service.AtualizarStatus(todo);
    }

    @GetMapping("{id}")
    public ToDoEntity buscar(@PathVariable("id") Integer id){
        return service.buscarPorId(id);
    }
}
