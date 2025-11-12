import java.sql.*;

public class DataInserter {
    public static class InputData {
        public String login;
        public String password;
    }
    
    private static final String DATABASE_PATH = "C:\\Users\\User\\Desktop\\code\\java\\bank\\data\\datatest.db";
    private static final String TABLE_NAME = "users";

    public static void main(String[] args) {
        // Добавляем данные без указания ID (если ID автоинкрементное)
        //Ищем запись с ID = 1
        findById(1);
        //addData("John Doe", 25);
        //addData("Jane Smith", 30);
        //addData("Bob Johnson", 35);
    }

    private static void addData(String name, int age) {
        Connection connection = null;
        try {
            Class.forName("org.sqlite.JDBC");
            String url = "jdbc:sqlite:" + DATABASE_PATH;
            connection = DriverManager.getConnection(url);
            
            // SQL запрос без указания ID (автоинкремент)
            String sql = "INSERT INTO " + TABLE_NAME + " (name, age) VALUES (?, ?)";
            
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            
            pstmt.executeUpdate();
            pstmt.close();
            
        } catch (Exception e) {
            // Ничего не выводим
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // Игнорируем
            }
        }
    }
    private static void findById(int id) {
        Connection connection = null;
        try {
            // Регистрируем драйвер
            Class.forName("org.sqlite.JDBC");
            
            // Подключаемся к базе данных
            String url = "jdbc:sqlite:" + DATABASE_PATH;
            connection = DriverManager.getConnection(url);
            
            // SQL запрос для поиска по ID
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE id = ?";
            
            // Подготавливаем запрос
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            // Выполняем запрос
            ResultSet rs = pstmt.executeQuery();
            
            // Получаем метаданные для названий колонок
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            // Выводим названия колонок
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(metaData.getColumnName(i));
                if (i < columnCount) {
                    System.out.print("\t | ");
                }
            }
            System.out.println();
            
            // Выводим разделитель
            for (int i = 1; i <= columnCount; i++) {
                System.out.print("--------");
                if (i < columnCount) {
                    System.out.print("-+-");
                }
            }
            System.out.println();
            
            // Выводим данные
            if (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i));
                    if (i < columnCount) {
                        System.out.print("\t | ");
                    }
                }
                System.out.println();
            } else {
                System.out.println("Запись с ID " + id + " не найдена");
            }
            
            // Закрываем соединения
            rs.close();
            pstmt.close();
            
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
    }
}



// import java.sql.*;

// public class DataFinder {
//     // Укажите путь к вашей базе данных
//     private static final String DATABASE_PATH = "C:\\Users\\User\\Desktop\\code\\java\\bank\\datatest.db";
    
//     // Укажите название таблицы
//     private static final String TABLE_NAME = "users"; // замените на вашу таблицу

//     public static void main(String[] args) {
//         // Ищем запись с ID = 1
//         findById(1);
//     }

    
// }