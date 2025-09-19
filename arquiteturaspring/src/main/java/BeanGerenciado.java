import io.github.guilhermemonte21.arquiteturaspring.todos.ToDoEntity;
import io.github.guilhermemonte21.arquiteturaspring.todos.ToDoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BeanGerenciado {
    //Injeção via propriedade
    @Autowired
    private ToDoValidator toDoValidator;
    public void utilizar(){
        var todo = new ToDoEntity();
        toDoValidator.Validar(todo);
    }
    //Injeção via construtor(Recomendada pelo Spring)
    @Autowired
    public BeanGerenciado(ToDoValidator toDoValidator) {
        this.toDoValidator = toDoValidator;
    }
    //Injeção via setter
    @Autowired
    public void setToDoValidator(ToDoValidator validator){
        this.toDoValidator = validator;
    }
}
