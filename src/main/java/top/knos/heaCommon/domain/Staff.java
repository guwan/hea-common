package top.knos.heaCommon.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

/**
 * 单机登录时，使用职工表的账号
 */
@Entity(name = "hea_staff")
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String jobNumber;

    private Date createAt;
    private Integer createBy;
    private Date updateAt;
    private Integer updateBy;
}
