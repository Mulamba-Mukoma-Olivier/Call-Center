package vodacom.callCenter.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vodacom.callCenter.entity.Complaint;
import vodacom.callCenter.service.ComplaintService;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping(path = "complaint")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping
    public void createComplaint(@RequestBody Complaint  complaint){
        this.complaintService.createComplaint(complaint);
    }

    @GetMapping
    public List<Complaint>  getAllComplaints(){
        return this.complaintService.getAllComplaints();
    }

    @GetMapping(path = "{id}")
    public Optional<Complaint> getOneComplaint(@PathVariable int id){
        return  this.complaintService.getOneComplaint(id);
    }

    @ResponseStatus(value = HttpStatus.GONE)
    @DeleteMapping(path = "{id}")
    public void deleteComplaint(@PathVariable int id){
        this.complaintService.deleteComplaint(id);
    }

    @ResponseStatus( value = HttpStatus.ACCEPTED )
    @PutMapping(path = "{id}")
    public void updateComplaint(@RequestBody Complaint complaint ,@PathVariable int id){
        this.complaintService.updateComplaint(complaint,id);
    }

    @GetMapping(path = "{targetedField}/{pattern}")
    public List<Complaint>  search(@PathVariable String pattern , @PathVariable String targetedField){
        return this.complaintService.search(pattern,targetedField);
    }
}
