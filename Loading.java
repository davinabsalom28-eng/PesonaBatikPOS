import javax.swing.*;
import java.awt.*;

public class Loading extends JFrame {

    private JProgressBar progressBar;
    private JLabel lblLoading;

    public Loading() {

        setTitle("Loading...");      
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // tulisan loading
        lblLoading = new JLabel("Loading aplikasi...");
        lblLoading.setFont(new Font("Arial", Font.BOLD, 18));
        lblLoading.setBounds(90, 40, 250, 30);
        add(lblLoading);

        // progress bar
        progressBar = new JProgressBar();
        progressBar.setBounds(50, 100, 300, 30);
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);
        progressBar.setStringPainted(true);

        add(progressBar);

        // thread loading
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {

                try {

                    for (int i = 0; i <= 100; i++) {

                        progressBar.setValue(i);

                        Thread.sleep(30);
                    }

                    // tutup loading
                    dispose();

                    // buka dashboard
                    new Dashboard().setVisible(true);

                } catch (Exception e) {

                    JOptionPane.showMessageDialog(null,
                            e.getMessage());
                }
            }
        });

        thread.start();
    }
}