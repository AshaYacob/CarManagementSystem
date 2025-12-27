import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class CarForm extends JFrame {

    private JTextField txtBrand, txtModel, txtYear, txtPlate;
    private JTable table;
    private DefaultTableModel model;

    public CarForm() {
        setTitle("SmartDrive Rentals - Car Registration");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        formPanel.add(new JLabel("Brand:"));
        txtBrand = new JTextField();
        formPanel.add(txtBrand);

        formPanel.add(new JLabel("Model:"));
        txtModel = new JTextField();
        formPanel.add(txtModel);

        formPanel.add(new JLabel("Year:"));
        txtYear = new JTextField();
        formPanel.add(txtYear);

        formPanel.add(new JLabel("Plate Number:"));
        txtPlate = new JTextField();
        formPanel.add(txtPlate);

        JButton btnRegister = new JButton("Register Car");
        JButton btnView = new JButton("View Cars");

        formPanel.add(btnRegister);
        formPanel.add(btnView);

        add(formPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{"ID", "Brand", "Model", "Year", "Plate"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== BUTTON ACTIONS =====
        btnRegister.addActionListener(e -> registerCar());
        btnView.addActionListener(e -> loadCars());

        setVisible(true);
    }

    private void registerCar() {
        if (txtBrand.getText().isEmpty() ||
            txtModel.getText().isEmpty() ||
            txtYear.getText().isEmpty() ||
            txtPlate.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
            return;
        }

        try {
            String brand = txtBrand.getText();
            String modelTxt = txtModel.getText();
            int year = Integer.parseInt(txtYear.getText());
            String plate = txtPlate.getText();

            Car car = new Car(brand, modelTxt, year, plate);

            Connection con = DBConnection.getConnection();
            String sql =
                    "INSERT INTO cars (brand, model, year, plate_number) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, car.getBrand());
            pst.setString(2, car.getModel());
            pst.setInt(3, car.getYear());
            pst.setString(4, car.getPlateNumber());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Car registered successfully!");

            clearFields();
            con.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Year must be a number!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Database error!");
        }
    }

    private void loadCars() {
        model.setRowCount(0);

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM cars");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getString("plate_number")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Failed to load cars!");
        }
    }

    private void clearFields() {
        txtBrand.setText("");
        txtModel.setText("");
        txtYear.setText("");
        txtPlate.setText("");
    }
}
