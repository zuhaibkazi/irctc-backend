package com.project.irctc;

import com.project.irctc.Entity.Roles;
import com.project.irctc.Repos.RoleRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.UUID;

@SpringBootApplication
public class IrctcBackendApplication implements CommandLineRunner {

	private static final Logger logger = LoggerFactory.getLogger(IrctcBackendApplication.class);

	public static void main(String[] args) {

		SpringApplication.run(IrctcBackendApplication.class, args);
	}

	@Autowired
private 	RoleRepo roleRepo;

	@Override
	public void run(String... args) throws Exception {

		logger.info("intializing roles");
		logger.warn("intializing roles");
		logger.debug("intializing roles");
		if (!roleRepo.existsByName("ROLE_ADMIN")){
			Roles adminRole = new Roles();
			adminRole.setName("ROLE_ADMIN");
			adminRole.setId(UUID.randomUUID().toString());
			roleRepo.save(adminRole);
		}

		if (!roleRepo.existsByName("ROLE_NORMAL")){
			Roles normalRole = new Roles();
			normalRole.setName("ROLE_NORMAL");
			normalRole.setId(UUID.randomUUID().toString());
			roleRepo.save(normalRole);
		}


	}
}
