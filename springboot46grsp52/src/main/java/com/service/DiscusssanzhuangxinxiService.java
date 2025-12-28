package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusssanzhuangxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusssanzhuangxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusssanzhuangxinxiView;


/**
 * 伞桩信息评论表
 *
 * @author 
 * @email 
 * @date 2025-02-22 17:53:03
 */
public interface DiscusssanzhuangxinxiService extends IService<DiscusssanzhuangxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusssanzhuangxinxiVO> selectListVO(Wrapper<DiscusssanzhuangxinxiEntity> wrapper);
   	
   	DiscusssanzhuangxinxiVO selectVO(@Param("ew") Wrapper<DiscusssanzhuangxinxiEntity> wrapper);
   	
   	List<DiscusssanzhuangxinxiView> selectListView(Wrapper<DiscusssanzhuangxinxiEntity> wrapper);
   	
   	DiscusssanzhuangxinxiView selectView(@Param("ew") Wrapper<DiscusssanzhuangxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusssanzhuangxinxiEntity> wrapper);

   	

}

