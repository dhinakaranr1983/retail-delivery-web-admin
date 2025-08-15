package com.web.admin.config.db;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import com.zaxxer.hikari.HikariDataSource;

import jakarta.persistence.EntityManagerFactory;

@Configuration
public class DBConfig {
	
	@Autowired
	DBProperties dbProperties;
	
	@Primary @Bean(name = "serviceDataSource") 
	public DataSource serviceDataSource() {
		HikariDataSource hikariDataSource = new HikariDataSource(); 
		hikariDataSource.setUsername(dbProperties.dbUserName);  
		hikariDataSource.setPassword(dbProperties.dbPassword); 
		hikariDataSource.setJdbcUrl(dbProperties.dbURL); 
		hikariDataSource.setDriverClassName(dbProperties.dbDriver); 
		hikariDataSource.setPoolName(dbProperties.poolName);
		hikariDataSource.setMaximumPoolSize(dbProperties.maxPoolSize);
		hikariDataSource.setMinimumIdle(dbProperties.minIdle);
		hikariDataSource.setConnectionTimeout(dbProperties.connectionTimeout);
		hikariDataSource.setIdleTimeout(dbProperties.idleTimeout); 
		return hikariDataSource; 
	}

	@Primary
	@Bean(name = "entityManagerFactory")
	public LocalContainerEntityManagerFactoryBean entityManagerFactory(EntityManagerFactoryBuilder builder,
			@Qualifier("serviceDataSource") DataSource dataSource) {
		return builder.dataSource(dataSource).packages("com.web.admin.entity").persistenceUnit("web-admin")
				.build();
	}

	@Primary
	@Bean(name = "transactionManager")
	public PlatformTransactionManager transactionManager(
			@Qualifier("entityManagerFactory") EntityManagerFactory entityManagerFactory) {
		return new JpaTransactionManager(entityManagerFactory);
	}
}
