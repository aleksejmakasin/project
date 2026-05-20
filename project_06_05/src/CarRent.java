import javax.swing.*;
import java.util.ArrayList;

public class CarRent {

    private JPanel Rent;
    private JLabel name;
    private JComboBox carType;
    private JButton search;
    private JTextField weight;
    private JLabel massa;
    private JList list1;
    private JButton start;
    private JLabel information;
    private JLabel foto1;
    private JLabel foto2;

    ArrayList<Car> economyCars = new ArrayList<>();
    ArrayList<Car> businessCars = new ArrayList<>();
    ArrayList<Car> vans = new ArrayList<>();

    DefaultListModel<Car> model = new DefaultListModel<>();

    public CarRent() {

        foto2.setIcon(new ImageIcon("E:\\2025_26\\11klase\\Makasins\\project_06_05\\out\\production\\project_06_05\\F1-Logo.png"));
        foto1.setIcon(new ImageIcon("E:\\2025_26\\11klase\\Makasins\\project_06_05\\out\\production\\project_06_05\\iris-removebg-preview.png"));

        list1.setModel(model);

        economyCars.add(new EconomyCar("Toyota", "Yaris", 2018, 120000));
        economyCars.add(new EconomyCar("Honda", "Civic", 2016, 230000));
        economyCars.add(new EconomyCar("Hyundai", "i20", 2019, 90000));
        economyCars.add(new EconomyCar("Kia", "Rio", 2015, 250000));
        economyCars.add(new EconomyCar("Ford", "Focus", 2014, 270000));
        economyCars.add(new EconomyCar("Volkswagen", "Polo", 2020, 70000));
        economyCars.add(new EconomyCar("Renault", "Clio", 2017, 180000));
        economyCars.add(new EconomyCar("Peugeot", "208", 2016, 215000));
        economyCars.add(new EconomyCar("Skoda", "Fabia", 2021, 50000));
        economyCars.add(new EconomyCar("Toyota", "Corolla", 2013, 310000));

        businessCars.add(new BusinessCar("BMW", "X5", 2020, 50000));
        businessCars.add(new BusinessCar("Audi", "A6", 2019, 150000));
        businessCars.add(new BusinessCar("Mercedes", "E-Class", 2017, 220000));
        businessCars.add(new BusinessCar("Lexus", "RX350", 2018, 195000));
        businessCars.add(new BusinessCar("Tesla", "Model S", 2022, 30000));
        businessCars.add(new BusinessCar("Volvo", "XC90", 2016, 260000));
        businessCars.add(new BusinessCar("Porsche", "Cayenne", 2019, 110000));
        businessCars.add(new BusinessCar("Jaguar", "XF", 2015, 240000));
        businessCars.add(new BusinessCar("BMW", "7 Series", 2014, 320000));
        businessCars.add(new BusinessCar("Mercedes", "S-Class", 2018, 130000));

        vans.add(new Van("Ford", "Transit", 2019, 100000, 1500));
        vans.add(new Van("Mercedes", "Sprinter", 2018, 180000, 2500));
        vans.add(new Van("Volkswagen", "Crafter", 2016, 260000, 2200));
        vans.add(new Van("Renault", "Master", 2017, 200000, 1800));
        vans.add(new Van("Peugeot", "Boxer", 2015, 310000, 1600));
        vans.add(new Van("Citroen", "Jumper", 2018, 170000, 1700));
        vans.add(new Van("Fiat", "Ducato", 2021, 60000, 2100));
        vans.add(new Van("Opel", "Movano", 2014, 350000, 1900));
        vans.add(new Van("Toyota", "Proace", 2020, 95000, 1400));
        vans.add(new Van("Mercedes", "Vito", 2013, 420000, 1200));

        search.addActionListener(e -> {

            model.clear();

            String type = carType.getSelectedItem().toString();


            if (type.equals("Vans")) {

                if (weight.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(null,
                            "Ievadi massu!");

                    return;
                }

            } else {

                if (!weight.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(null,
                            "Massa tikai Vans!");

                    return;
                }
            }

            switch (type) {

                case "Premium cars":

                    for (Car c : businessCars) {
                        model.addElement(c);
                    }

                    break;

                case "Economy cars":

                    for (Car c : economyCars) {
                        model.addElement(c);
                    }

                    break;

                case "Vans":

                    for (Car c : vans) {
                        model.addElement(c);
                    }

                    break;
            }
        });

        start.addActionListener(e -> {

            Car selectedCar =
                    (Car) list1.getSelectedValue();

            if (selectedCar == null) {

                JOptionPane.showMessageDialog(null,
                        "Izvēlies automobili!");

                return;
            }


            if (selectedCar.getMileage() > 200000) {

                JOptionPane.showMessageDialog(null,
                        "Mašīna remontā");

                return;
            }

            String timeText =
                    JOptionPane.showInputDialog(
                            "Ievadi arendas laiku (min):"
                    );

            if (timeText == null || timeText.isEmpty()) {

                JOptionPane.showMessageDialog(null,
                        "Ievadi laiku!");

                return;
            }

            int time;

            try {

                time = Integer.parseInt(timeText);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null,
                        "Nepareizs laiks!");

                return;
            }

            double mass = 0;

            if (selectedCar instanceof Van) {

                try {

                    mass = Double.parseDouble(
                            weight.getText()
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(null,
                            "Ievadi massu!");

                    return;
                }

                Van van = (Van) selectedCar;

                if (mass > van.getMaxMass()) {

                    JOptionPane.showMessageDialog(null,
                            "Krāva ir lielāka par iespējamo!");

                    return;
                }
            }

            double total =
                    selectedCar.calculateRent(time, mass);

            information.setText(
                    "Kopēja summa: " + total + " EUR"
            );
        });
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("CarRent");

        frame.setContentPane(new CarRent().Rent);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.pack();

        frame.setSize(960, 500);

        frame.setVisible(true);
    }

    private void createUIComponents() {

        carType = new JComboBox();

        carType.addItem(" ");
        carType.addItem("Premium cars");
        carType.addItem("Economy cars");
        carType.addItem("Vans");
    }
}