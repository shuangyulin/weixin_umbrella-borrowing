package com.dao;

import com.entity.YusanzujieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YusanzujieVO;
import com.entity.view.YusanzujieView;


/**
 * 雨伞租借
 * 
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface YusanzujieDao extends BaseMapper<YusanzujieEntity> {
	
	List<YusanzujieVO> selectListVO(@Param("ew") Wrapper<YusanzujieEntity> wrapper);
	
	YusanzujieVO selectVO(@Param("ew") Wrapper<YusanzujieEntity> wrapper);
	
	List<YusanzujieView> selectListView(@Param("ew") Wrapper<YusanzujieEntity> wrapper);

	List<YusanzujieView> selectListView(Pagination page,@Param("ew") Wrapper<YusanzujieEntity> wrapper);

	
	YusanzujieView selectView(@Param("ew") Wrapper<YusanzujieEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YusanzujieEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YusanzujieEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YusanzujieEntity> wrapper);



}
