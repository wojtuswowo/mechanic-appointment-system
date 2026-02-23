package pl.polsl.Lab.view;

import javax.swing.table.AbstractTableModel;
import pl.polsl.Lab.model.Appointment;
import pl.polsl.Lab.model.Calendar;

/**
 * Table model for displaying service appointments in a JTable.
 * Connects GUI table to the Calendar data storage.
 * 
 * @author Wojciech
 * @version 2.0v
 */
public class AppointmentsTableModel extends AbstractTableModel {

    /** Reference to application data storage. */
    private Calendar calendar;

    /**
     * Constructs a new AppointmentsTableModel.
     *
     * @param calendar the application calendar containing appointments
     */
    public AppointmentsTableModel(Calendar calendar) {
        this.calendar = calendar;
    }

    /**
     * Returns the number of rows (appointments) in the table.
     *
     * @return number of appointments
     */
    @Override
    public int getRowCount() {
        return calendar.getAppointments().size();
    }

    /**
     * Returns the number of columns in the table (fixed at 4).
     *
     * @return number of columns
     */
    @Override
    public int getColumnCount() {
        return 4;
    }

    /**
     * Returns the name of a given column.
     *
     * @param columnIndex index of the column
     * @return column name
     */
    @Override
    public String getColumnName(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> "Number Plate";
            case 1 -> "Date";
            case 2 -> "Title";
            case 3 -> "Description";
            default -> "";
        };
    }

    /**
     * Returns the value at a specific row and column.
     *
     * @param rowIndex index of the row
     * @param columnIndex index of the column
     * @return value object for the cell
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Appointment appointment = calendar.getAppointments().get(rowIndex);
        return switch (columnIndex) {
            case 0 -> "" + appointment.getVehicle().getNumberPlate();
            case 1 -> "" + appointment.getDate();
            case 2 -> "" + appointment.getTitle();
            case 3 -> "" + appointment.getDescription();
            default -> "";
        };
    }

    /**
     * Refreshes the table view after data changes.
     */
    public void refresh() {
        fireTableDataChanged();
    }

    /**
     * Returns the Appointment object at a specific table row.
     *
     * @param row row index
     * @return Appointment at the specified row
     */
    public Appointment getAppointmentAt(int row) {
        return calendar.getAppointments().get(row);
    }
}
