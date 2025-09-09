package kg.mega.basicauth.services.impl;

import kg.mega.basicauth.models.Users;
import kg.mega.basicauth.repositories.UsersRepo;
import kg.mega.basicauth.services.UserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailServiceImpl implements UserDetailService {

    @Autowired
    private UsersRepo usersRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users =  usersRepo.findByLogin(username);

        if(users == null){
            throw new UsernameNotFoundException("User not found");
        }

        List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("user"));
        return new User(users.getLogin(), users.getPassword(), authorities);
    }

    @Override
    public void save(Users users) {
        usersRepo.save(users);
    }
}
