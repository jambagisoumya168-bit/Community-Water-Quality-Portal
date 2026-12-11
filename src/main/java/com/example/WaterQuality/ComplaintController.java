package com.example.WaterQuality;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin
public class ComplaintController {

    private List<Complaint> complaints = new ArrayList<>();
    private int nextId = 1;

    // Submit a new complaint
    @PostMapping
    public Complaint submitComplaint(@RequestBody Complaint complaint) {

        complaint.setId(nextId++);
        complaint.setStatus("Pending");

        complaints.add(complaint);

        return complaint;
    }

    // View all complaints
    @GetMapping
    public List<Complaint> getComplaints() {
        return complaints;
    }

    // Update complaint status
    @PutMapping("/{id}")
    public Complaint updateStatus(
            @PathVariable int id,
            @RequestParam String status) {

        for (Complaint c : complaints) {
            if (c.getId() == id) {
                c.setStatus(status);
                return c;
            }
        }

        return null;
    }
}