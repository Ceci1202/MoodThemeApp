import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.sound.sampled.*;

public class MoodApp {

    JFrame frame;
    JPanel panel;
    JComboBox<String> moodBox;
    JLabel label;

    public MoodApp() {
        frame = new JFrame("Mood Based Theme Changer");

        panel = new JPanel();
        panel.setLayout(null);

        String[] moods = {"Happy", "Sad", "Focus", "Sleepy"};
        moodBox = new JComboBox<>(moods);
        moodBox.setBounds(100, 50, 150, 30);

        JButton applyBtn = new JButton("Apply Mood");
        applyBtn.setBounds(100, 100, 150, 30);

        label = new JLabel("Select your mood");
        label.setBounds(100, 150, 200, 30);

        panel.add(moodBox);
        panel.add(applyBtn);
        panel.add(label);

        frame.add(panel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        applyBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String mood = (String) moodBox.getSelectedItem();
                applyMood(mood);
            }
        });
    }

    public void applyMood(String mood) {

        switch (mood) {

            case "Happy":
                panel.setBackground(Color.YELLOW);
                label.setText("Stay Happy 😊");
                playSound("happy.wav");
                break;

            case "Sad":
                panel.setBackground(Color.BLUE);
                label.setText("Cheer up 💙");
                playSound("sad.wav");
                break;

            case "Focus":
                panel.setBackground(Color.GRAY);
                label.setText("Stay Focused 📘");
                playSound("focus.wav");
                break;

            case "Sleepy":
                panel.setBackground(Color.DARK_GRAY);
                label.setText("Take Rest 😴");
                playSound("sleep.wav");
                break;
        }
    }

    // Optional sound function
    public void playSound(String fileName) {
        try {
            File file = new File(fileName);
            if (!file.exists()) return;

            AudioInputStream audio = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } catch (Exception e) {
            System.out.println("Sound not available");
        }
    }

    public static void main(String[] args) {
        new MoodApp();
    }
}
    
