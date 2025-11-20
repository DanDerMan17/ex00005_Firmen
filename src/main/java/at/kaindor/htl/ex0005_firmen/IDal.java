package at.kaindor.htl.ex0005_firmen;

import java.util.List;

public interface IDal {

    public void createTable();
    public void insertData(List<Company> companies);
    public List<Company> getAllData();

}
