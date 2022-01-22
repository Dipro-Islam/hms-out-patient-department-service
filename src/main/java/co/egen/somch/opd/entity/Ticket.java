package co.egen.somch.opd.entity;

import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.math.BigInteger;

@Entity
@Table(name = "opd_ticket")
@ToString
@Data
public class Ticket extends Auditable {
    
    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    private Integer price;
    
    @Column(name = "patientRegId")
    private String patientRegId;
    
    @Column(name = "patient_name")
    private String patientName;
    
    @Column(name = "department_id")
    private String departmentId;
    
    @Column(name = "department_name")
    private String departmentName;
    
    
    
}
