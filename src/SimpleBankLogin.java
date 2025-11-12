import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.sql.*;


class Window {
    
    public static class InputData {
        public String login;
        public String password;
        public boolean close;
        public String role;
        
        public InputData() {
            this.login = "";
            this.password = "";
            this.close = false;
            this.role = "";
        }
    }
    
    public static InputData showInputWindow(String err) {
        final InputData data = new InputData();
        final JFrame frame = new JFrame("Вход");
        
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(350, 200);
        frame.setLayout(new GridLayout(4, 2, 5, 5));
        
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JButton saveButton = new JButton("Ввод");
        JButton closeButton = new JButton("Отмена");
        
        saveButton.addActionListener(e -> {
            data.login = field1.getText();
            data.password = field2.getText();
            frame.dispose();
        });
        
        closeButton.addActionListener(e -> {
            frame.dispose();
            data.close = true;
        });
        
        frame.add(new JLabel("Login:"));
        frame.add(field1);
        frame.add(new JLabel("Password:"));
        frame.add(field2);
        frame.add(saveButton);
        frame.add(closeButton);
        frame.add(new JLabel(err));

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        while (frame.isVisible()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
        
        return data;
    }
}


class Window_user {
    public static void showInputWindow(JFrame frame) {
        
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLayout(new GridLayout(4, 2, 5, 5));
    
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JButton saveButton = new JButton("Ввод");
        JButton closeButton = new JButton("Отмена");

        saveButton.addActionListener(e -> {
            frame.dispose();
        });

        closeButton.addActionListener(e -> {
            frame.dispose();
        });
        
        frame.add(new JLabel("Login:"));
        frame.add(field1);
        frame.add(new JLabel("Password:"));
        frame.add(field2);
        frame.add(saveButton);
        frame.add(closeButton);
        frame.add(new JLabel());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        // Ждем, пока окно закроется
        while (frame.isVisible()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
        
    }
}



class Authentication {
    private static final String DATABASE_PATH = "C:\\Users\\User\\Desktop\\code\\java\\bank\\data\\datatest.db";
    
    private static final String TABLE_NAME = "log";


    public static Window.InputData findByName(String login, String password) {
        Connection connection = null;
        Window.InputData ret = new Window.InputData();
        try {
            Class.forName("org.sqlite.JDBC");

            String url = "jdbc:sqlite:" + DATABASE_PATH;
            connection = DriverManager.getConnection(url);

            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE login = ? and password = ?";

            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, login);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()){
                ret.close = true;
                ret.role = rs.getString(4);
                ret.login = rs.getString(2);
                ret.password = rs.getString(3);
            }
            
            // Закрываем соединения
            rs.close();
            pstmt.close();
            return ret;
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
        return ret;
    }
}

class Person {
    private int age;
    private String name, surname, gender;

    public Person(String name, String surname, String gender, int age) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public String getSername() {
        return surname;
    }
    public String getGender() {
        return gender;
    }
    public int getAge() {
        return age;
    }
    void show() {
        System.out.println("Имя "+ name +"\nФамилия "+ surname +"\nВозраст "+ age +"\nПол " + gender);
    }
}

class Customer extends Person {
    private int balance;
    public Customer(String name, String surname, String gender, int age, int balance) {
        super(name, gender, gender, age);
        this.balance = balance;
    }
    void show() {
        System.out.println("Имя "+ getName() +"\nФамилия "+ getSername() +"\nВозраст "+ getAge() +"\nПол " + getGender() +"\nБаланс " + balance);
    }
}
 

public class SimpleBankLogin extends JFrame {
    public static void main(String[] args) {

        Window.InputData result = Window.showInputWindow("");
        
        result = Authentication.findByName(result.login, result.password);
        
        if (result.close) {
            System.out.println("Успешно вошли");
            System.out.println(result.role);
        } else {
            System.out.println("Не верный логин или пароль");
            int count = 0;
            while (count < 3 & !result.close){
                result = Window.showInputWindow("Не верный логин или пароль");
                result = Authentication.findByName(result.login, result.password);
                if (result.close){
                    System.out.println("Успешно вошли");
                    break;
                } else {
                    count++;
                }
            }
        }
        if (result.close) {
            if ("user".equals(result.role)){
                final JFrame frame = new JFrame("User");
                Window_user.showInputWindow(frame);
            }

        }  
    }
}