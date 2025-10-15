package com.qf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;
import com.qf.pojo.Admin;

import java.util.List;

public interface AdminService extends IService<Admin> {
    Admin login(Admin admin);

    /**
     * 查询所有管理员（分页）
     */
    PageInfo<Admin> queryAdminAll(Admin admin, Integer pageNum, Integer limit);
    /**
     * 根据用户名和密码查询用户信息
     */
    Admin queryUserByNameAndPassword(String username,String password);
}
