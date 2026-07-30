package top.knos.heaCommon.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

/**
 * 药品字典
 */
@Entity(name = "dict_drug")
public class Drug {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String unitId;
    private String code;
    private String viewCode;
    private String name;
    private String alias;
    private String cmmCode;
    private String drugCmname;
    private String shortName;
    private String mainDrug;
    private String cwMark;
    private String searchCode;
    private String py;
    private String wb;
    private String cPy;
    private String cWb;
    private String py1;
    private String wb1;
    private String snPy;
    private String snWb;
    private String mdPy;
    private String mdWb;
    private String sortCode;
    private String countryMark;
    private String anathAmrk;
    private String skintestCode;
    private String highAlert;
    private String stopMark;
    private String nofmlMark;
    private String prvnMark;
    private String defUsage;
    private String orderType;
    private String effectType;
    private String hormone;
    private String atbMark;
    private String drugSpec;
    private String packNum;
    private String factPknum;
    private String packUnit;
    private String minUnit;
    private String dose;
    private String doseUnit;
    private String doseNosure;
    private String qualityDose;
    private String liquidDose;
    private String orderDosetype;
    private String status;
    private String auditMan;
    private java.sql.Date auditTime;
    private String hppdMark;
    private String divMark;
    private String pdtCode;
    private String expsNo;
    private String odtotalMark;
    private String exportPrice;
    private String minPrice;
    private String doseClass;
    private String manageClass;
    private String effectClass;
    private String doseDesc;
    private String nameLen;
    private String cmmSort;
    private String autoRowid;
    private String dictDrugItemoid;
    private String deletedMark;
    private String createStation;
    private String updateStation;
    private String srvId;
    private String xmlData;
    private String importMark;
    private String gmpMark;
    private String solventMark;
    private String infusionMark;
    private String skinMark;
    private String herbType;
    private String outinUse;
    private String orderdefDose;
    private String tenderMark;
    private String stdCode;
    private String addRate;
    private String approvalNo;
    private String importPrice;
    private String batchPrice;
    private String oldcode;
    private String nrnamemark;
    private String nrentertype;
    private String nrenterrate;
    private String atbdddExcept;
    private String stdSpec;
    private String lastBatchNo;
    private String ybCode;
    private String ybName;
    private String gjYbCode;
    private String gjYbName;
    private String storageConditions;
    private String natalksMark;
    private String duanelMark;
    private String bidWinningNumber;
    private String convertNum;
    private Date stopTime;
    private String syncToken;
    private String dlprocureMark;
    private String prvPlatformCode;
    private String yaojCode;
    private String yaojBwCode;
    private String ybType;
    private String defaultValidm;
    private String isSameTenderMark;
    private String dangLang;


    private String createBy;
    private String updateBy;
    private Date createOn;
    private Date updateOn;
}
