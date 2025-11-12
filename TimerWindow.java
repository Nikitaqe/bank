import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TimerWindow extends JFrame {
    private JLabel countdownLabel;
    private Timer timer;
    private int secondsLeft = 5; // Окно закроется через 5 секунд

    public TimerWindow() {
        // Настройка основного окна
        setTitle("Окно с таймером");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 1200);
        setLocationRelativeTo(null); // Центрирование окна
        
        // Создание панели содержимого
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Надпись с обратным отсчетом
        countdownLabel = new JLabel("Окно закроется через: " + secondsLeft + " сек", SwingConstants.CENTER);
        countdownLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(countdownLabel, BorderLayout.CENTER);
        
        // Кнопка для немедленного закрытия (опционально)
        JButton closeButton = new JButton("Закрыть сейчас");
        closeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                closeWindow();
            }
        });
        panel.add(closeButton, BorderLayout.SOUTH);
        
        add(panel);
        
        // Создание и запуск таймера
        startTimer();
    }
    
    private void startTimer() {
        // Таймер обновляется каждую секунду (1000 мс)
        timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                secondsLeft--;
                countdownLabel.setText("Окно закроется через: " + secondsLeft + " сек");
                
                // Когда время вышло, закрываем окно
                if (secondsLeft <= 0) {
                    closeWindow();
                }
            }
        });
        timer.start();
    }
    
    private void closeWindow() {
        if (timer != null) {
            timer.stop();
        }
        dispose(); // Закрываем окно
    }
    
    public static void main(String[] args) {
        // Создание и отображение GUI в потоке обработки событий
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TimerWindow().setVisible(true);
            }
        });
    }
}