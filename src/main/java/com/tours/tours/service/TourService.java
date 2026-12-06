package com.tours.tours.service;

import com.tours.tours.dao.TourRespository;
import com.tours.tours.entity.Tour;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TourService {

    private TourRespository tourRespository;

    @Autowired
    public TourService(TourRespository tourRespository){
        this.tourRespository = tourRespository;
    }

    public List<Tour> getAllTours(){
        return tourRespository.findAll();
    }
}
