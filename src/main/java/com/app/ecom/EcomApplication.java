package com.app.ecom;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SpringBootApplication
public class EcomApplication {
	public static void main(String[] args) throws SQLException {
//		Connection conn = DriverManager.getConnection(
//				"jdbc:postgresql://localhost:5432/ecomdb",
//				"embarkx",
//				"embarkx"
//		);
//		System.out.println("line 13 " + conn.createStatement().executeQuery("SHOW TIMEZONE").getString(1));
		SpringApplication.run(EcomApplication.class, args);
	}
}
