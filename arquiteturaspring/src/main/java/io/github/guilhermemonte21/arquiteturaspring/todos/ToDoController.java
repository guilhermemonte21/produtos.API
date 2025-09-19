package io.github.guilhermemonte21.arquiteturaspring.todos;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/todos")
public class ToDoController {
    //chama a classe service
    private ToDoService service;

    //Construtor
    public ToDoController(ToDoService service) {
        this.service = service;
    }

    @PostMapping
    public ToDoEntity Salvar(@RequestBody ToDoEntity todo){
        try{
        //chama a function .Salvar da service e passa o param
        return this.service.Salvar(todo);
        }

        catch (IllegalArgumentException e) {
        var messagemErro = e.getMessage();
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, messagemErro);
        }

    }
    @PutMapping("{id}")
    public void AtualizarStatus(@PathVariable("id") Integer id, @RequestBody ToDoEntity todo){
        //sincroniza o ID da URL (@PathVariable) com o objeto ToDoEntity (@RequestBody), garantindo que o serviço atualize a entidade correta no banco de dados, evitando inconsistências ou erros
        todo.setId(id);
        //chama a function .AtualizarStatus da service e passa o param
        service.AtualizarStatus(todo);
    }

    @GetMapping("{id}")
    public ToDoEntity buscar(@PathVariable("id") Integer id){
        //chama a function .buscarPorId da service e passa o param od
        return service.buscarPorId(id);
    }
}
