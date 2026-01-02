package com.example.TrainerInfo.Service;

import com.example.TrainerInfo.Entity.AddressEntity;
import com.example.TrainerInfo.Entity.TrainerEntity;
import com.example.TrainerInfo.Interface.TrainerInterface;
import com.example.TrainerInfo.Pojo.AddressPojo;
import com.example.TrainerInfo.Pojo.TrainerPojo;
import com.example.TrainerInfo.Repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainerService implements TrainerInterface {

    @Autowired
    private TrainerRepository trainerRepository;

    @Override
    public TrainerPojo saveTrainer(TrainerPojo pojo) {

        AddressEntity address = new AddressEntity();
        address.setFlatNo(pojo.getAddress().getFlatNo());
        address.setArea(pojo.getAddress().getArea());
        address.setCity(pojo.getAddress().getCity());
        address.setState(pojo.getAddress().getState());
        address.setCountry(pojo.getAddress().getCountry());

        TrainerEntity entity = new TrainerEntity();
        entity.setId(pojo.getId());
        entity.setName(pojo.getName());
        entity.setCourse(pojo.getCourse());
        entity.setExperience(pojo.getExperience());
        entity.setAddress(address);

        TrainerEntity saved = trainerRepository.save(entity);
        return mapToPojo(saved);
    }

    @Override
    public List<TrainerPojo> getAllTrainers() {
        return trainerRepository.findAll()
                .stream()
                .map(this::mapToPojo)
                .toList();
    }

    @Override
    public Optional<TrainerPojo> getTrainerById(Integer id) {
        return trainerRepository.findById(id).map(this::mapToPojo);
    }

    @Override
    public void deleteTrainerById(Integer id) {
        trainerRepository.deleteById(id);
    }

    private TrainerPojo mapToPojo(TrainerEntity entity) {
        AddressPojo address = new AddressPojo(
                entity.getAddress().getFlatNo(),
                entity.getAddress().getArea(),
                entity.getAddress().getCity(),
                entity.getAddress().getState(),
                entity.getAddress().getCountry()
        );

        return new TrainerPojo(
                entity.getId(),
                entity.getName(),
                entity.getCourse(),
                entity.getExperience(),
                address
        );
    }
}
