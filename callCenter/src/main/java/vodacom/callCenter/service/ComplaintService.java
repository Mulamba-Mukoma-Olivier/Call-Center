package vodacom.callCenter.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import vodacom.callCenter.entity.Complaint;
import vodacom.callCenter.enumeration.Gender;
import vodacom.callCenter.repository.ComplaintRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    public Complaint createComplaint(Complaint complaint) {
        Optional<Complaint> existing = complaintRepository.findByMsisdnAndContent(
                complaint.getMsisdn().trim(),
                complaint.getContent().trim()
        );

        if (existing.isPresent()) {
            throw new RuntimeException("Duplicate complaint detected!");
        }

        return complaintRepository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return this.complaintRepository.findAll();
    }

    public Optional<Complaint> getOneComplaint(int id) {
        return this.complaintRepository.findById(id);
    }

    public void deleteComplaint(int id) {
        this.complaintRepository.deleteById(id);
    }

    public void updateComplaint(Complaint complaint , int id) {
        Complaint new_complaint = this.getOneComplaint(id).get();
        if(new_complaint != null){
            new_complaint.setComplaintStatus(complaint.getComplaintStatus());
            new_complaint.setComplaintType(complaint.getComplaintType());
            new_complaint.setGender(Gender.valueOf(String.valueOf(complaint.getGender())));
            new_complaint.setLastName(complaint.getLastName());
            new_complaint.setFirstName(complaint.getFirstName());
            new_complaint.setMunicipality(complaint.getMunicipality());
            new_complaint.setProvince(complaint.getProvince());
            new_complaint.setTown(complaint.getTown());
            new_complaint.setMsisdn(complaint.getMsisdn());
            new_complaint.setSubmissionDate(complaint.getSubmissionDate());
            new_complaint.setContent(complaint.getContent());
            this.complaintRepository.save(new_complaint);
        }

    }

    public List<Complaint> search(String pattern,String targetedField){
        if (targetedField.contains("msisdn")){
            return  this.complaintRepository.findByMsisdn(pattern);
        }else if(targetedField.contains("content")){
            return this.complaintRepository.findByContentContains(pattern);
        }
        else  if(targetedField.contains("town")){
            return this.complaintRepository.findByTown(pattern);
        }else if(targetedField.contains("province")){
            return this.complaintRepository.findByProvince(pattern);
        }else  if(targetedField.contains("municipality")){
            return this.complaintRepository.findByMunicipality(pattern);
        }else if(targetedField.contains("submissionDate")){
            return this.complaintRepository.findBysubmissionDate(pattern);
        }
        else if(targetedField.contains("firstName")){
            return this.complaintRepository.findByFirstName(pattern);
        }
        return null;
    }
}
