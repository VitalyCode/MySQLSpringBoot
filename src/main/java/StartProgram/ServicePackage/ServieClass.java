package StartProgram.ServicePackage;

// StartProgram/ServicePackage/ServieClass.java

import StartProgram.Model.User;
import StartProgram.Repository.UserRepository;
import StartProgram.Repository.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServieClass implements UserService {

    private final UserRepository userRepository;
    private static final Logger logger = LoggerFactory.getLogger(ServieClass.class);

    // Убираем поле listBdUsers, оно больше не нужно
    // private List<User> listBdUsers = new ArrayList<>();

    @Autowired
    public ServieClass(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public User saveusers(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findByfirstEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public List<User> findAll() {

        // 1. Загружаем данные из базы
        List<User> usersFromDb = userRepository.findAll();

        // 2. Выводим данные в консоль и лог СРАЗУ после загрузки
        for (User user : usersFromDb) {
            System.out.println("ID: " + user.getId());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Password: " + user.getPassword());

            logger.info("ID: " + user.getId());
            logger.info("Email: " + user.getEmail());
            logger.info("Password: " + user.getPassword());
        }

        // 3. Возвращаем результат для контроллера
        return usersFromDb;
    }

    @Override
    public void printListUsers() {

        // 1. Загружаем данные из базы
        List<User> usersFromDb = userRepository.findAll();

        // 2. Выводим данные в консоль и лог СРАЗУ после загрузки
        for (User user : usersFromDb) {
            System.out.println("ID: " + user.getId());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Password: " + user.getPassword());

            logger.info("ID: " + user.getId());
            logger.info("Email: " + user.getEmail());
            logger.info("Password: " + user.getPassword());
        }
    }
}
