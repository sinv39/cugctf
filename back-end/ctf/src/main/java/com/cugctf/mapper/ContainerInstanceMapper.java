package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.ContainerInstance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 容器实例数据访问层
 */
@Mapper
public interface ContainerInstanceMapper extends BaseMapper<ContainerInstance> {
    
    /**
     * 根据队伍ID和题目ID查找容器实例
     */
    @Select("SELECT * FROM container_instances WHERE team_id = #{teamId} AND problem_id = #{problemId}")
    ContainerInstance findByTeamIdAndProblemId(@Param("teamId") Long teamId, @Param("problemId") Long problemId);
    
    /**
     * 根据容器ID查找容器实例
     */
    @Select("SELECT * FROM container_instances WHERE container_id = #{containerId}")
    ContainerInstance findByContainerId(@Param("containerId") String containerId);
}
