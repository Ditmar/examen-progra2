// Ref: P2-7B-ORION
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {
    private MyTable table;
    private MyTextField subjectField;
    private MyTextField gradeField;
    private JLabel averageLabel;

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

        // mock data
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        // Panel de abajo: cuadrícula de 2 filas x 3 columnas.
        // Cada columna mide lo mismo en las dos filas, por eso quedan alineadas.
        MyPanel bottomPanel = new MyPanel(baseTheme, 0, new GridLayout(2, 3, 10, 8));
        bottomPanel.setBorderColor(null);

        // Fila 1 (Tarea 1): Materia, Nota y Agregar
        subjectField = new MyTextField("Materia", baseTheme);
        gradeField = new MyTextField("Nota", baseTheme);

        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        addButton.setPreferredSize(new Dimension(100, 36));
        addButton.addActionListener(event -> addGrade());

        // Fila 2 (Tareas 2 y 3): Borrar, Promedio y el texto del promedio
        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);
        deleteButton.setPreferredSize(new Dimension(100, 36));
        deleteButton.addActionListener(event -> deleteGrade());

        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);
        averageButton.setPreferredSize(new Dimension(100, 36));
        averageButton.addActionListener(event -> updateAverage());

        // El color y la fuente salen del tema, no se escriben a mano.
        averageLabel = new JLabel();
        averageLabel.setForeground(baseTheme.textOverColor());
        averageLabel.setFont(baseTheme.font(Font.BOLD, 14));

        // Fila 1
        bottomPanel.add(subjectField);
        bottomPanel.add(gradeField);
        bottomPanel.add(slot(baseTheme, addButton));
        // Fila 2: cada elemento queda debajo del de arriba
        bottomPanel.add(slot(baseTheme, deleteButton));   // debajo de Materia
        bottomPanel.add(slot(baseTheme, averageButton));  // debajo de Nota
        bottomPanel.add(slot(baseTheme, averageLabel));   // debajo de Agregar

        panel.add(bottomPanel, BorderLayout.SOUTH);

        updateAverage();

        setVisible(true);
    }

    private void addGrade() {
        // La validación y el addRow viven en MyTable (regla 4).
        String error = table.addGrade(subjectField.getText(), gradeField.getText());
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Datos inválidos", JOptionPane.ERROR_MESSAGE);
            return;
        }
        subjectField.setText("");
        gradeField.setText("");
        updateAverage();
    }

    private void deleteGrade() {
        // El borrado vive en MyTable; aquí solo se avisa si no había selección.
        if (table.removeSelectedRow()) {
            updateAverage();
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para borrar.",
                    "Sin selección", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void updateAverage() {
        // El cálculo vive en MyTable; la ventana solo muestra el resultado.
        if (table.isEmpty()) {
            averageLabel.setText("Promedio (7B): No hay notas");
        } else {
            averageLabel.setText("Promedio (7B): " + String.format("%.2f", table.getAverage()));
        }
    }

    // Pone un componente en el centro de su celda de la cuadrícula.
    private MyPanel slot(BaseTheme theme, java.awt.Component component) {
        MyPanel slot = new MyPanel(theme, 0, new FlowLayout(FlowLayout.CENTER, 0, 0));
        slot.setBorderColor(null);
        slot.add(component);
        return slot;
    }
}