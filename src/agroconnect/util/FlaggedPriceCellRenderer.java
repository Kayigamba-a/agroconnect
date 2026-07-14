package agroconnect.util;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class FlaggedPriceCellRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        
        boolean flagged = false;
        if (table.getColumnCount() > 3) {
            Object flaggedObj = table.getModel().getValueAt(row, 3);
            flagged = flaggedObj != null && "YES".equalsIgnoreCase(flaggedObj.toString().trim());
        }

        if (!isSelected) {
            if (flagged) {
                c.setBackground(new Color(255, 150, 150)); // Light red background for flagged rows
                c.setForeground(Color.RED);
            } else {
                c.setBackground(Color.WHITE);
                c.setForeground(Color.BLACK);
            }
        }

        return c;
    }
}
