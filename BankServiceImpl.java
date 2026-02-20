package p1;

import org.springframework.stereotype.Component;

@Component
public class BankServiceImpl implements BankService{
	
	@Override
	public void transferMoney() {
		System.out.println("Money transferred successfully");
	}

}
