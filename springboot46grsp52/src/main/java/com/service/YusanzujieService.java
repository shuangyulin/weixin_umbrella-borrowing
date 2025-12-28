package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YusanzujieEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YusanzujieVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YusanzujieView;


/**
 * 雨伞租借
 *
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface YusanzujieService extends IService<YusanzujieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YusanzujieVO> selectListVO(Wrapper<YusanzujieEntity> wrapper);
   	
   	YusanzujieVO selectVO(@Param("ew") Wrapper<YusanzujieEntity> wrapper);
   	
   	List<YusanzujieView> selectListView(Wrapper<YusanzujieEntity> wrapper);
   	
   	YusanzujieView selectView(@Param("ew") Wrapper<YusanzujieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YusanzujieEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YusanzujieEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YusanzujieEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YusanzujieEntity> wrapper);



}

