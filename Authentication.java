import java.sql.*;

public class Authentication {
    // Укажите путь к вашей базе данных
    private static final String DATABASE_PATH = "C:\\Users\\User\\Desktop\\code\\java\\bank\\data\\datatest.db";
    
    // Укажите название таблицы
    private static final String TABLE_NAME = "log"; // замените на вашу таблицу

    public static void main(String[] args) {
            // Пример поиска по умолчанию
            findByName("ivan.ivanov", "hashed_password_1");
    }

    private static boolean findByName(String login, String password) {
        Connection connection = null;
        try {
            // Регистрируем драйвер
            Class.forName("org.sqlite.JDBC");
            
            // Подключаемся к базе данных
            String url = "jdbc:sqlite:" + DATABASE_PATH;
            connection = DriverManager.getConnection(url);
            
            // SQL запрос для поиска по имени
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE login = ? and password = ?";
            
            // Подготавливаем запрос
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, login);
            pstmt.setString(2, password);
            
            // Выполняем запрос
            ResultSet rs = pstmt.executeQuery();
            
            // Выводим все найденные записи
            boolean found = false;
            if (rs.next()){
                found = true;
                System.out.print(rs.getString(2));
            }
            
            if (!found) {
                System.out.println("Записи с именем '" + login + "' не найдены");
            }
            
            // Закрываем соединения
            rs.close();
            pstmt.close();
            return found;
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.out.println("Ошибка при закрытии соединения: " + e.getMessage());
            }
        }
       return false;
    }
}