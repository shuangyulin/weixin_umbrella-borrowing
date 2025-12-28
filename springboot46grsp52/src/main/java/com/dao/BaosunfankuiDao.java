package com.dao;

import com.entity.BaosunfankuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.BaosunfankuiVO;
import com.entity.view.BaosunfankuiView;


/**
 * 报损反馈
 * 
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface BaosunfankuiDao extends BaseMapper<BaosunfankuiEntity> {
	
	List<BaosunfankuiVO> selectListVO(@Param("ew") Wrapper<BaosunfankuiEntity> wrapper);
	
	BaosunfankuiVO selectVO(@Param("ew") Wrapper<BaosunfankuiEntity> wrapper);
	
	List<BaosunfankuiView> selectListView(@Param("ew") Wrapper<BaosunfankuiEntity> wrapper);

	List<BaosunfankuiView> selectListView(Pagination page,@Param("ew") Wrapper<BaosunfankuiEntity> wrapper);

	
	BaosunfankuiView selectView(@Param("ew") Wrapper<BaosunfankuiEntity> wrapper);
	

}
