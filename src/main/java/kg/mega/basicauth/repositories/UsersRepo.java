package kg.mega.basicauth.repositories;

import kg.mega.basicauth.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepo extends JpaRepository<Users, Long> {

    Users findByLogin(String Login);

}
