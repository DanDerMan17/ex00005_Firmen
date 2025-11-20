package at.kaindor.htl.ex0005_firmen;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final IDal dal;

    public CompanyService(IDal dal) {
        this.dal = dal;
    }

    public long countJapan() {
        return dal.getAllData().stream()
                .filter(company -> "Japan".equalsIgnoreCase(company.getCountry()))
                .count();
    }

    public long countSales() {
        return dal.getAllData().stream()
                .filter(company -> company.getSalesVolume() > 250_000_000)
                .count();
    }

    public int countCompaniesBefore() {

        List<Company> companies = dal.getAllData();

        int counter=0;

        for (Company company : companies) {
            if (company.getCompanyFoundation().getYear() < 1950) {
                counter++;
            }
        }

        return counter;
    }

}

