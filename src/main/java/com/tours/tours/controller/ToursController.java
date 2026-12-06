package com.tours.tours.controller;

import com.tours.tours.entity.Tour;
import com.tours.tours.service.TourService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class ToursController {
    private TourService tourService;

    @Autowired
    public ToursController(TourService tourService){
        this.tourService = tourService;
    }

    @GetMapping
    public List<Tour> getAllTours(){
        return tourService.getAllTours();
    }




}
