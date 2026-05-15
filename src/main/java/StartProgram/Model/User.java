package StartProgram.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String email;
    private String password;
    private String firstName; // Имя
    private String lastName;  // Фамилия
    private int coins;         // Монеты

    // Конструктор для регистрации (без имени/фамилии)
    public User(Integer id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.coins = 100; // Начальный баланс
    }

    // Пустой конструктор для JPA
    public User() {}

    // Геттеры и сеттеры (обязательно для JPA)
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getCoins() { return coins; }
    public void setCoins(int coins) { this.coins = coins; }
}
