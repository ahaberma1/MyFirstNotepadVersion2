import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class MyFirstNotepadVersion2 extends JFrame {

    JTextArea textArea;
    JPanel drawingPanel;
    CardLayout cardLayout;
    JPanel mainPanel;

    BufferedImage canvasImage;
    Graphics2D g2;

    JButton switchBtn;
    boolean isTextMode = true;

    public MyFirstNotepadVersion2() {

        setTitle("🖤 Pink Notepad <3");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // COLORS
        Color bgBlack = new Color(20, 20, 20);
        Color pink = new Color(255, 105, 180);

        // TEXT AREA
        textArea = new JTextArea();
        textArea.setBackground(bgBlack);
        textArea.setForeground(pink);
        textArea.setCaretColor(pink);
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));

        // DRAWING PANEL
        drawingPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (canvasImage != null) {
                    g.drawImage(canvasImage, 0, 0, null);
                }
            }
        };

        drawingPanel.setBackground(bgBlack);

        canvasImage = new BufferedImage(800, 600, BufferedImage.TYPE_INT_ARGB);
        g2 = canvasImage.createGraphics();
        g2.setColor(pink);

        drawingPanel.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                g2.fillOval(e.getX(), e.getY(), 10, 10);
                drawingPanel.repaint();
            }
        });

        // CARD LAYOUT
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new JScrollPane(textArea), "TEXT");
        mainPanel.add(drawingPanel, "DRAW");

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(bgBlack);

        JButton openBtn = createPinkButton("<3  Open", pink);
        JButton saveBtn = createPinkButton("<3  Save", pink);
        JButton wordBtn = createPinkButton("<3  Word Count", pink);
        switchBtn = createPinkButton("<3  Switch", pink);
        JButton saveDrawBtn = createPinkButton("<3  Save Drawing", pink);
        JButton clearBtn = createPinkButton("<3  Clear", pink);

        buttonPanel.add(openBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(wordBtn);
        buttonPanel.add(switchBtn);
        buttonPanel.add(saveDrawBtn);
        buttonPanel.add(clearBtn);

        add(buttonPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        getContentPane().setBackground(bgBlack);

        // OPEN
        openBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try (BufferedReader br = new BufferedReader(
                        new FileReader(chooser.getSelectedFile()))) {
                    textArea.read(br, null);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        // SAVE
        saveBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try (BufferedWriter bw = new BufferedWriter(
                        new FileWriter(chooser.getSelectedFile()))) {
                    textArea.write(bw);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        // WORD COUNT
        wordBtn.addActionListener(e -> {
            String text = textArea.getText().trim();
            int count = text.isEmpty() ? 0 : text.split("\\s+").length;
            JOptionPane.showMessageDialog(this, "<3 Word Count: " + count);
        });

        // SWITCH
        switchBtn.addActionListener(e -> {
            cardLayout.next(mainPanel);
            isTextMode = !isTextMode;
        });

        // SAVE DRAWING
        saveDrawBtn.addActionListener(e -> {
            try {
                ImageIO.write(canvasImage, "png", new File("drawing.png"));
                JOptionPane.showMessageDialog(this, "Saved <3");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        // CLEAR
        clearBtn.addActionListener(e -> {
            g2.setPaint(bgBlack);
            g2.fillRect(0, 0, canvasImage.getWidth(), canvasImage.getHeight());
            g2.setPaint(pink);
            drawingPanel.repaint();
        });
    }

    // BUTTON STYLE
    private JButton createPinkButton(String text, Color pink) {
        JButton btn = new JButton(text);

        btn.setBackground(Color.BLACK);
        btn.setForeground(pink);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createLineBorder(pink, 2));

        // HOVER EFFECT
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(40, 40, 40));
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(Color.BLACK);
            }
        });

        return btn;
    }

    public static void main(String[] args) {
        new MyFirstNotepadVersion2().setVisible(true);
    }
}

