package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.SanzhuangxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.SanzhuangxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.SanzhuangxinxiView;


/**
 * 伞桩信息
 *
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface SanzhuangxinxiService extends IService<SanzhuangxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SanzhuangxinxiVO> selectListVO(Wrapper<SanzhuangxinxiEntity> wrapper);
   	
   	SanzhuangxinxiVO selectVO(@Param("ew") Wrapper<SanzhuangxinxiEntity> wrapper);
   	
   	List<SanzhuangxinxiView> selectListView(Wrapper<SanzhuangxinxiEntity> wrapper);
   	
   	SanzhuangxinxiView selectView(@Param("ew") Wrapper<SanzhuangxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SanzhuangxinxiEntity> wrapper);

   	

}

