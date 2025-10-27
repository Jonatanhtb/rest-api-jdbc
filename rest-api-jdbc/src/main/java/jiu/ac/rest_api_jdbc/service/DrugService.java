package jiu.ac.rest_api_jdbc.service;

import jiu.ac.rest_api_jdbc.model.Drug;
import jiu.ac.rest_api_jdbc.repository.DrugRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DrugService {

    @Autowired
    private DrugRepository drugRepository;

    public List<Drug> getAllDrugs() {
        return drugRepository.findAll();
    }

    public Drug getDrugById(int id) {
        Drug drug = drugRepository.findById(id);
        String newDrugName = drug.getDrugName() + "_checked";
        drug.setDrugName(newDrugName);
        return drug;
    }

    public int addDrug(Drug drug) {
        return drugRepository.save(drug);
    }

    public int updateDrug(Drug drug) {
        return drugRepository.update(drug);
    }

    public int deleteDrug(int id) {
        return drugRepository.delete(id);
    }
}
