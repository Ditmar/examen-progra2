package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;

import ui.components.MyPanel;
import ui.themes.BaseTheme;
import ui.components.MyTable;

import java.awt.GridLayout;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import ui.components.MyButton;
import ui.components.MyTextField;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(700, 450));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        // mock data
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);
MyPanel formulario = new
MyPanel(baseTheme, 10, new GridLayout(2, 3, 10, 10));

MyTextField materia = new
MyTextField("Materia", baseTheme);
MyTextField nota = new
 MyTextField("Nota", baseTheme);

 MyButton agregar = new
 MyButton("Agregar", baseTheme, 10 );
 MyButton borrar = new
 MyButton("Borrar", baseTheme, 10);
 MyButton promedio = new
 MyButton("Promedio", baseTheme, 10);

 JLabel resultado = new
 JLabel("Promedio:");
 resultado.setForeground(baseTheme.textOverColor());
 resultado.setFont(baseTheme.font(Font.BOLD, 14));

 formulario.add(materia);
 formulario.add(nota);
 formulario.add(agregar);
 formulario.add(borrar);
 formulario.add(promedio);
 formulario.add(resultado);

 panel.add(formulario, BorderLayout.SOUTH);

 agregar.addActionListener(e -> {
    String nombre = materia.getText().trim();

    if (nombre.isEmpty()){

        JOptionPane.showMessageDialog(this, "Ingrese una materia");
        return;
    }
    try {
        int valor = Integer.parseInt(nota.getText().trim());

        if(valor < 0 || valor > 100) {
            JOptionPane.showMessageDialog(this,"La nota debe estar entre 0 y 100");
            return;
        }
        table.addRow(new Object[]{nombre, valor});
        materia.setText("");
        nota.setText("");
        promedio.doClick();

    } catch (NumberFormatException ex){
        JOptionPane.showMessageDialog(this, "ingrese una nota entera");
    }
 });

 borrar.addActionListener(e -> {
    if (! table.removeSelectedRow()){

        JOptionPane.showMessageDialog(this, "Selecciona una materia para borrar");
    } else {
        promedio.doClick();
    }
    });

 promedio.addActionListener(e -> {
    if (table.getRowCount() == 0){
        resultado.setText("No hay notas");
        return;
    }
    double media = table.getAverage();

    resultado.setText(String.format("Promedio:  %.2f", media));
 });
        setVisible(true);
    }
}
