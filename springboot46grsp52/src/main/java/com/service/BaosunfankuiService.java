package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.BaosunfankuiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.BaosunfankuiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.BaosunfankuiView;


/**
 * 报损反馈
 *
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public interface BaosunfankuiService extends IService<BaosunfankuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BaosunfankuiVO> selectListVO(Wrapper<BaosunfankuiEntity> wrapper);
   	
   	BaosunfankuiVO selectVO(@Param("ew") Wrapper<BaosunfankuiEntity> wrapper);
   	
   	List<BaosunfankuiView> selectListView(Wrapper<BaosunfankuiEntity> wrapper);
   	
   	BaosunfankuiView selectView(@Param("ew") Wrapper<BaosunfankuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<BaosunfankuiEntity> wrapper);

   	

}

