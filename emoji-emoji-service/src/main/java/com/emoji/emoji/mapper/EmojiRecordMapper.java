package com.emoji.emoji.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.emoji.common.entity.EmojiRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmojiRecordMapper extends BaseMapper<EmojiRecord> {
    
    /**
     * 根据课程和时间段查询表情记录
     */
    @Select("SELECT * FROM emoji_record WHERE course_id = #{courseId} AND session_time >= #{startTime} AND session_time < #{endTime}")
    List<EmojiRecord> selectByCourseAndTime(@Param("courseId") Long courseId, 
                                           @Param("startTime") LocalDateTime startTime, 
                                           @Param("endTime") LocalDateTime endTime);
    
    /**
     * 统计课程的表情数据
     */
    @Select("SELECT emoji_type, COUNT(*) as count FROM emoji_record WHERE course_id = #{courseId} GROUP BY emoji_type")
    List<Map<String, Object>> countEmojiByCourse(@Param("courseId") Long courseId);
    
    /**
     * 检查用户是否已经提交过当前课程的表情
     */
    @Select("SELECT COUNT(*) FROM emoji_record WHERE anonymous_user_id = #{anonymousUserId} AND course_id = #{courseId} AND DATE(session_time) = CURDATE()")
    int countTodaySubmission(@Param("anonymousUserId") String anonymousUserId, 
                           @Param("courseId") Long courseId);
}
