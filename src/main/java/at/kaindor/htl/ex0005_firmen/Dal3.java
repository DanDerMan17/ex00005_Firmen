package at.kaindor.htl.ex0005_firmen;

import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Profile("Dal3")
@Transactional
public class Dal3 implements IDal{

    @Autowired
    private EntityManager em;

    @Override
    public void createTable() {

    }

    @Override
    public void insertData(List<Company> companies) {

        for (Company c : companies) {
            em.persist(c);
        }

        System.out.println("DONE: " + companies.size() + " Firmen eingefügt (Dal3)");

    }

    @Override
    public List<Company> getAllData() {
        return em.createQuery("SELECT c FROM Company c", Company.class).getResultList();
    }
}
