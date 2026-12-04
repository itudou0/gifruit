package com.weyon.system.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;

/**
 * 公告接收对象 数据层
 *
 * @author weyon
 */
public interface SysNoticeReceiveMapper{
    /**
     * 批量新增接收对象
     *
     * @param noticeId  公告ID
     * @param targetIds 接收对象ID数组
     * @return 结果
     */
    public int insertBatch(@Param("noticeId") Long noticeId, @Param("targetIds") Long[] targetIds);

    /**
     * 删除某公告的接收对象
     *
     * @param noticeId 公告ID
     * @return 结果
     */
    public int deleteByNoticeId(@Param("noticeId") Long noticeId);

    /**
     * 批量删除公告的接收对象
     *
     * @param noticeIds 公告ID数组
     * @return 结果
     */
    public int deleteByNoticeIds(@Param("noticeIds") Long[] noticeIds);

    /**
     * 查询某公告的接收对象ID列表
     *
     * @param noticeId 公告ID
     * @return 接收对象ID列表
     */
    public List<Long> selectTargetIdsByNoticeId(@Param("noticeId") Long noticeId);

    /**
     * 查询某公告的接收对象信息（含名称，用于回显）
     *
     * @param noticeId 公告ID
     * @param scope    接收范围类型
     * @return 接收对象信息列表
     */
    public List<Map<String, Object>> selectTargetsByNoticeId(@Param("noticeId") Long noticeId, @Param("scope") String scope);
}