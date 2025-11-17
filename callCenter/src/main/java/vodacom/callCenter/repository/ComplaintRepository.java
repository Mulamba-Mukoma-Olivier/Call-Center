package vodacom.callCenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vodacom.callCenter.entity.Complaint;
import vodacom.callCenter.enumeration.ComplaintStatus;
import vodacom.callCenter.enumeration.ComplaintType;
import vodacom.callCenter.enumeration.Gender;

import java.util.List;
import java.util.Optional;

public interface ComplaintRepository extends JpaRepository<Complaint,Integer> {
    List<Complaint>  findBycomplaintType(ComplaintType complaintType);
    List<Complaint>  findBycomplaintStatus(ComplaintStatus complaintStatus);
    List<Complaint>  findByGender(Gender gender);
    List<Complaint>  findBysubmissionDate(String submissionDate);
    List<Complaint>  findByMsisdn(String msisdn);
    List<Complaint>  findByMunicipality(String municipality);
    List<Complaint>  findByProvince(String province);
    List<Complaint>  findByTown(String town);
    List<Complaint>  findByContentContains(String content);
    List<Complaint>  findByFirstName(String firstName);
    Optional<Complaint> findByMsisdnAndContent(String msisdn, String content);
//    List<Complaint>  findByComplaintType(String complaintType);
}
