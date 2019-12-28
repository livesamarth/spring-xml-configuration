package com.jfs.service;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;

import com.jfs.model.Customer;
import com.jfs.repository.CustomerRepository;
public class CustomerServiceImpl implements CustomerService {
	
	private CustomerRepository cr; //byType
	public void setCr(CustomerRepository cr) {
		System.out.println("Autowiring by name");
		this.cr = cr;
	}
	@Override
	public ArrayList<Customer> findAll() {
		return cr.findAll();
	}
	public CustomerServiceImpl(CustomerRepository customerRepository)
	{
		System.out.println("Autowiring by constructor");
		this.cr = customerRepository;
	}
	public CustomerServiceImpl()
	{
		
	}
}