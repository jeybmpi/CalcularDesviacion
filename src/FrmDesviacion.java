import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class FrmDesviacion extends JFrame {

    public FrmDesviacion(){
        setSize(500, 400);
        setTitle("Cálculo Devuelta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); //diseño libre activado


        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setBounds(10, 10, 460, 340);

        JPanel panel1 = new JPanel();
        panel1.add(new JLabel("pestaña 1"));

        JPanel panel2 = new JPanel();
        panel2.add(new JLabel("pestaña 2"));

        JPanel panel3 = new JPanel();
        panel3.add(new JLabel("pestaña 3"));

        pestanas.addTab("source", panel1);
        pestanas.addTab("desing", panel2);
        pestanas.addTab("history", panel3);

        add(pestanas);
    }
}
