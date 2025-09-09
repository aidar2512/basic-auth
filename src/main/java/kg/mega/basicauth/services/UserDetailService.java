package kg.mega.basicauth.services;

import kg.mega.basicauth.models.Users;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserDetailService extends UserDetailsService {
    void save(Users users);
}
