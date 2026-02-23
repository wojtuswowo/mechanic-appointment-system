package pl.polsl.Lab.view;

import javax.swing.table.AbstractTableModel;
import pl.polsl.Lab.model.Calendar;
import pl.polsl.Lab.model.Customer;

/**
 * Table model for displaying customers in a JTable.
 * Connects GUI table to the Calendar data storage.
 * 
 * @author Wojciech
 * @version 2.0v
 */
public class CustomerTableModel extends AbstractTableModel {

    /** Reference to application data storage. */
    private Calendar calendar;

    /**
     * Constructs a new CustomerTableModel.
     *
     * @param calendar the application calendar containing customers
     */
    public CustomerTableModel(Calendar calendar) {
        this.calendar = calendar;
    }

    /**
     * Returns the number of rows (customers) in the table.
     *
     * @return number of customers
     */
    @Override
    public int getRowCount() {
        return calendar.getCustomers().size();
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
            case 0 -> "Id";
            case 1 -> "Name";
            case 2 -> "Surname";
            case 3 -> "Phone Number";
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
        return switch (columnIndex) {
            case 0 -> "" + calendar.getCustomers().get(rowIndex).getId();
            case 1 -> "" + calendar.getCustomers().get(rowIndex).getName();
            case 2 -> "" + calendar.getCustomers().get(rowIndex).getSurname();
            case 3 -> "" + calendar.getCustomers().get(rowIndex).getPhoneNumber();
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
     * Returns the Customer object at a specific table row.
     *
     * @param row row index
     * @return Customer at the specified row
     */
    public Customer getCustomerAt(int row) {
        return calendar.getCustomers().get(row);
    }
    
    /**
     * Determines whether a table cell can be edited.
     *
     * <p>In this model only columns other than the first one (ID) are editable.</p>
     *
     * @param rowIndex index of the row being checked
     * @param columnIndex index of the column being checked
     * @return {@code true} if the column is editable, {@code false} otherwise
     */
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex != 0; 
    }

    /**
     * Updates the customer data based on edited table cell value.
     *
     * <p>The method modifies the underlying {@link Customer} object and refreshes
     * the table. Non-numeric input in the phone number column is ignored.</p>
     *
     * @param aValue new value entered by the user
     * @param rowIndex table row being edited
     * @param columnIndex table column being edited
     */
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Customer customer = calendar.getCustomers().get(rowIndex);
        String value = aValue.toString().trim();

        switch (columnIndex) {
            case 1 -> customer.setName(value);
            case 2 -> customer.setSurname(value);
            case 3 -> {
                try {
                    customer.setPhoneNumber(Integer.parseInt(value));
                } catch (NumberFormatException e) {
                    return; // invalid input ignored
                }
            }
        }

        fireTableCellUpdated(rowIndex, columnIndex);
    }



}
