package com.kt.techup.psa;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
public class MysqlConnectorImpl implements DBConnector {
	@Override
	public void connect() {
		System.out.println("MySQL DB connected");
	}

	@Override
	public void save() {
		System.out.println("MySQL DB saved");
	}

	@Override
	public void disconnect() {
		System.out.println("MySQL DB disconnected");
	}
}
