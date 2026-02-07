import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.time.LocalTime;
import java.util.Random;

public class LogViewer extends JFrame {

    private JTextPane textPane;
    private StyledDocument doc;

    public LogViewer() {
        setTitle("Multi-threaded Log Viewer");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        textPane = new JTextPane();
        textPane.setEditable(false);
        doc = textPane.getStyledDocument();

        JScrollPane scrollPane = new JScrollPane(textPane);
        add(scrollPane, BorderLayout.CENTER);

        initStyles();
        startLogThreads();
    }

    private void initStyles() {
        Style info = doc.addStyle("INFO", null);
        StyleConstants.setForeground(info, Color.BLACK);

        Style warn = doc.addStyle("WARN", null);
        StyleConstants.setForeground(warn, Color.ORANGE);

        Style error = doc.addStyle("ERROR", null);
        StyleConstants.setForeground(error, Color.RED);
        StyleConstants.setBold(error, true);
    }

    private void log(String level, String message) {
        SwingUtilities.invokeLater(() -> {
            try {
                String time = LocalTime.now().toString();
                doc.insertString(
                        doc.getLength(),
                        String.format("[%s] [%s] %s\n", time, level, message),
                        doc.getStyle(level)
                );
                textPane.setCaretPosition(doc.getLength());
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        });
    }

    private void startLogThreads() {
        new Thread(new LogProducer("INFO", 500)).start();
        new Thread(new LogProducer("WARN", 1000)).start();
        new Thread(new LogProducer("ERROR", 2000)).start();
    }

    private class LogProducer implements Runnable {
        private final String level;
        private final int delay;
        private final Random random = new Random();

        public LogProducer(String level, int delay) {
            this.level = level;
            this.delay = delay;
        }

        @Override
        public void run() {
            int count = 1;
            while (true) {
                log(level, level + " message #" + count++);
                try {
                    Thread.sleep(delay + random.nextInt(500));
                } catch (InterruptedException ignored) {
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LogViewer().setVisible(true);
        });
    }
}