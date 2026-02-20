package p1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		System.out.println(org.slf4j.LoggerFactory.getILoggerFactory().getClass());
		BankService bankService = context.getBean(BankService.class);
		bankService.transferMoney();

	}

}
