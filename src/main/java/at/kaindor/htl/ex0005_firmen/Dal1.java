package at.kaindor.htl.ex0005_firmen;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
@Profile("Dal1")
public class Dal1 implements IDal {

    private final DataSource dataSource;
    private Connection connection;

    public Dal1(DataSource dataSource) {
        this.dataSource = dataSource;
        try {
            connection = dataSource.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException("Fehler beim Verbinden zur DB", e);
        }
    }

    @Override
    public void createTable() {
        try {
            Statement statement = connection.createStatement();

            statement.execute("DROP TABLE IF EXISTS company CASCADE");

            String createTableSQL = "CREATE TABLE company ("
                    + "id BIGSERIAL PRIMARY KEY, "
                    + "company_name VARCHAR(255), "
                    + "email VARCHAR(255), "
                    + "company_foundation DATE, "
                    + "sales_volume INTEGER, "
                    + "country VARCHAR(255), "
                    + "boss VARCHAR(255))";

            statement.execute(createTableSQL);
            statement.close();

            System.out.println("Tabelle 'company' erstellt");

        } catch (SQLException e) {
            throw new RuntimeException("Fehler beim erstellen der Tabelle 'company'", e);
        }
    }

    @Override
    public void insertData(List<Company> companies) {
        try {
            String insertSQL = "INSERT INTO company "
                    + "(company_name, email, company_foundation, sales_volume, country, boss) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            // Nutze einen seperaten Connection für die Inserts
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
                for (Company company : companies) {
                    preparedStatement.setString(1, company.getCompanyName());
                    preparedStatement.setString(2, company.getEmail());
                    preparedStatement.setDate(3, java.sql.Date.valueOf(company.getCompanyFoundation()));
                    preparedStatement.setInt(4, company.getSalesVolume());
                    preparedStatement.setString(5, company.getCountry());
                    preparedStatement.setString(6, company.getBoss());

                    preparedStatement.executeUpdate();
                }
            }

            System.out.println("DONE: " + companies.size() + " Firmen eingefügt (Dal1)");

        } catch (SQLException e) {
            throw new RuntimeException("Fehler beim Einfügen", e);
        }
    }

    @Override
    public List<Company> getAllData() {
        List<Company> companies = new ArrayList<>();

        try {
            String selectSQL = "SELECT * FROM company";

            try (Statement statement = connection.createStatement();
                 ResultSet rs = statement.executeQuery(selectSQL)) {

                while (rs.next()) {
                    Company company = new Company();
                    company.setId(rs.getLong("id"));
                    company.setCompanyName(rs.getString("company_name"));
                    company.setEmail(rs.getString("email"));

                    Date sqlDate = rs.getDate("company_foundation");
                    if (sqlDate != null) {
                        company.setCompanyFoundation(sqlDate.toLocalDate());
                    }

                    company.setSalesVolume(rs.getInt("sales_volume"));
                    company.setCountry(rs.getString("country"));
                    company.setBoss(rs.getString("boss"));

                    companies.add(company);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Fehler beim Abrufen der Daten", e);
        }

        return companies;
    }
}