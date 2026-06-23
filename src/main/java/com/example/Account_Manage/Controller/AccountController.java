package com.example.Account_Manage.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Account_Manage.Entity.Account;
import com.example.Account_Manage.Entity.Transfer;
import com.example.Account_Manage.Service.AccountService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/account")
@AllArgsConstructor
public class AccountController {

	private AccountService service;
	
	
	@PostMapping
	public Account save(@RequestBody Account ac) {
		return service.save(ac);
	}
	
	@GetMapping
	public List<Account> readAll(){
		return service.readAll();
	}
	
	@GetMapping("/{id}")
	public Account readOne(@PathVariable Long id) {
		return service.findOne(id);
	}
	
	@PostMapping("/transfer")
	public String transfer(@RequestBody Transfer tr) {
		return service.transfer(tr);
	}
	
	@PostMapping("/deposite")
	public Account deposite(@PathVariable Long id ,@RequestBody Double ammont) {
		return	service.deposite(id, ammont);
	}
	
	@PostMapping("/withdrawal")
	public Account Withdrawal(@PathVariable Long id ,@RequestBody Double ammont) {
		return	service.Withdrawal(id, ammont);
	}

	@PutMapping("/{id}")
	public Account update(@PathVariable Long id ,@RequestBody Account ac) {
		return service.update(id, ac);
	}
	
	@DeleteMapping("/{id}")
	public void delete(Long id) {
		service.delete(id);
	}
	
}
