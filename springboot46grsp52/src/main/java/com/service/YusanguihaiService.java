package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YusanguihaiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YusanguihaiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YusanguihaiView;


/**
 * 雨伞归还
 *
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface YusanguihaiService extends IService<YusanguihaiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YusanguihaiVO> selectListVO(Wrapper<YusanguihaiEntity> wrapper);
   	
   	YusanguihaiVO selectVO(@Param("ew") Wrapper<YusanguihaiEntity> wrapper);
   	
   	List<YusanguihaiView> selectListView(Wrapper<YusanguihaiEntity> wrapper);
   	
   	YusanguihaiView selectView(@Param("ew") Wrapper<YusanguihaiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YusanguihaiEntity> wrapper);

   	

}

