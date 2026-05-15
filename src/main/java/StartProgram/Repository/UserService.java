package StartProgram.Repository;

import StartProgram.Model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User saveusers(User user);

    Optional<User> findByfirstEmail(String email);

    List<User> findAll();

    void printListUsers();

}
