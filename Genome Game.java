import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.HashSet;

public class GenomeGame extends JFrame implements ActionListener {

    JTextField nameBox;
    JButton playBtn;
    JLabel scoreLab, timeLab;
    JTextField wordBox;
    JButton checkBtn;

    int score = 0;
    int time = 180; //3 minutes
    Timer timer;

    String words[] = {"DNA", "RNA", "CODON", "INTRON", "GENOME", "SEQUENCE"};
    HashSet<String> foundWords = new HashSet<>();
    CardLayout card;
    JPanel main, start, game;

    GenomeGame() {      //constructor
        setTitle("GENOME RIDDLE");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        card = new CardLayout();
        main = new JPanel(card);

        startScreen();
        gameScreen();

        add(main);
        setVisible(true);
    }
    // ---------- START SCREEN ----------
    void startScreen() {
        start = new JPanel(null);

        JLabel title = new JLabel("GENOME RIDDLE", SwingConstants.CENTER);
        title.setFont(new Font("Algerian", Font.BOLD, 26));
        title.setBounds(35, 50, 350, 40);
        start.add(title);

        JLabel name = new JLabel("Name:");
        name.setBounds(150, 150, 100, 25);
        start.add(name);

        nameBox = new JTextField();
        nameBox.setBounds(220, 150, 140, 25);
        start.add(nameBox);

        playBtn = new JButton("PLAY");
        playBtn.setBounds(210, 270, 100, 35);
        playBtn.addActionListener(this);
        start.add(playBtn);

        main.add(start, "start");
    }
    // ---------- GAME SCREEN ----------
    void gameScreen() {
        game = new JPanel(null);

        scoreLab = new JLabel("Score: 0");
        scoreLab.setBounds(40, 20, 100, 25);
        game.add(scoreLab);

        timeLab = new JLabel("Time: 03:00");
        timeLab.setBounds(360, 20, 120, 25);
        game.add(timeLab);

        JPanel grid = new JPanel(new GridLayout(8, 8));
        grid.setBounds(60, 60, 380, 380);

        char[][] letters = {
            {'D','N','A','I','X','G','P','S'},
            {'Q','W','E','N','R','E','T','E'},
            {'R','N','A','T','L','N','U','Q'},
            {'Z','X','C','R','Y','O','I','U'},
            {'B','M','N','O','P','M','A','E'},
            {'J','K','L','N','R','E','C','N'},
            {'C','O','D','O','N','S','E','C'},
            {'H','I','J','K','L','M','N','E'}
        };

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                JLabel l = new JLabel("" + letters[i][j], SwingConstants.CENTER);
                l.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                grid.add(l);
            }
        }
        game.add(grid);

        JLabel enter = new JLabel("Enter Word:");
        enter.setBounds(130, 470, 100, 25);
        game.add(enter);

        wordBox = new JTextField();
        wordBox.setBounds(220, 470, 120, 25);
        game.add(wordBox);

        checkBtn = new JButton("CHECK");
        checkBtn.setBounds(360, 470, 90, 25);
        checkBtn.addActionListener(this);
        game.add(checkBtn);

        main.add(game, "game");
    }
    // ---------- TIMER ----------
    void startTimer() {
        timer = new Timer(1000, e -> {
            time--;
            timeLab.setText("Time: " + (time / 60) + ":" + (time % 60));

            if (time == 0) {
                timer.stop();
                gameOver();
            }
        });
        timer.start();
    }
    // ---------- BUTTON ACTION ----------
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == playBtn) {
            if (nameBox.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter your Name");
                return;
            }
            card.show(main, "game");
            startTimer();
        }
        if (e.getSource() == checkBtn) {
            String w = wordBox.getText().toUpperCase();

            if (Arrays.asList(words).contains(w) && !foundWords.contains(w)) {
                score += 5;
                scoreLab.setText("Score: " + score);
                foundWords.add(w);
                JOptionPane.showMessageDialog(this, "Correct!");
            } else {
                JOptionPane.showMessageDialog(this, "Wrong / Already Found");
            }

            wordBox.setText("");

            if (foundWords.size() == words.length) {
                timer.stop();
                gameOver();
            }
        }
    }
    // ---------- GAME OVER ----------
    void gameOver() {
        JOptionPane.showMessageDialog(this,
                "GAME OVER\nScore: " + score + "\nTime Left: " + time + " sec");
        System.exit(0);
    }
    public static void main(String[] args) {
        new GenomeGame();
    }
}
