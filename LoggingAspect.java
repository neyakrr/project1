package p1;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;



@Aspect
@Component
public class LoggingAspect {
	private static final Logger logger = (Logger) LoggerFactory.getLogger(LoggingAspect.class);
	@After("execution(* p1.BankService.transferMoney(..))")
	public void afterTransfer()
	{
		System.out.println("Transaction log saved");
		logger.info("Transaction completed and logged successfully.");
	}

}
