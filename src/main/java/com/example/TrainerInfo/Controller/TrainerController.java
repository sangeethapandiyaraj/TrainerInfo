package com.example.TrainerInfo.Controller;

import com.example.TrainerInfo.Interface.TrainerInterface;
import com.example.TrainerInfo.Pojo.TrainerPojo;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/trainers")
public class TrainerController {

    private final TrainerInterface trainerService;

    public TrainerController(TrainerInterface trainerService) {
        this.trainerService = trainerService;
    }

    @PostMapping
    public TrainerPojo saveTrainer(@RequestBody TrainerPojo trainerPojo) {
        return trainerService.saveTrainer(trainerPojo);
    }

    @GetMapping
    public List<TrainerPojo> getAllTrainers() {
        return trainerService.getAllTrainers();
    }

    @GetMapping("/{id}")
    public Optional<TrainerPojo> getTrainerById(@PathVariable Integer id) {
        return trainerService.getTrainerById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteTrainer(@PathVariable Integer id) {
        trainerService.deleteTrainerById(id);
        return "Trainer deleted successfully";
    }
}
