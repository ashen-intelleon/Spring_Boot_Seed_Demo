
package intelleon.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import intelleon.example.demo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {}
