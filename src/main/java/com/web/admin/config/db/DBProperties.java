package com.web.admin.config.db;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DBProperties {
	
	@Value("${spring.admin.datasource.username}")
	public String dbUserName;
	
	@Value("${spring.admin.datasource.password}")
	public String dbPassword;
	
	@Value("${spring.admin.datasource.url}")
	public String dbURL;
	
	@Value("${spring.admin.datasource.drivername}")
	public String dbDriver;
	
	@Value("${spring.admin.datasource.poolname}")
	public String poolName;
	
	@Value("${spring.admin.datasource.poolsize}")
	public int maxPoolSize;
	
	@Value("${spring.admin.datasource.minidle}")
	public int minIdle;
	
	@Value("${spring.admin.datasource.timeout}")
	public long connectionTimeout;
	
	@Value("${spring.admin.datasource.idletimeout}")
	public long idleTimeout;
}
