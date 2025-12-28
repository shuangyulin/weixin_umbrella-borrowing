package com.dao;

import com.entity.YusanguihaiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YusanguihaiVO;
import com.entity.view.YusanguihaiView;


/**
 * 雨伞归还
 * 
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface YusanguihaiDao extends BaseMapper<YusanguihaiEntity> {
	
	List<YusanguihaiVO> selectListVO(@Param("ew") Wrapper<YusanguihaiEntity> wrapper);
	
	YusanguihaiVO selectVO(@Param("ew") Wrapper<YusanguihaiEntity> wrapper);
	
	List<YusanguihaiView> selectListView(@Param("ew") Wrapper<YusanguihaiEntity> wrapper);

	List<YusanguihaiView> selectListView(Pagination page,@Param("ew") Wrapper<YusanguihaiEntity> wrapper);

	
	YusanguihaiView selectView(@Param("ew") Wrapper<YusanguihaiEntity> wrapper);
	

}
