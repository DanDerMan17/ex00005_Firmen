package at.kaindor.htl.ex0005_firmen;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
public class CompanyController {

    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    @GetMapping("/japan")
    public String companiesFromJapan(Model model) {
        model.addAttribute("count", service.countJapan());
        return "japan";
    }

    @GetMapping("/umsatz")
    public String lotOfSales(Model model) {
        model.addAttribute("count", service.countSales());
        return "umsatz";
    }

    @GetMapping("/old")
    public String oldCompanies(Model model) {
        model.addAttribute("count", service.countCompaniesBefore());
        return "old";
    }

}

