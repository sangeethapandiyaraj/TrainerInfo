package com.example.TrainerInfo.Repository;

import com.example.TrainerInfo.Entity.TrainerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainerRepository extends JpaRepository<TrainerEntity,Integer> {

}
