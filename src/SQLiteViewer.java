// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.io.File;
// import java.sql.*;
// import java.util.Vector;

// public class SQLiteViewer extends JFrame {
//     private JComboBox<String> tablesComboBox;
//     private JTable dataTable;
//     private DefaultTableModel tableModel;
//     private Connection connection;
//     private JLabel statusLabel;

//     public SQLiteViewer() {
//         initializeUI();
//     }

//     private void initializeUI() {
//         setTitle("SQLite Database Viewer - VSCode");
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setSize(1000, 700);
//         setLocationRelativeTo(null);

//         // Главная панель
//         JPanel mainPanel = new JPanel(new BorderLayout());

//         // Панель для открытия базы данных
//         JPanel openPanel = new JPanel(new FlowLayout());
//         JButton openButton = new JButton("Open Database");
//         JTextField dbPathField = new JTextField(30);
//         dbPathField.setEditable(false);
        
//         openButton.addActionListener(e -> openDatabase(dbPathField));
//         openPanel.add(new JLabel("Database:"));
//         openPanel.add(dbPathField);
//         openPanel.add(openButton);

//         // Панель для работы с таблицами
//         JPanel tablePanel = new JPanel(new FlowLayout());
//         tablesComboBox = new JComboBox<>();
//         JButton showTableButton = new JButton("Show Table");
//         JButton executeQueryButton = new JButton("Execute Query");
        
//         showTableButton.addActionListener(e -> showTableData());
//         executeQueryButton.addActionListener(e -> executeCustomQuery());
        
//         tablePanel.add(new JLabel("Tables:"));
//         tablePanel.add(tablesComboBox);
//         tablePanel.add(showTableButton);
//         tablePanel.add(executeQueryButton);

//         // Таблица для отображения данных
//         tableModel = new DefaultTableModel();
//         dataTable = new JTable(tableModel);
//         JScrollPane tableScrollPane = new JScrollPane(dataTable);

//         // Панель для статуса
//         statusLabel = new JLabel("Please open a database file");
//         JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
//         statusPanel.add(statusLabel);

//         // Собираем интерфейс
//         JPanel controlPanel = new JPanel(new GridLayout(2, 1));
//         controlPanel.add(openPanel);
//         controlPanel.add(tablePanel);

//         mainPanel.add(controlPanel, BorderLayout.NORTH);
//         mainPanel.add(tableScrollPane, BorderLayout.CENTER);
//         mainPanel.add(statusPanel, BorderLayout.SOUTH);

//         add(mainPanel);
//     }

//     private void openDatabase(JTextField pathField) {
//         JFileChooser fileChooser = new JFileChooser();
//         fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
//             "SQLite Databases", "db", "sqlite", "sqlite3"));
        
//         int result = fileChooser.showOpenDialog(this);
//         if (result == JFileChooser.APPROVE_OPTION) {
//             File selectedFile = fileChooser.getSelectedFile();
//             pathField.setText(selectedFile.getAbsolutePath());
            
//             try {
//                 if (connection != null) {
//                     connection.close();
//                 }
                
//                 // Подключаемся к базе данных
//                 String url = "jdbc:sqlite:" + selectedFile.getAbsolutePath();
//                 connection = DriverManager.getConnection(url);
                
//                 // Загружаем список таблиц
//                 loadTables();
//                 statusLabel.setText("Connected to: " + selectedFile.getName());
                
//             } catch (SQLException ex) {
//                 JOptionPane.showMessageDialog(this,
//                     "Error opening database: " + ex.getMessage(),
//                     "Database Error", JOptionPane.ERROR_MESSAGE);
//                 statusLabel.setText("Error opening database");
//             }
//         }
//     }

//     private void loadTables() {
//         tablesComboBox.removeAllItems();
        
//         try {
//             DatabaseMetaData metaData = connection.getMetaData();
//             ResultSet tables = metaData.getTables(null, null, null, new String[]{"TABLE"});
            
//             while (tables.next()) {
//                 String tableName = tables.getString("TABLE_NAME");
//                 tablesComboBox.addItem(tableName);
//             }
            
//             tables.close();
            
//         } catch (SQLException ex) {
//             JOptionPane.showMessageDialog(this,
//                 "Error loading tables: " + ex.getMessage(),
//                 "Error", JOptionPane.ERROR_MESSAGE);
//         }
//     }

//     private void showTableData() {
//         String selectedTable = (String) tablesComboBox.getSelectedItem();
//         if (selectedTable == null) {
//             JOptionPane.showMessageDialog(this,
//                 "Please select a table first",
//                 "No Table Selected", JOptionPane.WARNING_MESSAGE);
//             return;
//         }
        
//         executeQuery("SELECT * FROM " + selectedTable);
//     }

//     private void executeCustomQuery() {
//         String query = JOptionPane.showInputDialog(this,
//             "Enter SQL query:",
//             "Execute Query",
//             JOptionPane.QUESTION_MESSAGE);
            
//         if (query != null && !query.trim().isEmpty()) {
//             executeQuery(query);
//         }
//     }

//     private void executeQuery(String query) {
//         try (Statement stmt = connection.createStatement();
//              ResultSet rs = stmt.executeQuery(query)) {
            
//             // Получаем метаданные для заголовков столбцов
//             ResultSetMetaData metaData = rs.getMetaData();
//             int columnCount = metaData.getColumnCount();
            
//             // Создаем модель таблицы
//             Vector<String> columnNames = new Vector<>();
//             for (int i = 1; i <= columnCount; i++) {
//                 columnNames.add(metaData.getColumnName(i));
//             }
            
