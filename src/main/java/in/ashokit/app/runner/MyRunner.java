package in.ashokit.app.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String usersQuery = "INSERT INTO USERS(USERNAME, PASSWORD, ENABLED) VALUES (?, ?, ?)";
        String authoritiesQuery = "INSERT INTO AUTHORITIES(USERNAME, AUTHORITY) VALUES (?, ?)";

        jdbcTemplate.update(usersQuery, "John", encoder.encode("john@123"), true);
        jdbcTemplate.update(usersQuery, "Allen", encoder.encode("allen@123"), false);
        jdbcTemplate.update(usersQuery, "Mark", encoder.encode("mark@123"), true);

        jdbcTemplate.update(authoritiesQuery, "John", "ROLE_ADMIN");
        jdbcTemplate.update(authoritiesQuery, "Allen", "ROLE_ADMIN");
        jdbcTemplate.update(authoritiesQuery, "Mark", "ROLE_USER");

    }
}
