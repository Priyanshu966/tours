package com.tours.tours.dao;

import com.tours.tours.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TourRespository extends JpaRepository<Tour,String>{

}