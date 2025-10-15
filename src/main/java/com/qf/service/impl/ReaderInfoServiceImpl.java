package com.qf.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qf.mapper.ReaderInfoMapper;
import com.qf.pojo.ReaderInfo;
import com.qf.service.ReaderInfoService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
@Service
public class ReaderInfoServiceImpl extends ServiceImpl<ReaderInfoMapper, ReaderInfo> implements ReaderInfoService {
    @Resource
    ReaderInfoMapper rim;

    @Override
    public ReaderInfo queryUserInfoByNameAndPassword(String username, String password) {
        return rim.queryUserInfoByNameAndPassword(username, password);
    }
}
