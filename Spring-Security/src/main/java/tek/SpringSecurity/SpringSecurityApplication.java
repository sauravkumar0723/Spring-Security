package tek.SpringSecurity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.security.crypto.password.PasswordEncoder;

import tek.SpringSecurity.entites.AppUser;
import tek.SpringSecurity.repositories.UserRepository;


@SpringBootApplication
public class SpringSecurityApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringSecurityApplication.class, args);
		// get bean
		UserRepository userRepo = ctx.getBean(UserRepository.class);
		PasswordEncoder encoder = ctx.getBean(PasswordEncoder.class);
		
		// admin member exist or not
		if (userRepo.findByUsername("admin").isEmpty()) {
			// admin
			// admin123
			//insert
			AppUser appUser = new AppUser();
			appUser.setUsername("admin");
			appUser.setPassword(encoder.encode("admin123"));
			appUser.setRole("ROLE_ADMIN");
			userRepo.save(appUser);
			System.out.println("ADMIN INSERTED");
			
		} else {
			System.out.println("ADMIN ALREADY EXISTS");
		}
		
		// MEMBER
		if (userRepo.findByUsername("member").isEmpty()) {
			// MEMBER
			// MEMBER23
			//insert
			AppUser appUser = new AppUser();
			appUser.setUsername("member");
			appUser.setPassword(encoder.encode("member123"));
			appUser.setRole("ROLE_MEMBER");
			userRepo.save(appUser);
			System.out.println("MEMBER INSERTED");
			
		} else {
			System.out.println("MEMBER ALREADY EXISTS");
		}
	}

}
