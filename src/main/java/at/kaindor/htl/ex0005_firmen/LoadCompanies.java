package at.kaindor.htl.ex0005_firmen;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class LoadCompanies implements ApplicationRunner {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    private final ObjectMapper om;

    private IDal dal;

    public LoadCompanies(ObjectMapper om, IDal dal) {
        this.om = om;
        this.dal = dal;

        dal.createTable();
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Path path = Paths.get("companyList.json");
        List<Company> companies = om.readValue(path.toFile(), new TypeReference<List<Company>>() {}); // weil json mit eckige klammern beginnt

//        ClassPathResource resource = new ClassPathResource("companyList.json");
//        InputStream inputStream = resource.getInputStream();
//
//        List<Company> companies = om.readValue(inputStream, new TypeReference<List<Company>>() {});

        logger.info(" --> " + companies);

        dal.insertData(companies);
    }
}
