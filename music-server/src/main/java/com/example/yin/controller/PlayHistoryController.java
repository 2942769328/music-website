package com.example.yin.controller;

import com.example.yin.model.domain.PlayHistory;
import com.example.yin.service.PlayHistoryService;
import com.example.yin.common.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class PlayHistoryController {
    
    @Autowired
    private PlayHistoryService playHistoryService;
    
    // 添加播放历史
    @PostMapping("/playHistory/add")
    public R addPlayHistory(@RequestBody PlayHistory playHistory) {
        return playHistoryService.addPlayHistory(playHistory);
    }
    
    // 根据用户ID获取播放历史列表
    @GetMapping("/playHistory/detail")
    public R getPlayHistoryByConsumerId(@RequestParam Integer consumerId) {
        return playHistoryService.getPlayHistoryByConsumerId(consumerId);
    }
    
    // 获取用户播放历史统计
    @GetMapping("/playHistory/statistics")
    public R getPlayHistoryStatistics(@RequestParam Integer consumerId) {
        return playHistoryService.getPlayHistoryStatistics(consumerId);
    }
}