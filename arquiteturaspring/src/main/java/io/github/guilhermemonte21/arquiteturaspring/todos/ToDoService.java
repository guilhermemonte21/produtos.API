package io.github.guilhermemonte21.arquiteturaspring.todos;

import org.springframework.stereotype.Service;

@Service
public class ToDoService {
    //Apenas a classe das regras de negocio onde iremos declarar a funções do software

    //Repository declarado pois iremos fazer operações no bd
    private ToDoRepository repository;
    private ToDoValidator validator;
    private MailSender mail;

    //construtor


    public ToDoService(ToDoRepository repository, ToDoValidator validator, MailSender mail) {
        this.repository = repository;
        this.validator = validator;
        this.mail = mail;
    }

    //Salva um novo ToDo com o .save(param)
    public ToDoEntity Salvar(ToDoEntity newToDo){
        //Valida se o todo esta apto para ser salvo
        validator.Validar(newToDo);
        return repository.save(newToDo);
    }
    //Atualiza o status do ToDo para concluido ou não
    public void AtualizarStatus(ToDoEntity todo){
        repository.save(todo);
        String status = todo.getConcluido() == Boolean.TRUE ? " Concluido" : "Não Concluido";
        mail.SendMail("Todo " + todo.getDescricao() + " foi" + status);
    }

    //Busca Um ToDo pelo id dele
    public ToDoEntity buscarPorId(Integer id){
        //.findById faz a busca pelo id .orElse será ativado quando ele não encontrar nada com o id
        return repository.findById(id).orElse(null);
    }
}
