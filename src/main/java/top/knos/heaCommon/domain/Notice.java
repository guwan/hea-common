package top.knos.heaCommon.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

/**
 * 通知，
 */
@Entity(name = "hea_advice")
public class Notice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    //范围，toALL  ,toUser
    private String scope;
    private String userId;

    private Date createAt;
    private Integer createBy;
    private Date updateAt;
    private Integer updateBy;
}
