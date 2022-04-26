package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_physical_finding_info")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PhysicalFinding extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "prescription_id")
    private String prescription_id;  // todo

    @Column(name = "admission_id")
    private String admission_id; // todo

    @Column(name = "dynamic_group_id")
    private String dynamicGroupId;

    @Column(name = "dynamic_group_text")
    private String dynamicGroupText;

    @Column(name = "dynamic_group_details_id")
    private String dynamicGroup_details_id; // todo

    @Column(name = "dynamic_group_details_txt")
    private String dynamicGroupDetailsTxt;

    @Column(name = "dynamic_group_details_list_id")
    private String dynamicGroup_details_list_id; // todo

    @Column(name = "dyn_group_dtl_list_txt")
    private String dynGroupDtlListTxt;

    @Column(name = "serial_no")
    private String serialNo;

    @Column(name = "eye_indicator")
    private String eyeIndicator;

    @Column(name = "other_value")
    private String otherValue;

}
