import io.github.guilhermemonte21.arquiteturaspring.todos.MailSender;
import io.github.guilhermemonte21.arquiteturaspring.todos.ToDoRepository;
import io.github.guilhermemonte21.arquiteturaspring.todos.ToDoService;
import io.github.guilhermemonte21.arquiteturaspring.todos.ToDoValidator;
import jakarta.persistence.EntityManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import java.sql.Connection;
import java.sql.DriverManager;
// Exemplo Injeção de dependencia dentro do codigo
public class ExemploInjecaoDependencia {
    public static void main(String[] args) throws Exception {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl("/URL");
        dataSource.setUsername("Joe");
        dataSource.setPassword("aaa");

        Connection connection = dataSource.getConnection();
        EntityManager EntityManager = null;

        ToDoRepository todorepository = null;
        ToDoValidator toDoValidator = new ToDoValidator(todorepository);
        MailSender mailSender = new MailSender();

        ToDoService ToDoService = new ToDoService(todorepository, toDoValidator, mailSender);
    }
}