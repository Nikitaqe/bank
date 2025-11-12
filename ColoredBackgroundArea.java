import javax.swing.*;
import java.awt.*;

public class ColoredBackgroundArea extends JFrame {

    public ColoredBackgroundArea() {
        // Настройка основного окна
        setTitle("Окно с цветными областями");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null); // Абсолютное позиционирование

        // Создаем несколько областей с разным цветом фона
        createColoredArea(50, 50, 200, 100, Color.RED);
        createColoredArea(300, 50, 200, 100, Color.BLUE);
        createColoredArea(50, 200, 200, 100, Color.GREEN);
        createColoredArea(300, 200, 200, 100, Color.YELLOW);
        
        // Область с полупрозрачным цветом
        createColoredArea(175, 125, 250, 150, new Color(128, 0, 128, 128));

        setVisible(true);
    }

    /**
     * Метод для создания области с заданным цветом фона
     * @param x координата X левого верхнего угла
     * @param y координата Y левого верхнего угла
     * @param width ширина области
     * @param height высота области
     * @param color цвет фона
     */
    private void createColoredArea(int x, int y, int width, int height, Color color) {
        JPanel coloredPanel = new JPanel();
        coloredPanel.setBounds(x, y, width, height);
        coloredPanel.setBackground(color);
        coloredPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK)); // Добавляем границу для видимости
        
        // Добавляем текст с координатами для наглядности
        JLabel label = new JLabel(String.format("(%d,%d) %dx%d", x, y, width, height));
        label.setForeground(Color.BLACK);
        coloredPanel.add(label);
        
        add(coloredPanel);
    }

    public static void main(String[] args) {
        // Запуск приложения
        SwingUtilities.invokeLater(() -> new ColoredBackgroundArea());
    }
}