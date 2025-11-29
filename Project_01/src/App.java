import javax.swing.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hello GUI");
        JButton button = new JButton("Click me!");

        frame.add(button);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
