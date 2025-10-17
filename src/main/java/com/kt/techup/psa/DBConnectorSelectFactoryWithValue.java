package com.kt.techup.psa;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

// @Configuration
// public class DBConnectorSelectFactoryWithValue {
// 	// SpringEL
// 	@Value("${db.select}")
// 	private String select;
//
// 	public DBConnector dbConnector() {
// 		if ("mysql".equalsIgnoreCase(select)) {
// 			return new MysqlConnectorImpl();
// 		} else if ("postgresql".equalsIgnoreCase(select)) {
// 			return new PostgresqlConnectorImpl();
// 		} else {
// 			throw new IllegalArgumentException("Unknown DB select value: " + select);
// 		}
// 	}
// }
