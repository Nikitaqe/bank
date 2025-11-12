import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.metal.MetalBorders.PaletteBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class HintTextField extends JTextField implements FocusListener {
    private final String hint;
    private boolean showingHint;

    public HintTextField(final String hint) {
        super(hint);
        this.hint = hint;
        this.showingHint = true;
        super.addFocusListener(this);
        // Устанавливаем цвет подсказки
        setForeground(Color.GRAY);
    }

    @Override
    public void focusGained(FocusEvent e) {
        if (this.getText().isEmpty()) {
            super.setText("");
            showingHint = false;
            setForeground(Color.BLACK);
        }
    }

    @Override
    public void focusLost(FocusEvent e) {
        if (this.getText().isEmpty()) {
            super.setText(hint);
            showingHint = true;
            setForeground(Color.GRAY);
        }
    }

    @Override
    public String getText() {
        return showingHint ? "" : super.getText();
    }
}

public class AbsolutePositionWindow extends JFrame {
    
    public AbsolutePositionWindow() {
        // Настройка основного окна
        setTitle("Банк Феникс");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 1200);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        String name = "Никита";        
        // Устанавливаем null Layout для абсолютного позиционирования
        setLayout(null);
        
        // Создаем и размещаем элементы по координатам
        
        // 1. Кнопки с изображениями и текстом
        JButton button_logo = createImageTextButton("ФЕНИКС", "logowhite.png", 10, 30, 200, 35, 20);
        JButton button_home = createImageTextButton("Главный", "home.png", 10, 90, 200, 35, 20);
        JButton button_savings = createImageTextButton("Накопления", "savings.png", 10, 150, 220, 35, 20);
        JButton button_payments = createImageTextButton("Платежи", "payments.png", 10, 210, 200, 35, 20);
        JButton button_history = createImageTextButton("История", "history.png", 10, 270, 200, 35, 20);
        JButton button_profile = createImageTextButton(name, "profile.png", 930, 10, 155, 35, 20);

        JButton button_exit = createImageTextButton("", "exit.png", 1100, 10, 55, 35, 0);
        
        // 2. Текстовые поля для ввода
        JTextField textFieldA = createHintTextField(400, 10, 500, 35, "  Поиск");

        JButton Wallet = new JButton("Кошелек >");
        Wallet.setBounds(400, 75, 170, 30);
        Wallet.setFocusPainted(false);
        Wallet.setFont(new Font("Arial", Font.BOLD, 25));
        Wallet.setBackground(Color.WHITE);
        Wallet.setBorderPainted(false);
        Wallet.setHorizontalAlignment(SwingConstants.LEFT);
        Wallet.setOpaque(false);
        

        // 3. Добавляем подложку
        RoundedPanel history = new RoundedPanel(50);
        history.setBackground(new Color(235,235,235));
        history.setBounds(400, 350, 500, 250);

        //Градиентный фон
        GradientRoundedPanel panel3 = new GradientRoundedPanel(new Color(215,224,255), new Color(238,227,244), 50, true);
        panel3.setBounds(400, 60, 500, 250);


        

        // JTextField inputField2 = createTextField(400, 150, 300, 30, "Еще одно поле ввода...");
        // JPasswordField passwordField = createPasswordField(750, 150, 300, 30, "Пароль...");
        
        // 3. Текстовые области для вывода
        // JTextArea outputArea1 = createTextArea(400, 200, 500, 200, "Область вывода 1\nЗдесь будет отображаться текст...");
        // JTextArea outputArea2 = createTextArea(600, 200, 500, 200, "Область вывода 2\nЗдесь тоже будет текст...");
        
        // // 4. Многострочное текстовое поле
        // JTextArea largeTextArea = createTextArea(50, 450, 1100, 300, "Большая текстовая область\n\nМожно вводить много текста...\n\n");
        
