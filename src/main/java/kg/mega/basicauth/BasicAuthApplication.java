package kg.mega.basicauth;

import kg.mega.basicauth.models.Users;
import kg.mega.basicauth.services.UserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BasicAuthApplication implements CommandLineRunner {

    @Autowired
    private UserDetailService userDetailService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(BasicAuthApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Users users = new Users();
        users.setLogin("user1");
        users.setPassword(passwordEncoder.encode("12345"));

        userDetailService.save(users);
    }
}
