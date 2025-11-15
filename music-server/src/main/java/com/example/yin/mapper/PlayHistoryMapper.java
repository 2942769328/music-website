package com.example.yin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.yin.model.domain.PlayHistory;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PlayHistoryMapper extends BaseMapper<PlayHistory> {
    // 根据用户ID获取播放历史
    List<PlayHistory> selectByConsumerId(Integer consumerId);
    
    // 根据用户ID和歌曲ID获取最新播放记录
    PlayHistory selectLatestByConsumerIdAndSongId(Integer consumerId, Integer songId);
}