package com.kt.techup.psa;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
public class PostgresqlConnectorImpl implements DBConnector {
	@Override
	public void connect() {
		System.out.println("Postgresql DB connected");
	}

	@Override
	public void save() {
		System.out.println("Postgresql DB saved");
	}

	@Override
	public void disconnect() {
		System.out.println("Postgresql DB disconnected");
	}
}
