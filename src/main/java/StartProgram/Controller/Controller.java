package StartProgram.Controller;

import StartProgram.Model.User;
import StartProgram.Repository.UserService;
import StartProgram.ServicePackage.ServieClass;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.NOPLogger;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@RestController
public class Controller {

    Logger logger = LoggerFactory.getLogger(Controller.class);
    private final ServieClass service;

    private final static String EMAILL = "dehup182022@yandex.ru";


    public Controller(ServieClass service) {
        this.service = service;
    }

    @GetMapping("/DarkSite")
    public ResponseEntity<Resource> serverStaticHtml(HttpServletRequest request){


        Resource resource = null;

        String ipAddress= request.getRemoteAddr();
        System.out.println("Адресс подключаемого: "+ipAddress);
        try {

            resource = new UrlResource(getClass().getResource("/static/web.html").toURI());

            service.printListUsers();
            return ResponseEntity.ok(resource);


        } catch (URISyntaxException | MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/bdInfo")
    public List<User> getBdInfo(){

        return service.findAll();
    }

    @GetMapping("/favicon.png")
    public ResponseEntity<Resource> requestFaviconHtml(HttpServletRequest request){

        Resource resource = null;

        try {

            resource = new UrlResource(getClass().getResource("/static/favicon.png").toURI());

            return ResponseEntity.ok(resource);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/web.html/register/")
    public String registerUsers(@RequestParam("email") String email,@RequestParam("password") String password){

        Optional<User> checkEmail = service.findByfirstEmail(email);

        if(checkEmail.isPresent()) {

            return "Пользователь с таким email , уже существует";
        }
        else{


            // Отправка кода на почту:

            User user = new  User(null,email,password);

            service.saveusers(user);

            logger.info("Id: "+user.getId());
            logger.info("Почта: "+user.getEmail());
            logger.info("Пароль: "+user.getPassword());
            return "Данные получены:";
        }
    }

    @PostMapping("/web.html/login/")
    public String loginUser(@RequestParam("email") String email,
                            @RequestParam("password") String password) {

        Optional<User> userOpt = service.findByfirstEmail(email);

        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            // Успешная авторизация (в реальном проекте сравнивай хэши!)
            return "Успешный вход для пользователя: " + email;
        } else {
            return "Неверный email или пароль";
        }
    }

    public static void email(){

        // Генерация пароля:

        Random random = new Random();

        StringBuilder stringBuilder = new StringBuilder();

        for(int i = 0;i<8;i++){

            int number = random.nextInt(1,10);

            stringBuilder.append(number);
        }

        System.out.println(stringBuilder.toString());
    }
}
