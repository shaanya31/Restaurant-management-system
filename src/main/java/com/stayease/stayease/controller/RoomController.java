package com.stayease.stayease.controller;

import com.stayease.stayease.entity.Room;
import com.stayease.stayease.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RoomController {

    @Autowired
    private RoomRepository roomRepository;

    @GetMapping("/")
    public String home(Model model) {

        var rooms = roomRepository.findAll();

        long totalRooms = rooms.size();

        long availableRooms =
                rooms.stream()
                        .filter(Room::isAvailability)
                        .count();

        long occupiedRooms = totalRooms - availableRooms;

        model.addAttribute("rooms", rooms);

        model.addAttribute("totalRooms", totalRooms);

        model.addAttribute("availableRooms", availableRooms);

        model.addAttribute("occupiedRooms", occupiedRooms);

        return "index";
    }

    @GetMapping("/add-room")
    public String addRoomForm(Model model) {

        model.addAttribute("room", new Room());

        return "add-room";
    }

    @PostMapping("/save-room")
    public String saveRoom(@ModelAttribute Room room) {

        roomRepository.save(room);

        return "redirect:/";
    }

    @GetMapping("/delete-room/{id}")
    public String deleteRoom(@PathVariable Long id){

        roomRepository.deleteById(id);

        return "redirect:/";
    }

    @GetMapping("/edit-room/{id}")
    public String editRoom(@PathVariable Long id, Model model){

        Room room = roomRepository.findById(id).orElse(null);

        model.addAttribute("room", room);

        return "edit-room";
    }

    @PostMapping("/update-room")
    public String updateRoom(@ModelAttribute Room room){

        roomRepository.save(room);

        return "redirect:/";
    }
}