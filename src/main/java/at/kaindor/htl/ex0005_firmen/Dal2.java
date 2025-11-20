package at.kaindor.htl.ex0005_firmen;

import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Profile("Dal2")
public class Dal2 implements IDal{

    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;

    public Dal2(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);

        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("company")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public void createTable() {

        jdbcTemplate.execute("DROP TABLE IF EXISTS company CASCADE");

        String createTableSQL = """
                CREATE TABLE company (
                    id BIGSERIAL PRIMARY KEY,
                    company_name VARCHAR(255),
                    email VARCHAR(255),
                    company_foundation DATE,
                    sales_volume INTEGER,
                    country VARCHAR(255),
                    boss VARCHAR(255)
                )
                """;

        jdbcTemplate.execute(createTableSQL);

        System.out.println("Tabelle 'company' erstellt");
    }

    @Override
    public void insertData(List<Company> companies) {

        for (Company c : companies) {
            Map<String, Object> params = new HashMap<>();

            params.put("company_name", c.getCompanyName());
            params.put("email", c.getEmail());
            params.put("company_foundation", c.getCompanyFoundation());
            params.put("sales_volume", c.getSalesVolume());
            params.put("country", c.getCountry());
            params.put("boss", c.getBoss());

            simpleJdbcInsert.execute(params);
        }

        System.out.println("DONE: " + companies.size() + " Firmen eingefügt (Dal2)");
    }

    @Override
    public List<Company> getAllData() {

        String sql = "SELECT * FROM company";

        RowMapper<Company> mapper = (rs, rowNum) -> {

            Company company = new Company();

            company.setId(rs.getLong("id"));
            company.setCompanyName(rs.getString("company_name"));
            company.setEmail(rs.getString("email"));

            LocalDate date = rs.getDate("company_foundation").toLocalDate();
            if (date != null) company.setCompanyFoundation(date);

            company.setSalesVolume(rs.getInt("sales_volume"));
            company.setCountry(rs.getString("country"));
            company.setBoss(rs.getString("boss"));

            return company;
        };

        return jdbcTemplate.query(sql, mapper);
    }
}
