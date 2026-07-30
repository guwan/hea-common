package top.knos.heaCommon.domain;

import jakarta.persistence.*;

import java.util.Date;

/**
 * 通知，
 */
@Entity(name = "hea_advice")
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * 内容标题
     */
    private String title;

    /**
     * 内容缩略名
     */
    private String slug;
    /**
     * 内容文字
     */
    @Column(columnDefinition = "MEDIUMTEXT")
    private String content;


    /**
     * content转成html格式
     */
    @Column(columnDefinition = "MEDIUMTEXT")
    private String renderedContent;
    /**
     * 摘要
     */
    @Column(nullable = false,columnDefinition="TEXT")
    private String summary;
    /**
     * 纯文本的摘要，不含html标签
     */
    @Column(columnDefinition="TEXT")
    private String rowSummary;

    @Column(nullable = false)
    private Boolean draft;

    private Date createAt;
    private Integer createBy;
    private Date updateAt;
    private Integer updateBy;
}
