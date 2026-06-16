package tek.SpringSecurity.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import tek.SpringSecurity.entites.AppUser;
import tek.SpringSecurity.repositories.UserRepository;

@Service
public class MyUserDetailsService implements UserDetailsService {
	
	@Autowired
	private UserRepository userRepository;

	@Override          //call by Spring Security  -> loadUserByUsername --> data fetch purpose --> UserDetailObject
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Optional<AppUser> opUser = userRepository.findByUsername(username);
		// if present user then get opUser
		AppUser appUser=null;
		if(opUser.isPresent()) {
			appUser=opUser.get();
		}
		else {
			throw new UsernameNotFoundException("User Not Found");
		}
		
		UserDetails userDetails = User
				.builder()
				.username(appUser.getUsername())
				.password(appUser.getPassword()) // ROLE_ADMIN
				.roles(appUser.getRole().replace("ROLE_", ""))
				.build();
				
				return userDetails;
	}

}
