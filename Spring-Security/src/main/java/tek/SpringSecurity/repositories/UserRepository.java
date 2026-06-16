package tek.SpringSecurity.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tek.SpringSecurity.entites.AppUser;



@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {

	Optional<AppUser>  findByUsername(String username);
}
