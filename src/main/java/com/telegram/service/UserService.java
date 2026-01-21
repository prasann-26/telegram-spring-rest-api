package com.telegram.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telegram.entity.ProductEntity;
import com.telegram.entity.UserEntity;
import com.telegram.pojo.ProductPojo;
import com.telegram.pojo.UserPojo;
import com.telegram.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	UserRepository userRepository;

	public String saveUser(UserPojo userPojo) {

		String generatePassword = generatePassword();

		System.out.println("UserService.saveUser()....." + userPojo.getUserName());
		UserEntity userEntity = new UserEntity();

		userEntity.setEmail(userPojo.getEmail());
		userEntity.setUserName(userPojo.getUserName());
		userEntity.setPassword(generatePassword);

		userRepository.saveUser(userEntity);

		return generatePassword;
	}

	public String generatePassword() {

		String password = "PWD" + (int) (Math.random() * 10000);
		return password;
	}

	public boolean login(String userName, String password) {
		UserEntity user = userRepository.getUserByUserName(userName);

		if (user == null) {
			return false; // here User not found
		}
		if (user.getPassword().equals(password)) {
			return true; // here login successful.
		}

		return false;
	}

	public ProductEntity createProduct(ProductPojo productPojo) {

		ProductEntity existingProduct = userRepository.getProductByName(productPojo.getProductName());

		if (existingProduct != null) {
			return null; // here if product already exists
		}

		ProductEntity productEntity = new ProductEntity();
		productEntity.setProductName(productPojo.getProductName());
		productEntity.setProductPrice(productPojo.getProductPrice());
		productEntity.setProductCategory(productPojo.getProductCategory());
		productEntity.setProductDescription(productPojo.getProductDescription());

		userRepository.saveProduct(productEntity);

		return productEntity;
	}

	public ProductEntity searchProduct(String productName) {
		return userRepository.getProductByName(productName);
	}

}
