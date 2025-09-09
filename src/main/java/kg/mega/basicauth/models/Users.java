package kg.mega.basicauth.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Users {

    @Id
            @GeneratedValue
    Long id;
    @Column(unique = true, nullable = false)
    String login;
    @Column(nullable = false)
    String password;

}
