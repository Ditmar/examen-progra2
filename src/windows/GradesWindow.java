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
    private BaseTheme baseTheme;
    private MyTable table;
    private MyTextField subjectField;
    private MyTextField gradeField;
    private JLabel averageLabel;
    private boolean averageShown = false;

    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        baseTheme = new BaseTheme();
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

        MyPanel bottomPanel = new MyPanel(baseTheme, 10, new GridLayout(2, 1, 0, 10));
        bottomPanel.setBorderColor(null);

        MyPanel inputRow = new MyPanel(baseTheme, 10, new FlowLayout(FlowLayout.LEFT, 12, 5));
        inputRow.setBorderColor(null);

        subjectField = new MyTextField("Materia", baseTheme);
        subjectField.setPreferredSize(new Dimension(200, 34));

        gradeField = new MyTextField("Nota", baseTheme);
        gradeField.setPreferredSize(new Dimension(110, 34));

        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        addButton.setPreferredSize(new Dimension(110, 34));

        inputRow.add(subjectField);
        inputRow.add(gradeField);
        inputRow.add(addButton);

        MyPanel actionRow = new MyPanel(baseTheme, 10, new FlowLayout(FlowLayout.LEFT, 12, 5));
        actionRow.setBorderColor(null);

        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);
        deleteButton.setPreferredSize(new Dimension(110, 34));

        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);
        averageButton.setPreferredSize(new Dimension(110, 34));

        averageLabel = new JLabel("Promedio: --");
        averageLabel.setFont(baseTheme.font(Font.BOLD, 15));
        averageLabel.setForeground(baseTheme.textOverColor());

        actionRow.add(deleteButton);
        actionRow.add(averageButton);
        actionRow.add(averageLabel);

        bottomPanel.add(inputRow);
        bottomPanel.add(actionRow);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> handleAddGrade());
        deleteButton.addActionListener(e -> handleDeleteGrade());
        averageButton.addActionListener(e -> {
            averageShown = true;
            updateAverage();
        });

        setVisible(true);
    }

    private void handleAddGrade() {
        String subject = subjectField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (subject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La materia no puede estar vacía.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int grade;
        try {
            grade = Integer.parseInt(gradeText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La nota debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (grade < 0 || grade > 100) {
            JOptionPane.showMessageDialog(this, "La nota debe estar entre 0 y 100.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        table.addRow(new Object[] { subject, grade });

        subjectField.setText("");
        gradeField.setText("");
        subjectField.requestFocus();

        if (averageShown) {
            updateAverage();
        }
    }

    private void handleDeleteGrade() {
        boolean removed = table.removeSelectedRow();
        if (!removed) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para borrar.", "Aviso", JOptionPane.WARNING_MESSAGE);
        } else if (averageShown) {
            updateAverage();
        }
    }

    private void updateAverage() {
        double avg = table.getAverage();
        if (avg == -1) {
            averageLabel.setText("Promedio: No hay notas");
        } else {
            averageLabel.setText(String.format("Promedio: %.2f", avg));
        }
    }
}