        // 5. Метки для полей ввода
        // JLabel label1 = createLabel("Поле ввода 1:", 50, 120, 100, 25);
        // JLabel label2 = createLabel("Поле ввода 2:", 400, 120, 100, 25);
        // JLabel label3 = createLabel("Пароль:", 750, 120, 100, 25);
        
        // 6. Дополнительные кнопки в разных местах
        JButton bottomButton1 = createImageTextButton("Нижняя кнопка 1", "image1.png", 100, 800, 180, 60, 20);
        JButton bottomButton2 = createImageTextButton("Нижняя кнопка 2", "image2.png", 400, 800, 180, 60, 20);
        JButton bottomButton3 = createImageTextButton("Нижняя кнопка 3", "image3.png", 700, 800, 180, 60, 20);
        JButton bottomButton4 = createImageTextButton("Нижняя кнопка 4", "image1.png", 900, 800, 180, 60, 20);
        
        // 7. Кнопка очистки
        JButton clearButton = createStyledButton("Очистить все", 500, 900, 200, 50, 
                                               new Color(220, 80, 60), Color.WHITE);
        
        // Добавляем все компоненты в окно
        add(button_logo);
        add(button_home);
        add(button_savings);
        add(button_payments);
        add(button_history);
        add(button_profile);
        add(button_exit);
        add(history);
        add(textFieldA);
        add(panel3);
        add(Wallet);
        add(panel3);
        setVisible(true);

        add(bottomButton1);
        add(bottomButton2);
        add(bottomButton3);
        add(bottomButton4);
        add(clearButton);
        
        // Добавляем обработчики событий
        setupEventHandlers(button_logo, button_home, bottomButton1, bottomButton2, 
                          bottomButton3, bottomButton4, clearButton);
        
