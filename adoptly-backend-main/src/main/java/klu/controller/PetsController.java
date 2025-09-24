package klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import klu.model.Pets;
import klu.model.PetsManager;

@RestController
@RequestMapping("/pets")
@CrossOrigin(origins = "http://localhost:5173")
public class PetsController {

    @Autowired
    PetsManager JM;

    @PostMapping("/insert")
    public String insert(@RequestBody Pets pet) {
        return JM.insertJob(pet);
    }

    @GetMapping("/readpet")
    public String readPets() {
        return JM.readPets();
    }

    @GetMapping("/getpet/{id}")
    public String getPetById(@PathVariable("id") Long id) {
        return JM.getPetDetaisbyId(id);
    }

    @PutMapping("/update")
    public String updatePet(@RequestBody Pets pet) {
        return JM.updatePet(pet);
    }

    @DeleteMapping("/delete/{id}")
    public String deletePet(@PathVariable("id") Long id) {
        return JM.deletePet(id);
    }
}
