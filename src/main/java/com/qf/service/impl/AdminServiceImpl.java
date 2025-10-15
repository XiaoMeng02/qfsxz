package com.qf.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qf.mapper.AdminMapper;
import com.qf.pojo.Admin;
import com.qf.service.AdminService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {
    @Resource
    AdminMapper am;

    @Override
    public Admin login(Admin admin) {
        return am.login(admin);
    }
    @Override
    public PageInfo<Admin> queryAdminAll(Admin admin, Integer pageNum, Integer limit) {
        PageHelper.startPage(pageNum,limit);
        List<Admin> adminList = am.queryAdminInfoAll(admin);
        return new PageInfo<>(adminList) ;
    }
    @Override
    public Admin queryUserByNameAndPassword(String username, String password) {
        return am.queryUserByNameAndPassword(username,password);
    }

}
