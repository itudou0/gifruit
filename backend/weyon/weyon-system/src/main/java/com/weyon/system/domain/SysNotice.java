package com.weyon.system.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.weyon.common.core.domain.BaseEntity;
import com.weyon.common.xss.Xss;

/**
 * 通知公告表 sys_notice
 * 
 * @author weyon
 */
public class SysNotice extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 公告ID */
    private Long noticeId;

    /** 公告标题 */
    private String noticeTitle;

    /** 公告类型（1通知 2公告） */
    private String noticeType;

    /** 公告内容 */
    private String noticeContent;

    /** 公告状态（0正常 1关闭） */
    private String status;

    /** 接收范围（ALL全部 ROLE按角色 DEPT按部门 USER按用户） */
    private String receiveScope;

    /** 接收对象ID数组（角色/部门/用户ID，仅用于提交） */
    private Long[] receiveIds;

    /** 是否已读 */
    @JsonProperty("isRead")
    private boolean isRead;

    public Long getNoticeId(){
        return noticeId;
    }

    public void setNoticeId(Long noticeId){
        this.noticeId = noticeId;
    }

    public void setNoticeTitle(String noticeTitle){
        this.noticeTitle = noticeTitle;
    }

    @Xss(message = "公告标题不能包含脚本字符")
    @NotBlank(message = "公告标题不能为空")
    @Size(min = 0, max = 50, message = "公告标题不能超过50个字符")
    public String getNoticeTitle(){
        return noticeTitle;
    }

    public void setNoticeType(String noticeType){
        this.noticeType = noticeType;
    }

    public String getNoticeType(){
        return noticeType;
    }

    public void setNoticeContent(String noticeContent){
        this.noticeContent = noticeContent;
    }

    public String getNoticeContent(){
        return noticeContent;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    public String getReceiveScope(){
        return receiveScope;
    }

    public void setReceiveScope(String receiveScope){
        this.receiveScope = receiveScope;
    }

    public Long[] getReceiveIds(){
        return receiveIds;
    }

    public void setReceiveIds(Long[] receiveIds){
        this.receiveIds = receiveIds;
    }

    public boolean getIsRead(){
        return isRead;
    }

    public void setIsRead(boolean isRead){
        this.isRead = isRead;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("noticeId", getNoticeId())
            .append("noticeTitle", getNoticeTitle())
            .append("noticeType", getNoticeType())
            .append("noticeContent", getNoticeContent())
            .append("status", getStatus())
            .append("receiveScope", getReceiveScope())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
