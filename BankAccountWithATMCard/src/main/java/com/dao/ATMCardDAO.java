package com.dao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.bean.ATMCard;
import com.bean.Account;
import com.repository.ATMCardRepository;
import com.repository.AccountRepository;


import com.bean.ATMCard;
@Component
public class ATMCardDAO {
	@Autowired
	private ATMCardRepository atmCardRepository;
	
	@Autowired
	private AccountRepository accountRepository;
	
	private static final Logger logger = LoggerFactory.getLogger(ATMCardDAO.class);
	
	public void issueATMCardToAccount(int accountNumber, ATMCard atmCardObjet) {
Account account = accountRepository.findById(accountNumber).orElse(null);
		
		if (account != null) {
			if (account.getAtmCard() == null) {
				atmCardObjet.setAccount(account);
				atmCardRepository.save(atmCardObjet);
				logger.info("ATM card successfully issued to account number " + accountNumber);
			} else {
				logger.error("ATM card not issued to account number " + accountNumber);
			}
		}
	}

}
