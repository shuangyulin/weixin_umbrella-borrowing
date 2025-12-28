package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YuqifakuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YuqifakuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YuqifakuanView;


/**
 * 逾期罚款
 *
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface YuqifakuanService extends IService<YuqifakuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YuqifakuanVO> selectListVO(Wrapper<YuqifakuanEntity> wrapper);
   	
   	YuqifakuanVO selectVO(@Param("ew") Wrapper<YuqifakuanEntity> wrapper);
   	
   	List<YuqifakuanView> selectListView(Wrapper<YuqifakuanEntity> wrapper);
   	
   	YuqifakuanView selectView(@Param("ew") Wrapper<YuqifakuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YuqifakuanEntity> wrapper);

   	

}

