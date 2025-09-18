package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.PracticeContainerInstance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 训练容器实例数据访问层
 */
@Mapper
public interface PracticeContainerInstanceMapper extends BaseMapper<PracticeContainerInstance> {
    
    /**
     * 根据用户ID和题目ID查找容器实例
     */
    @Select("SELECT * FROM practice_container_instances WHERE user_id = #{userId} AND problem_id = #{problemId}")
    PracticeContainerInstance findByUserIdAndProblemId(@Param("userId") Long userId, @Param("problemId") Long problemId);
    
    /**
     * 根据容器ID查找容器实例
     */
    @Select("SELECT * FROM practice_container_instances WHERE container_id = #{containerId}")
    PracticeContainerInstance findByContainerId(@Param("containerId") String containerId);
}
