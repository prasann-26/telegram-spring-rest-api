package com.telegram.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.telegram.entity.ProductEntity;
import com.telegram.entity.UserEntity;

@Repository
public class UserRepository {

	@Autowired
	private SessionFactory sessionfactory;

	// Create Operation : Saves user data into database..
	public void saveUser(UserEntity userEntity) {
		Session session = sessionfactory.openSession();
		Transaction txn = session.beginTransaction();
		session.save(userEntity);
		txn.commit();
		session.close();
	}

	public UserEntity getUserByUserName(String userName) {
		Session session = sessionfactory.openSession();

		UserEntity user = session.createQuery("from UserEntity where userName =: userName", UserEntity.class)
				.setParameter("userName", userName).uniqueResult();
		session.close();
		return user;
	}

	public void saveProduct(ProductEntity product) {
		Session session = sessionfactory.openSession();
		Transaction txn = session.beginTransaction();
		session.save(product);
		txn.commit();
		session.close();
	}

	public ProductEntity getProductByName(String productName) {
		Session session = sessionfactory.openSession();
		Transaction txn = session.beginTransaction();

		ProductEntity response = session
				.createQuery("from ProductEntity where productName =: productName", ProductEntity.class)
				.setParameter("productName", productName).uniqueResult();

		session.close();
		return response;
	}

}
