// Ref: P2-7B-ORION
package ui.components;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import ui.themes.Theme;

public class MyTable extends JTable {
    private Theme theme;
    private DefaultTableModel model;

    public MyTable(String[] cStrings, Object[][] rData, Theme theme) {
        this.theme = theme;
        this.model = new DefaultTableModel(cStrings, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.setModel(this.model);

        setFont(theme.font(Font.PLAIN, 14));
        setRowHeight(32);
        setShowGrid(false);
        setIntercellSpacing(new Dimension(0, 0));
        setFillsViewportHeight(true);
        setBackground(theme.primaryBase());
        setForeground(theme.primary());
        setSelectionBackground(theme.buttonhoverColor());
        setSelectionForeground(theme.textOverColor());
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setFocusable(false);
        styleCells();
        styleHeader();
        setData(rData);

    }

    private void styleCells() {
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        setDefaultRenderer(Object.class, renderer);
    }

    private void styleHeader() {
        JTableHeader header = getTableHeader();
        header.setBackground(theme.buttonBackgroudColor());
        header.setForeground(theme.buttonTextColor());
        header.setFont(theme.font(Font.BOLD, 14));
        header.setPreferredSize(new Dimension(0, 36));
        header.setReorderingAllowed(false);
    }

    public void setData(Object[][] data) {
        model.setRowCount(0);
        for (Object[] row : data) {
            model.addRow(row);
        }
    }

    public void addRow(Object[] row) {
        model.addRow(row);
    }

    /**
     * Valida los datos y, si son correctos, agrega la fila a la tabla.
     *
     * @return null si se agrego la nota, o el mensaje de error si los datos no son validos.
     */
    public String addGrade(String subject, String gradeText) {
        subject = subject.trim();
        gradeText = gradeText.trim();

        if (subject.isEmpty()) {
            return "La materia no puede estar vacía.";
        }

        int grade;
        try {
            grade = Integer.parseInt(gradeText);
        } catch (NumberFormatException e) {
            return "La nota debe ser un número entero.";
        }

        if (grade < 0 || grade > 100) {
            return "La nota debe estar entre 0 y 100.";
        }

        // Se guarda como Integer (no String) para poder calcular el promedio.
        addRow(new Object[] { subject, grade });
        return null;
    }

    /**
     * Elimina la fila seleccionada.
     *
     * @return true si borró una fila, false si no había ninguna seleccionada.
     */
    public boolean removeSelectedRow() {
        int viewRow = getSelectedRow();
        if (viewRow == -1) {
            return false;
        }
        // La vista y el modelo pueden tener distinto orden (por ejemplo si hay un
        // sorter), por eso se convierte el índice antes de borrar.
        int modelRow = convertRowIndexToModel(viewRow);
        model.removeRow(modelRow);
        return true;
    }

    /**
     * Calcula el promedio de la columna de notas (columna 1).
     *
     * @return el promedio, o 0 si la tabla está vacía (evita dividir entre cero).
     */
    public double getAverage() {
        int rows = model.getRowCount();
        if (rows == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < rows; i++) {
            // La columna de notas guarda Integer (ver GradesWindow).
            sum += ((Number) model.getValueAt(i, 1)).doubleValue();
        }
        return sum / rows;
    }

    public boolean isEmpty() {
        return model.getRowCount() == 0;
    }

    public JScrollPane inScrollPane() {
        JScrollPane scrollPane = new JScrollPane(this);
        Color border = theme.buttonBorderColor();
        scrollPane.setBorder(javax.swing.BorderFactory.createLineBorder(border));
        scrollPane.getViewport().setBackground(theme.primaryBase());
        return scrollPane;
    }

}
