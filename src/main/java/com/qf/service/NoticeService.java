package com.qf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;
import com.qf.pojo.Admin;
import com.qf.pojo.Notice;

import java.util.List;

public interface NoticeService extends IService<Notice> {

    /**
     * 查询所有公告
     */
    PageInfo<Notice> queryAllNotice(Notice notice,Integer pageNum,Integer limit);

}
