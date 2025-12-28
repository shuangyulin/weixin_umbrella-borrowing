package com.dao;

import com.entity.DiscusssanzhuangxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusssanzhuangxinxiVO;
import com.entity.view.DiscusssanzhuangxinxiView;


/**
 * 伞桩信息评论表
 * 
 * @author 
 * @email 
 * @date 2025-02-22 17:53:03
 */
public interface DiscusssanzhuangxinxiDao extends BaseMapper<DiscusssanzhuangxinxiEntity> {
	
	List<DiscusssanzhuangxinxiVO> selectListVO(@Param("ew") Wrapper<DiscusssanzhuangxinxiEntity> wrapper);
	
	DiscusssanzhuangxinxiVO selectVO(@Param("ew") Wrapper<DiscusssanzhuangxinxiEntity> wrapper);
	
	List<DiscusssanzhuangxinxiView> selectListView(@Param("ew") Wrapper<DiscusssanzhuangxinxiEntity> wrapper);

	List<DiscusssanzhuangxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusssanzhuangxinxiEntity> wrapper);

	
	DiscusssanzhuangxinxiView selectView(@Param("ew") Wrapper<DiscusssanzhuangxinxiEntity> wrapper);
	

}
