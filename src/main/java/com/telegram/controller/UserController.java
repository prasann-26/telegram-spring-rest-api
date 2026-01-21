package com.telegram.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telegram.entity.ProductEntity;
import com.telegram.pojo.LoginPojo;
import com.telegram.pojo.ProductPojo;
import com.telegram.pojo.UserPojo;
import com.telegram.service.UserService;

@RestController
public class UserController {

	@Autowired
	UserService userService;

	@PostMapping("generateId")
	public String saveUser(@RequestBody UserPojo userPojo) {
		System.out.println("UserController.saveUser()...." + userPojo.getEmail());
		String pwd = userService.saveUser(userPojo);
		return "User created successfully " + pwd;

	}

	@PostMapping("login")
	public String login(@RequestBody LoginPojo loginPojo) {

		String userName = loginPojo.getUserName();
		String password = loginPojo.getPassword();

		boolean success = userService.login(userName, password);

		if (success) {
			return "Login Successful";
		} else {
			return "Invalid user name or password";
		}
		// this is if else (if login ,show login
		// successful, if login failed , show
		// invalid user name or password)
	}

	@PostMapping("products")
	public String createProduct(@RequestBody ProductPojo productPojo) {
		ProductEntity product = userService.createProduct(productPojo);
		if (product == null) {
			return "product already exists";
		}
		return "product created succfully";
	}

	@PostMapping("getProduct")
	public Object searchProduct(@RequestBody ProductPojo productPojo) {

		String productName = productPojo.getProductName();

		ProductEntity product = userService.searchProduct(productName);

		if (product == null) {
			return "product not found";
		}
		return product;
	}
}