//             Vector<Vector<Object>> data = new Vector<>();
//             while (rs.next()) {
//                 Vector<Object> row = new Vector<>();
//                 for (int i = 1; i <= columnCount; i++) {
//                     row.add(rs.getObject(i));
//                 }
//                 data.add(row);
//             }
            
//             tableModel.setDataVector(data, columnNames);
//             statusLabel.setText("Rows loaded: " + data.size());
            
//         } catch (SQLException ex) {
//             JOptionPane.showMessageDialog(this,
//                 "Error executing query: " + ex.getMessage(),
//                 "Query Error", JOptionPane.ERROR_MESSAGE);
//             statusLabel.setText("Error executing query");
//         }
//     }

//     public static void main(String[] args) {
//         // Устанавливаем Look and Feel для лучшего внешнего вида
//         // try {
//         //     UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
//         // } catch (Exception e) {
//         //     e.printStackTrace();
//         // }
        
//         SwingUtilities.invokeLater(() -> {
//             new SQLiteViewer().setVisible(true);
//         });
//     }
// }











import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class SQLiteViewer extends JFrame {
    private JComboBox<String> tablesComboBox;
    private JTable dataTable;
    private DefaultTableModel tableModel;
    private Connection connection;
    private JLabel statusLabel;

    // Укажите путь к вашей базе данных здесь
    private static final String DATABASE_PATH = "C:\\Users\\User\\Desktop\\code\\java\\bank\\data\\datatest.db";

    public SQLiteViewer() {
        initializeUI();
        connectToDatabase(); // Автоподключение при создании окна
    }

    private void initializeUI() {
        setTitle("SQLite Database Viewer - Fixed Database");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Главная панель
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Панель информации о базе данных
        JPanel infoPanel = new JPanel(new FlowLayout());
        JLabel dbInfoLabel = new JLabel("Database: " + DATABASE_PATH);
        infoPanel.add(dbInfoLabel);

        // Панель для работы с таблицами
        JPanel tablePanel = new JPanel(new FlowLayout());
        tablesComboBox = new JComboBox<>();
        JButton showTableButton = new JButton("Show Table");
        JButton executeQueryButton = new JButton("Execute Query");
        JButton refreshButton = new JButton("Refresh Tables");
        
        showTableButton.addActionListener(e -> showTableData());
        executeQueryButton.addActionListener(e -> executeCustomQuery());
        refreshButton.addActionListener(e -> loadTables());
        
        tablePanel.add(new JLabel("Tables:"));
        tablePanel.add(tablesComboBox);
        tablePanel.add(showTableButton);
        tablePanel.add(executeQueryButton);
        tablePanel.add(refreshButton);

        // Таблица для отображения данных
        tableModel = new DefaultTableModel();
        dataTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(dataTable);

        // Панель для статуса
        statusLabel = new JLabel("Initializing...");
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.add(statusLabel);

        // Собираем интерфейс
        JPanel controlPanel = new JPanel(new GridLayout(2, 1));
        controlPanel.add(infoPanel);
        controlPanel.add(tablePanel);

        mainPanel.add(controlPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void connectToDatabase() {
        try {
            // Явно регистрируем драйвер
            try {
                Class.forName("org.sqlite.JDBC");
            } catch (ClassNotFoundException e) {
                throw new SQLException("SQLite JDBC driver not found", e);
            }
            
            // Подключаемся к указанной базе данных
            String url = "jdbc:sqlite:" + DATABASE_PATH;
            connection = DriverManager.getConnection(url);
            
            // Загружаем список таблиц
            loadTables();
            statusLabel.setText("Connected to database successfully");
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Error opening database: " + ex.getMessage() + 
                "\nPath: " + DATABASE_PATH,
                "Database Error", JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Error connecting to database");
        }
    }

    private void loadTables() {
        if (connection == null) {
            statusLabel.setText("No database connection");
            return;
        }
        
        tablesComboBox.removeAllItems();
        
        try {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet tables = metaData.getTables(null, null, null, new String[]{"TABLE"});
            
            int tableCount = 0;
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                tablesComboBox.addItem(tableName);
                tableCount++;
            }
            
            tables.close();
            statusLabel.setText("Loaded " + tableCount + " tables");
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Error loading tables: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Error loading tables");
        }
    }

    private void showTableData() {
        String selectedTable = (String) tablesComboBox.getSelectedItem();
        if (selectedTable == null) {
            JOptionPane.showMessageDialog(this,
                "Please select a table first",
                "No Table Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        executeQuery("SELECT * FROM " + selectedTable);
    }

    private void executeCustomQuery() {
        String query = JOptionPane.showInputDialog(this,
            "Enter SQL query:",
            "Execute Query",
            JOptionPane.QUESTION_MESSAGE);
            
        if (query != null && !query.trim().isEmpty()) {
            executeQuery(query);
        }
    }

    private void executeQuery(String query) {
        if (connection == null) {
            JOptionPane.showMessageDialog(this,
                "No database connection",
                "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            // Получаем метаданные для заголовков столбцов
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            // Создаем модель таблицы
            Vector<String> columnNames = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }
            
            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }
            
            tableModel.setDataVector(data, columnNames);
            statusLabel.setText("Rows loaded: " + data.size());
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Error executing query: " + ex.getMessage(),
                "Query Error", JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Error executing query");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SQLiteViewer().setVisible(true);
        });
    }
}