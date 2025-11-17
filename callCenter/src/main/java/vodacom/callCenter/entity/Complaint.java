package vodacom.callCenter.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import vodacom.callCenter.enumeration.ComplaintStatus;
import vodacom.callCenter.enumeration.ComplaintType;
import vodacom.callCenter.enumeration.Gender;

@Entity
public class Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;

    private String msisdn;

    private String firstName;

    private String lastName;

    private Gender gender;

    private String province;

    private String town;

    private  String municipality;

    private  String content;

    private ComplaintType complaintType;

    private ComplaintStatus complaintStatus;

    private  String submissionDate;

    public Complaint() {
    }
    public Complaint(int id, String msisdn, String firstName, String lastName, Gender gender, String province, String town, String municipality, String content, ComplaintType complaintType, ComplaintStatus complaintStatus, String submissionDate) {
        this.id = id;
        this.msisdn = msisdn;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.province = province;
        this.town = town;
        this.municipality = municipality;
        this.content = content;
        this.complaintType = complaintType;
        this.complaintStatus = complaintStatus;
        this.submissionDate = submissionDate;
    }

    public int getId() {
        return id;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public String getProvince() {
        return province;
    }

    public String getTown() {
        return town;
    }

    public String getMunicipality() {
        return municipality;
    }

    public String getContent() {
        return content;
    }

    public ComplaintType getComplaintType() {
        return complaintType;
    }

    public ComplaintStatus getComplaintStatus() {
        return complaintStatus;
    }

    public String getSubmissionDate() {
        return submissionDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setComplaintType(ComplaintType complaintType) {
        this.complaintType = complaintType;
    }

    public void setComplaintStatus(ComplaintStatus complaintStatus) {
        this.complaintStatus = complaintStatus;
    }

    public void setSubmissionDate(String submissionDate) {
        this.submissionDate = submissionDate;
    }
}