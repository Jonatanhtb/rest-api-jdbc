package jiu.ac.rest_api_jdbc.controller;

import jiu.ac.rest_api_jdbc.model.Drug;
import jiu.ac.rest_api_jdbc.service.DrugService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drugs")
public class DrugController {

    @Autowired
    private DrugService drugService;

    @GetMapping("/hello")
    public String helloDrug() {
        return "Hello from Drug Controller!";
    }

    @GetMapping
    public List<Drug> getAllDrugs() {
        return drugService.getAllDrugs();
    }

    @GetMapping("/{id}")
    public Drug getDrugById(@PathVariable int id) {
        return drugService.getDrugById(id);
    }

    @PostMapping
    public String addDrug(@RequestBody Drug drug) {
        drugService.addDrug(drug);
        return "Drug added successfully!";
    }

    @PutMapping("/{id}")
    public String updateDrug(@PathVariable int id, @RequestBody Drug drug) {
        drug.setDrugId(id);
        drugService.updateDrug(drug);
        return "Drug updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteDrug(@PathVariable int id) {
        drugService.deleteDrug(id);
        return "Drug deleted successfully!";
    }
}
