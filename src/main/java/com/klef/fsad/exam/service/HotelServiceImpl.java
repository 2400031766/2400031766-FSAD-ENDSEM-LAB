package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel addHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            throw new IllegalArgumentException("Hotel ID must be provided manually and cannot be null");
        }
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel updateHotel(Integer id, Hotel hotelDetails) {
        Optional<Hotel> optionalHotel = hotelRepository.findById(id);
        if (optionalHotel.isPresent()) {
            Hotel existingHotel = optionalHotel.get();
            existingHotel.setName(hotelDetails.getName());
            existingHotel.setDate(hotelDetails.getDate());
            existingHotel.setStatus(hotelDetails.getStatus());
            existingHotel.setLocation(hotelDetails.getLocation());
            return hotelRepository.save(existingHotel);
        } else {
            throw new RuntimeException("Hotel not found with id: " + id);
        }
    }
}
