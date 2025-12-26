package com.example.TrainerInfo.Service;

import com.example.TrainerInfo.Entity.TrainerEntity;
import com.example.TrainerInfo.Interface.TrainerInterface;
import com.example.TrainerInfo.Pojo.TrainerPojo;
import com.example.TrainerInfo.Repository.TrainerRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrainerService implements TrainerInterface
{
    @Autowired
    TrainerRepository trainerRepository;

        @Override
        public TrainerPojo saveTrainer(TrainerPojo trainerPojo) {
            TrainerEntity entity = new TrainerEntity();
            entity.setId(trainerPojo.getId());
            entity.setName(trainerPojo.getName());
            entity.setCourse(trainerPojo.getCourse());
            entity.setExperience(trainerPojo.getExperience());

            TrainerEntity savedEntity = trainerRepository.save(entity);
            trainerPojo.setId(savedEntity.getId());
            trainerPojo.setName(savedEntity.getName());
            trainerPojo.setCourse(savedEntity.getCourse());
            trainerPojo.setExperience(savedEntity.getExperience());
            return trainerPojo;
        }

    @Override
    public List<TrainerPojo> getAllTrainers() {
        return trainerRepository.findAll()
                .stream()
                .map(this::trainerPojo)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<TrainerPojo> getTrainerById(Integer id) {
        return trainerRepository.findById(id)
                .map(this::trainerPojo);
    }

    @Override
    public void deleteTrainerById(Integer id) {
          trainerRepository.deleteById(id);
    }

        private TrainerPojo trainerPojo(TrainerEntity entity) {
            TrainerPojo pojo = new TrainerPojo();
            pojo.setId(entity.getId());
            pojo.setName(entity.getName());
            pojo.setCourse(entity.getCourse());
            pojo.setExperience(entity.getExperience());
            return pojo;
        }
    }
