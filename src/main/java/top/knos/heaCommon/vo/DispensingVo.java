package top.knos.heaCommon.vo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

/**
 * 药房发药
 */
public class DispensingVo {
    private Integer id;


    private Date createAt;
    private Date updateAt;
}
