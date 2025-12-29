package in.sekharit;

import in.sekharit.entities.UserMasterEntity;
import in.sekharit.repos.UserMasterRepo;
import in.sekharit.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Map;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		UserService userService = context.getBean(UserService.class);
		System.out.println("UserService : "+userService.getClass().getName());
		//userService.test();
		//userService.testFindByMethods();
		userService.testCustomQueries();

	}

}