        setVisible(true);
    }

    //Метод по созданию подложки 
    private JPanel createColoredArea(int x, int y, int width, int height, Color color) {
        JPanel coloredPanel = new JPanel();
        coloredPanel.setBounds(x, y, width, height);
        coloredPanel.setBackground(color);
        coloredPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        coloredPanel.setBounds(50,50,200,200);
        return coloredPanel;
    }

    //Метод для создания текстового блока с подсказкой
    private static JTextField createHintTextField(int x, int y, int width, int height, String hint) {
        HintTextField textField = new HintTextField(hint);
        textField.setBounds(x, y, width, height);
        return textField;
    }
    
    // Метод для создания кнопки с изображением и текстом
    private JButton createImageTextButton(String text, String imageName, int x, int y, int width, int height, int delay) {
        String imagePath = "C:\\Users\\User\\Desktop\\code\\java\\bank\\image\\" + imageName;
        JButton button = new JButton(text);
        
        // Загрузка изображения
        ImageIcon icon = loadAndScaleImage(imagePath, 32, 32);
        if (icon != null) {
            button.setIcon(icon);
        } else {
            button.setText("[X] " + text);
        }
        
        // Настройка кнопки
        button.setBounds(x, y, width, height);
        button.setHorizontalTextPosition(SwingConstants.RIGHT);
        button.setHorizontalTextPosition(SwingConstants.RIGHT);
        button.setIconTextGap(delay);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setBackground(Color.WHITE);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        
        return button;
    }
    
    // Метод для создания стилизованной кнопки
    private JButton createStyledButton(String text, int x, int y, int width, int height, Color bgColor, Color textColor) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        
        return button;
    }
    
    // Метод для создания текстового поля
    private JTextField createTextField(int x, int y, int width, int height, String placeholder) {
        JTextField textField = new JTextField();
        textField.setBounds(x, y, width, height);
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        textField.setText(placeholder);
        
        return textField;
    }
    
    // Метод для создания поля пароля
    private JPasswordField createPasswordField(int x, int y, int width, int height, String placeholder) {
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(x, y, width, height);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        passwordField.setEchoChar('•');
        
        return passwordField;
    }
    
    // Метод для создания текстовой области
    private JTextArea createTextArea(int x, int y, int width, int height, String text) {
        JTextArea textArea = new JTextArea(text);
        textArea.setBounds(x, y, width, height);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        // Добавляем скроллбар
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(x, y, width, height);
        add(scrollPane);
        
        return textArea;
    }
    
    // Метод для создания метки
    private JLabel createLabel(String text, int x, int y, int width, int height) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, width, height);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(Color.DARK_GRAY);
        
        return label;
    }
    
    // Метод для загрузки и масштабирования изображения
    private ImageIcon loadAndScaleImage(String filePath, int width, int height) {
        File file = new File(filePath);
        if (file.exists()) {
            ImageIcon originalIcon = new ImageIcon(filePath);
            Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } else {
            System.err.println("Файл не найден: " + filePath);
            return null;
        }
    }
    
    // переписать метод под свои задачи
    private void setupEventHandlers(JButton btn_logo,JButton btn_home, JButton btn2, JButton btn3, 
                                   JButton bottom1, JButton bottom4, JButton clearBtn) {
        
        btn_logo.addActionListener(e -> {
            Desktop desktop = Desktop.getDesktop();
            try {
                desktop.browse(new URI("https://github.com/Nikitaqe"));
            } catch (IOException | URISyntaxException e1) {
                e1.printStackTrace();
            }
            //output1.setText("Нажата Кнопка 1\nТекст из поля 1: " + input1.getText());
        });

        // btn_home.addActionListener(e -> {
        //     output1.setText("Нажата Кнопка Home\nТекст из поля 1: " + input1.getText());
        // });
        
        // btn2.addActionListener(e -> {
        //     output1.setText("Нажата Кнопка 2\nТекст из поля 2: " + input2.getText());
        // });
        
        // btn3.addActionListener(e -> {
        //     output2.setText("Нажата Кнопка 3\nВремя: " + new java.util.Date());
        // });
        
        // bottom1.addActionListener(e -> {
        //     largeArea.append("Нажата нижняя кнопка 1\n");
        // });
        
        // bottom2.addActionListener(e -> {
        //     largeArea.append("Нажата нижняя кнопка 2\n");
        // });
        
        // bottom3.addActionListener(e -> {
        //     largeArea.append("Нажата нижняя кнопка 3\n");
        // });
        
        // bottom4.addActionListener(e -> {
        //     largeArea.append("Нажата нижняя кнопка 4\n");
        // });
        
        // clearBtn.addActionListener(e -> {
        //     input1.setText("");
        //     input2.setText("");
        //     output1.setText("Область вывода 1\n");
        //     output2.setText("Область вывода 2\n");
        //     largeArea.setText("Большая текстовая область\n\n");
        // });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AbsolutePositionWindow());
    }
}


class RoundedPanel extends JPanel {
    private int cornerRadius;

    public RoundedPanel(int radius) {
        super();
        this.cornerRadius = radius;
        setOpaque(false); // Делаем панель прозрачной, чтобы был виден закругленный фон
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        
        // Включаем сглаживание для более плавных краев
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Рисуем закругленный прямоугольник
        g2d.setColor(getBackground());
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        
        g2d.dispose();
    }
}

class GradientRoundedPanel extends JPanel {
    private Color startColor;
    private Color endColor;
    private int cornerRadius;
    private boolean isHorizontal;

    public GradientRoundedPanel(Color startColor, Color endColor, int radius) {
        this(startColor, endColor, radius, false);
    }

    public GradientRoundedPanel(Color startColor, Color endColor, int radius, boolean isHorizontal) {
        super();
        this.startColor = startColor;
        this.endColor = endColor;
        this.cornerRadius = radius;
        this.isHorizontal = isHorizontal;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Создаем градиент
        GradientPaint gradient;
        if (isHorizontal) {
            gradient = new GradientPaint(
                0, 0, startColor,
                getWidth(), 0, endColor
            );
        } else {
            gradient = new GradientPaint(
                0, 0, startColor,
                0, getHeight(), endColor
            );
        }
        
        g2d.setPaint(gradient);
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        
        g2d.dispose();
    }
}