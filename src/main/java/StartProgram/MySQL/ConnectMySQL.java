package StartProgram.MySQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectMySQL {

    // Адрес к базе данных
    private final static String URL = "jdbc:mysql://localhost:3306/testmysql";

    // Логин к базе данных
    private final static String LOGIN = "root";

    // Пароль к базе данных
    private final static String PASSWORD = "9bbexeb5675";

    // Метод для подключения:
    public Connection connect(){

        Connection connection = null;
        try {

            connection = DriverManager.getConnection(URL,LOGIN,PASSWORD);
            if(connection!=null){

                System.out.println("Успешное подключение к базе данных");

                return connection;
            }
            else{

                throw new SQLException("Ошибка в подключении к базе данных(");
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // метод для создание таблицы:
    public void createTableThisBD(Connection connection,String request){

        try(Statement statement = connection.createStatement()){

            int i = statement.executeUpdate(request);
            // Проверка на отправку запроса!
            if(i>0){

                System.out.println("Таблица успешно создана, проверьте таблицу:");
            }
            else{

                System.out.println("Таблица не создана!!!");
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
