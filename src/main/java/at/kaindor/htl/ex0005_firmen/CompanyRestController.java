package at.kaindor.htl.ex0005_firmen;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CompanyRestController {

    private final IDal dal;

    public CompanyRestController(IDal dal) {
        this.dal = dal;
    }

    @GetMapping("/companies")
    public List<Company> getAllCompanies() {
        return dal.getAllData();
    }
}
