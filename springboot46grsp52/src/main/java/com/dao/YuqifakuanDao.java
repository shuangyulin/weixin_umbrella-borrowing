package com.dao;

import com.entity.YuqifakuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YuqifakuanVO;
import com.entity.view.YuqifakuanView;


/**
 * 逾期罚款
 * 
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface YuqifakuanDao extends BaseMapper<YuqifakuanEntity> {
	
	List<YuqifakuanVO> selectListVO(@Param("ew") Wrapper<YuqifakuanEntity> wrapper);
	
	YuqifakuanVO selectVO(@Param("ew") Wrapper<YuqifakuanEntity> wrapper);
	
	List<YuqifakuanView> selectListView(@Param("ew") Wrapper<YuqifakuanEntity> wrapper);

	List<YuqifakuanView> selectListView(Pagination page,@Param("ew") Wrapper<YuqifakuanEntity> wrapper);

	
	YuqifakuanView selectView(@Param("ew") Wrapper<YuqifakuanEntity> wrapper);
	

}
