import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MojaAplikacja extends JFrame {

    private JTable tabela;
    private DefaultTableModel model;

    private final String url = System.getenv()
        .getOrDefault("DB_URL",
            "jdbc:postgresql://localhost:8090/szkolenie");

    private final String user = System.getenv()
        .getOrDefault("DB_USER", "admin");

    private final String password = System.getenv()
        .getOrDefault("DB_PASSWORD", "Admin123");

    public MojaAplikacja() {

        setTitle("Lista pracowników");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(
            new String[]{"ID", "Imię", "Nazwisko", "Stanowisko"}, 0
        );

        tabela = new JTable(model);

        JButton button = new JButton("Odśwież dane");

        button.addActionListener(e -> pobierzDane());

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(button, BorderLayout.SOUTH);

        pobierzDane();
    }

    private void pobierzDane() {

        buttonRefreshEnabled(false);

        SwingWorker<List<Object[]>, Void> worker =
            new SwingWorker<>() {

            @Override
            protected List<Object[]> doInBackground()
                    throws Exception {

                List<Object[]> dane = new ArrayList<>();

                String sql = """
                    SELECT id, imie, nazwisko, stanowisko
                    FROM pracownicy
                    ORDER BY id
                    """;

                try (Connection conn =
                         DriverManager.getConnection(
                             url, user, password);

                     PreparedStatement stmt =
                         conn.prepareStatement(sql);

                     ResultSet rs = stmt.executeQuery()) {

                    while (rs.next()) {

                        dane.add(new Object[]{
                            rs.getInt("id"),
                            rs.getString("imie"),
                            rs.getString("nazwisko"),
                            rs.getString("stanowisko")
                        });
                    }
                }

                return dane;
            }

            @Override
            protected void done() {

                try {
                    List<Object[]> dane = get();

                    model.setRowCount(0);

                    for (Object[] rekord : dane) {
                        model.addRow(rekord);
                    }

                } catch (Exception e) {

                    JOptionPane.showMessageDialog(
                        MojaAplikacja.this,
                        e.getMessage(),
                        "Błąd PostgreSQL",
                        JOptionPane.ERROR_MESSAGE
                    );

                } finally {
                    buttonRefreshEnabled(true);
                }
            }
        };

        worker.execute();
    }

    private void buttonRefreshEnabled(boolean enabled) {
        // Przycisk odświeżania
        for (Component c : getContentPane().getComponents()) {
            if (c instanceof JButton) {
                c.setEnabled(enabled);
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MojaAplikacja().setVisible(true);
        });
    }
}