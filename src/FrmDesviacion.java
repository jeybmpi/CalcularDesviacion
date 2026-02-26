import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

public class FrmDesviacion extends JFrame {

    public FrmDesviacion(){
        setSize(500, 400);
        setTitle("Cálculo Devuelta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); //diseño libre activado


        JTabbedPane pestanas = new JTabbedPane(); //contenedor de pestañas
        pestanas.setBounds(10, 10, 460, 340);

        JPanel panel1 = new JPanel(); //pestañas 1
        panel1.add(new JLabel("pestaña 1"));
        panel1.setLayout(null);//Importante, esto desactiva el tamaño por defecto  por defecto esta activado

        JPanel panel2 = new JPanel(); //pestañas 2
        panel2.add(new JLabel("pestaña 2"));
        panel2.setLayout(null);

        JPanel panel3 = new JPanel(); //pestañas 3
        panel3.add(new JLabel("pestaña 3"));
        panel3.setLayout(null);
        
        //titulo y agregacion de las pestañas
        pestanas.addTab("source", panel1); 
        pestanas.addTab("desing", panel2);
        pestanas.addTab("history", panel3);

        //texto Dato
        JLabel monto = new JLabel("Dato");
        monto.setBounds(10, 12, 200, 20);
        panel1.add(monto);

        //Recuadro de texto
        JTextField montoRecuadro = new JTextField();
        montoRecuadro.setBounds(220, 70, 100, 25);
        panel1.add(montoRecuadro);

        add(pestanas);
    }
}
