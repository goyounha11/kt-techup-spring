package com.kt.techup.ioc;

import org.springframework.context.support.GenericApplicationContext;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class AService {
	private final GenericApplicationContext genericApplicationContext;

	public AService(GenericApplicationContext genericApplicationContext) {
		this.genericApplicationContext = genericApplicationContext;
	}

	@PostConstruct
	void init() {
		System.out.println("AService initialized");
		test();
	}

	public void test() {
		genericApplicationContext.registerBean("p1", Person.class);
	}

}
