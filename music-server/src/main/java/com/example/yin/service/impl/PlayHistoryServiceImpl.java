package com.example.yin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.yin.mapper.PlayHistoryMapper;
import com.example.yin.model.domain.PlayHistory;
import com.example.yin.service.PlayHistoryService;
import com.example.yin.common.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayHistoryServiceImpl extends ServiceImpl<PlayHistoryMapper, PlayHistory> implements PlayHistoryService {
    
    @Autowired
    private PlayHistoryMapper playHistoryMapper;
    
    @Override
    public R addPlayHistory(PlayHistory playHistory) {
        // 检查是否存在相同的播放记录，如果存在则更新播放时长和时间
        PlayHistory existingHistory = playHistoryMapper.selectLatestByConsumerIdAndSongId(
            playHistory.getConsumerId(), playHistory.getSongId());
        
        if (existingHistory != null) {
            // 更新现有记录
            existingHistory.setPlayTime(playHistory.getPlayTime());
            existingHistory.setUpdateTime(new java.util.Date());
            playHistoryMapper.updateById(existingHistory);
        } else {
            // 添加新记录
            playHistoryMapper.insert(playHistory);
        }
        
        return R.success("添加播放历史成功");
    }
    
    @Override
    public R getPlayHistoryByConsumerId(Integer consumerId) {
        List<PlayHistory> playHistoryList = playHistoryMapper.selectByConsumerId(consumerId);
        return R.success(playHistoryList.toString());
    }
    
    @Override
    public R getPlayHistoryStatistics(Integer consumerId) {
        // 这里可以实现更复杂的统计逻辑
        // 例如：总播放时长、播放次数最多的歌曲、播放次数最多的歌手等
        // 目前先返回简单的统计信息
        List<PlayHistory> playHistoryList = playHistoryMapper.selectByConsumerId(consumerId);
        int totalPlayTime = 0;
        int totalPlayCount = playHistoryList.size();
        
        for (PlayHistory history : playHistoryList) {
            totalPlayTime += history.getPlayTime();
        }
        
        return R.success("获取播放历史统计成功", com.google.common.collect.ImmutableMap.builder()
            .put("totalPlayTime", totalPlayTime)
            .put("totalPlayCount", totalPlayCount)
            .put("playHistoryList", playHistoryList)
            .build());
    }
}