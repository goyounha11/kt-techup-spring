package com.kt.techup.ioc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class MemberService {
	private final GenericApplicationContext genericApplicationContext;

	public MemberService(GenericApplicationContext genericApplicationContext) {
		this.genericApplicationContext = genericApplicationContext;
	}

	@PostConstruct
	void init() {
		System.out.println("MemberService initialized");
		registerBean();
	}

	public void registerBean() {
		// 스프링에서는 빈으로 등록할 때 -> 클래스명을 기반으로 생성합니다.
		// JAVA에서 클래스명 파스칼 케이스
		// 스프링에서 빈으로 등록할 때는 카멜 케이스를 기반으로 생성합니다. Member -> member
		// member가 아니라 memBer
		var p1 = genericApplicationContext.getBean("p1");
		System.out.println("p1 = " + p1);
	}

	public void aspect() {
		System.out.println("Aspect method called");
		// 메서드들이 실행되는 시간을 한번 측정해볼까

	}

	@PreDestroy
	void destroy() {
		System.out.println("MemberService destroyed");
	}
}
