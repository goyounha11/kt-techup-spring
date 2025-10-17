package com.kt.techup.psa;

public class PSAMain {
	public static void main(String[] args) {
		// PSA => Portable Service Abstract
		// 간편한 서비스 추상화

		// 추상화 -> 인터페이스로 되어있고,
		// 구현체가 여러개 있을 수 있음

		// AService -> AServiceImpl1, AServiceImpl2, ...
		// RDBMS -> MySQL, PostgreSQL, MSSQL, Oracle, MariaDB, H2
		// NOSQL -> MongoDB, Redis, ElasticSearch

		// 우리가 코드로 구현해보자
		// MysqlServiceImpl, PostgreServiceImpl, MSSqlServiceImpl
		// 우리가 mysql을 쓰고있음 -> postgre로 바꿔야함

		// MemberService과 같은 서비스 에서는 MysqlServiceImpl을 쓰고있음
		// postgre로 바꿔야함

		// 사용할 일은 너무나도 많음
		// @Transactional => 어떤DB를 쓰던 트랜잭션을 보장해주는 어노테이션
		// @Cacheable => 어떤 캐시를 쓰던 캐시를 보장해주는 어노테이션
		// mailSender => JavaMailSenderImpl, AwsSesMailSenderImpl
	}
}
