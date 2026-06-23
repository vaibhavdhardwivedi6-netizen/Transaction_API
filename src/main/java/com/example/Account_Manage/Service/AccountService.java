package com.example.Account_Manage.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Account_Manage.Entity.Account;
import com.example.Account_Manage.Entity.Transfer;
import com.example.Account_Manage.Reposetry.Reposetry;

@Service
public class AccountService {

	@Autowired
	private Reposetry repo;

	public Account save(Account ac) {
		return repo.save(ac);
	}

	public List<Account> readAll() {
		return repo.findAll();
	}

	public Account findOne(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found..."));
	}

	public Account deposite(Long id, Double ammount) {
		Account ac = repo.findById(id).orElseThrow(() -> new RuntimeException("something Went Wrong.."));
		ac.setBalance(ac.getBalance() + ammount);
		return repo.save(ac);
	}

	public Account Withdrawal(Long id, Double ammount) {
		Account ac = repo.findById(id).orElseThrow(() -> new RuntimeException("something Went Wrong.."));
		ac.setBalance(ac.getBalance() - ammount);
		return repo.save(ac);
	}

	@Transactional
	public String transfer(Transfer tr) {
		Account from = repo.findById(tr.from()).orElseThrow(() -> new RuntimeException("something Went Wrong.."));
		Account to = repo.findById(tr.to()).orElseThrow(() -> new RuntimeException("something Went Wrong.."));

		if (from.getBalance() > tr.ammount()) {
			from.setBalance(from.getBalance() - tr.ammount());
			to.setBalance(to.getBalance() + tr.ammount());

			repo.save(from);
			repo.save(to);
		}

		else {
			throw new RuntimeException("Insfuccient Balancee!!");
		}
		return "Transaction Success..";
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}

	public Account update(Long id, Account ac) {
		return repo.findById(id).map(a -> {
			a.setName(ac.getName());
			a.setBalance(ac.getBalance());
			return repo.save(a);
		}).orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
	}
}
