package top.knos.heaCommon.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

/**
 * 医嘱字典
 */
@Entity(name = "dict_advice")
public class Advice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String unitId;
    private String code;
    private String usedMark;
    private String orderStdcode;
    private String name;
    private String order1Class;
    private String order2Class;
    private String order3Class;
    private String shortName;
    private String orderUnit;
    private String orderDesc;
    private String stopMark;
    private String searchCode;
    private String groupPrice;
    private String deptId;
    private String checkPos;
    private String checkNotice;
    private String sortCode;
    private String itemClass;
    private String autoRowid;
    private String dictOrderItemoid;
    private String deletedMark;
    private String createStation;
    private String updateStation;
    private String srvId;
    private String xmlData;
    private String py;
    private String wb;
    private String mutexCode;
    private String viewCode;
    private String cbMark;
    private String nofeeMark;
    private String freqMark;
    private String guideExcept;
    private String syncToken;

    private String createBy;
    private String updateBy;
    private Date createOn;
    private Date updateOn;

}
