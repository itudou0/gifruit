package com.weyon.system.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.weyon.system.domain.SysNotice;
import com.weyon.system.mapper.SysNoticeMapper;
import com.weyon.system.mapper.SysNoticeReceiveMapper;

/**
 * 公告 服务层实现
 * 
 * @author weyon
 */
@Service
public class SysNoticeService{
    @Autowired
    private SysNoticeMapper noticeMapper;

    @Autowired
    private SysNoticeReceiveMapper noticeReceiveMapper;

    /**
     * 查询公告信息
     * 
     * @param noticeId 公告ID
     * @return 公告信息
     */
    public SysNotice selectNoticeById(Long noticeId){
        SysNotice notice = noticeMapper.selectNoticeById(noticeId);
        if (notice != null){
            // 回显接收对象ID列表
            List<Long> targetIds = noticeReceiveMapper.selectTargetIdsByNoticeId(noticeId);
            notice.setReceiveIds(targetIds.toArray(new Long[0]));
        }
        return notice;
    }

    /**
     * 查询公告列表
     * 
     * @param notice 公告信息
     * @return 公告集合
     */
    public List<SysNotice> selectNoticeList(SysNotice notice){
        return noticeMapper.selectNoticeList(notice);
    }

    /**
     * 新增公告
     * 
     * @param notice 公告信息
     * @return 结果
     */
    @Transactional
    public int insertNotice(SysNotice notice){
        int rows = noticeMapper.insertNotice(notice);
        saveReceiveTargets(notice);
        return rows;
    }

    /**
     * 修改公告
     * 
     * @param notice 公告信息
     * @return 结果
     */
    @Transactional
    public int updateNotice(SysNotice notice){
        int rows = noticeMapper.updateNotice(notice);
        // 先清除旧接收对象，再保存新接收对象
        noticeReceiveMapper.deleteByNoticeId(notice.getNoticeId());
        saveReceiveTargets(notice);
        return rows;
    }

    /**
     * 删除公告对象
     * 
     * @param noticeId 公告ID
     * @return 结果
     */
    @Transactional
    public int deleteNoticeById(Long noticeId){
        noticeReceiveMapper.deleteByNoticeId(noticeId);
        return noticeMapper.deleteNoticeById(noticeId);
    }

    /**
     * 批量删除公告信息
     * 
     * @param noticeIds 需要删除的公告ID
     * @return 结果
     */
    @Transactional
    public int deleteNoticeByIds(Long[] noticeIds){
        noticeReceiveMapper.deleteByNoticeIds(noticeIds);
        return noticeMapper.deleteNoticeByIds(noticeIds);
    }

    /**
     * 保存公告接收对象（接收范围为全部时无需保存）
     * 
     * @param notice 公告信息
     */
    private void saveReceiveTargets(SysNotice notice){
        String scope = notice.getReceiveScope();
        Long[] receiveIds = notice.getReceiveIds();
        if (scope == null || "ALL".equals(scope)){
            return;
        }
        if (receiveIds == null || receiveIds.length == 0){
            return;
        }
        noticeReceiveMapper.insertBatch(notice.getNoticeId(), receiveIds);
    }
}