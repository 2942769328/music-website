package com.example.yin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.yin.model.domain.PlayHistory;
import com.example.yin.common.R;

import java.util.List;

public interface PlayHistoryService extends IService<PlayHistory> {
    // 添加播放历史
    R addPlayHistory(PlayHistory playHistory);
    
    // 根据用户ID获取播放历史列表
    R getPlayHistoryByConsumerId(Integer consumerId);
    
    // 获取用户播放历史统计
    R getPlayHistoryStatistics(Integer consumerId);
}