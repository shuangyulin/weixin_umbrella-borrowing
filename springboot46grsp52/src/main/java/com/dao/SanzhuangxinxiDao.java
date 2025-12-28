package com.dao;

import com.entity.SanzhuangxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.SanzhuangxinxiVO;
import com.entity.view.SanzhuangxinxiView;


/**
 * 伞桩信息
 * 
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface SanzhuangxinxiDao extends BaseMapper<SanzhuangxinxiEntity> {
	
	List<SanzhuangxinxiVO> selectListVO(@Param("ew") Wrapper<SanzhuangxinxiEntity> wrapper);
	
	SanzhuangxinxiVO selectVO(@Param("ew") Wrapper<SanzhuangxinxiEntity> wrapper);
	
	List<SanzhuangxinxiView> selectListView(@Param("ew") Wrapper<SanzhuangxinxiEntity> wrapper);

	List<SanzhuangxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<SanzhuangxinxiEntity> wrapper);

	
	SanzhuangxinxiView selectView(@Param("ew") Wrapper<SanzhuangxinxiEntity> wrapper);
	

}
