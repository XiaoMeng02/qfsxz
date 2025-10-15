package com.qf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qf.pojo.Admin;
import com.qf.pojo.ReaderInfo;
import org.apache.ibatis.annotations.Param;

public interface ReaderInfoService extends IService<ReaderInfo> {
    /**
     * 根据用户名和密码查询用户信息
     */
    ReaderInfo queryUserInfoByNameAndPassword(String username,String password);
}