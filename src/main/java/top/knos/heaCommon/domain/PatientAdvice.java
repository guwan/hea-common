package top.knos.heaCommon.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

/**
 * 患者医嘱
 */
@Entity(name = "hea_patient_advice")
public class PatientAdvice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    private Date createAt;
    private Integer createBy;
    private Date updateAt;
    private Integer updateBy;
}
