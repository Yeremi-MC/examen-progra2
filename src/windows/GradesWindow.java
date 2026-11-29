package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.themes.BaseTheme;
import ui.components.MyTable;
import ui.components.MyTextField;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        MyPanel p1=new MyPanel(baseTheme,10,new FlowLayout(FlowLayout.CENTER,12,12));
        p1.setPreferredSize(new Dimension(0,62));
        JLabel matery=new JLabel("Materia: ");
        matery.setForeground(baseTheme.textOverColor());
        matery.setFont(baseTheme.font(Font.BOLD,14));
        MyTextField textoMateria=new MyTextField("...",baseTheme);
        textoMateria.setPreferredSize(new Dimension(200,38));
        JLabel note=new JLabel("Nota: ");
        note.setForeground(baseTheme.textOverColor());
        note.setFont((baseTheme.font(Font.BOLD,14)));
        MyTextField textoNota=new MyTextField("0 - 100",baseTheme);
        textoNota.setPreferredSize(new Dimension(110,38));
        MyButton botonAgrega=new MyButton("Agregar",baseTheme,10);
        botonAgrega.setPreferredSize(new Dimension(110,38));

        // mock data
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };

        p1.add(matery);
        p1.add(textoMateria);
        p1.add(note);
        p1.add(textoNota);
        p1.add(botonAgrega);
        panel.add(p1,BorderLayout.NORTH);

        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        botonAgrega.addActionListener(e->{
            try{
                table.agregarCalificacion(textoMateria.getText(),textoNota.getText());
                textoMateria.setText("");
                textoMateria.setText("");
                textoMateria.requestFocusInWindow();
            }catch(IllegalArgumentException ee){
                JOptionPane.showMessageDialog(this,ee.getMessage(),"Error de validacion",JOptionPane.WARNING_MESSAGE);
            }
        });
        
        setVisible(true);
    }
}
