package pl.polsl.Lab.view;

import javax.swing.table.AbstractTableModel;
import pl.polsl.Lab.model.Calendar;
import pl.polsl.Lab.model.Vehicle;

/**
 * Table model for displaying vehicles in a JTable.
 * Connects GUI table to the Calendar data storage.
 * Each row represents a vehicle, columns show vehicle details.
 * 
 * @author Wojciech
 * @version 2.0v
 */
public class VehicleTableModel extends AbstractTableModel {

    /** Reference to application data storage. */
    private Calendar calendar;

    /**
     * Constructs a new VehicleTableModel.
     *
     * @param calendar the application calendar containing vehicles
     */
    public VehicleTableModel(Calendar calendar) {
        this.calendar = calendar;
    }

    /**
     * Returns the number of rows (vehicles) in the table.
     *
     * @return number of vehicles
     */
    @Override
    public int getRowCount() {
        return calendar.getVehicles().size();
    }

    /**
     * Returns the number of columns in the table (fixed at 5).
     *
     * @return number of columns
     */
    @Override
    public int getColumnCount() {
        return 5;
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
            case 1 -> "Model";
            case 2 -> "Production year";
            case 3 -> "Brand";
            case 4 -> "Owner Id";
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
        Vehicle vehicle = calendar.getVehicles().get(rowIndex);
        return switch (columnIndex) {
            case 0 -> "" + vehicle.getNumberPlate();
            case 1 -> "" + vehicle.getModel();
            case 2 -> "" + vehicle.getYearOfProduction();
            case 3 -> "" + vehicle.getBrand();
            case 4 -> "" + vehicle.getOwner().getId();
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
     * Returns the Vehicle object at a specific table row.
     *
     * @param row row index
     * @return Vehicle at the specified row
     */
    public Vehicle getVehicleAt(int row) {
        return calendar.getVehicles().get(row);
    }
}
