package com.example.WaterQuality;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin
public class ComplaintController {

    private final ComplaintRepository repository;

    public ComplaintController(ComplaintRepository repository) {
        this.repository = repository;
    }

    // Submit complaint
    @PostMapping
    public Complaint submitComplaint(@RequestBody Complaint complaint) {

        complaint.setStatus(null);
        complaint.setStatus("Pending");

        return repository.save(complaint);
    }

    // View all complaints
    @GetMapping
    public List<Complaint> getComplaints() {
        return repository.findAll();
    }
    @DeleteMapping("/{id}")
public String deleteComplaint(@PathVariable Integer id) {
    if (!repository.existsById(id)) {
        throw new RuntimeException("Complaint not found");
    }

    repository.deleteById(id);
    return "Complaint deleted successfully";
}

    // Update complaint status
    @PutMapping("/{id}")
    public Complaint updateStatus(
            @PathVariable Integer id,
            @RequestParam String status) {

        Complaint complaint = repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Complaint not found"));

        complaint.setStatus(status);

        return repository.save(complaint);
    }
}