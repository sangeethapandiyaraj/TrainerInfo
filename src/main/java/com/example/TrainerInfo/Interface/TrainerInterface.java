package com.example.TrainerInfo.Interface;

import com.example.TrainerInfo.Pojo.TrainerPojo;
import java.util.List;
import java.util.Optional;

public interface TrainerInterface {
    TrainerPojo saveTrainer(TrainerPojo trainerPojo);
    List<TrainerPojo> getAllTrainers();
    Optional<TrainerPojo> getTrainerById(Integer id);
    void deleteTrainerById(Integer id);
}
