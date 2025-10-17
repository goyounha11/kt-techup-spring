package com.kt.techup.psa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


// DI(Dependency Injection) : 의존성 주입
// 1. 생성자 주입 - 이것만 쓰셈
// 2. 필드 주입 -> @Autowired , @Inject -> 테스트코드
// 3. setter 주입

// 구현체가 2개이상일 경우에는 하나를 골라줘야함
// @Qualifier
// @Primary
// 이름주입 --> 잘 모름
// PostgresqlConnectorImpl -> postgresqlConnectorImpl

// 이문제를 해결하는게 PSA -> Factory 패턴

@Service
public class UserServiceImpl {
	private final DBConnector dbConnector;

	public UserServiceImpl(DBConnector dbConnector) {
		this.dbConnector = dbConnector;
	}

	public void register() {
		dbConnector.connect();
		dbConnector.save();
		dbConnector.disconnect();
	}
}
