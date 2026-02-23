package pl.polsl.Lab.view;

import javax.swing.table.AbstractTableModel;
import pl.polsl.Lab.model.Appointment;
import pl.polsl.Lab.model.AppointmentSummary;
import pl.polsl.Lab.model.Calendar;

import java.util.ArrayList;
import java.util.List;

/**
 * Table model responsible for displaying summarized appointment data in a {@link javax.swing.JTable}.
 * <p>
 * The model converts detailed {@link Appointment} objects into lightweight
 * {@link AppointmentSummary} records used for table presentation.
 * It is a read-only model — no in-table editing is supported.
 * </p>
 * 
 * @author Wojciech
 * @version 1.0
 */
public class AppointmentsSummaryTableModel extends AbstractTableModel {

    /** Reference to the main {@link Calendar} containing all appointments. */
    private final Calendar calendar;

    /** List of summary records displayed in the table. */
    private final List<AppointmentSummary> summaries = new ArrayList<>();

    /**
     * Creates a new table model and builds the initial list of appointment summaries.
     *
     * @param calendar the calendar containing source appointment data
     */
    public AppointmentsSummaryTableModel(Calendar calendar) {
        this.calendar = calendar;
        rebuildSummaries();
    }

    /**
     * Rebuilds the internal list of {@link AppointmentSummary} records
     * based on all {@link Appointment} objects stored in the calendar.
     * <p>
     * This method extracts vehicle, owner, and appointment data and converts
     * them into lightweight summary entries suitable for table display.
     * </p>
     */
    private void rebuildSummaries() {
        summaries.clear();

        for (Appointment appointment : calendar.getAppointments()) {
            summaries.add(new AppointmentSummary(
                    appointment.getVehicle().getNumberPlate(),
                    appointment.getVehicle().getBrand(),
                    appointment.getVehicle().getModel(),
                    appointment.getVehicle().getOwner().getName() + " " +
                            appointment.getVehicle().getOwner().getSurname(),
                    appointment.getDate().toString(),
                    appointment.getTitle(),
                    appointment.getDescription()
            ));
        }
    }

    /**
     * Returns the number of summary records currently displayed in the table.
     *
     * @return number of table rows
     */
    @Override
    public int getRowCount() {
        return summaries.size();
    }

    /**
     * Returns the number of columns of the summary table.
     * <p>
     * The columns represent: number plate, brand, model, owner, date, title, and description.
     * </p>
     *
     * @return number of table columns
     */
    @Override
    public int getColumnCount() {
        return 7;
    }

    /**
     * Returns the header name for a given column.
     *
     * @param columnIndex index of the column
     * @return name of the column, or an empty string if index is invalid
     */
    @Override
    public String getColumnName(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> "Number Plate";
            case 1 -> "Brand";
            case 2 -> "Model";
            case 3 -> "Owner";
            case 4 -> "Date";
            case 5 -> "Title";
            case 6 -> "Description";
            default -> "";
        };
    }

    /**
     * Returns the value displayed in a specified cell of the table.
     *
     * @param rowIndex    row index of the cell
     * @param columnIndex column index of the cell
     * @return cell value, or an empty string if indices are out of range
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        int i = 0;
        for (AppointmentSummary s : summaries) {
            if (i == rowIndex) {
                return switch (columnIndex) {
                    case 0 -> s.vehicleNumberPlate();
                    case 1 -> s.vehicleBrand();
                    case 2 -> s.vehicleModel();
                    case 3 -> s.ownerFullName();
                    case 4 -> s.date();
                    case 5 -> s.title();
                    case 6 -> s.description();
                    default -> "";
                };
            }
            i++;
        }
        return "";
    }

    /**
     * Refreshes the table contents by rebuilding the list of summary entries
     * and notifying all listeners that the model data has changed.
     */
    public void refresh() {
        rebuildSummaries();
        fireTableDataChanged();
    }
}
