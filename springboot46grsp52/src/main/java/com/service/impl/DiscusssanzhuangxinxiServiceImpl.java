package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscusssanzhuangxinxiDao;
import com.entity.DiscusssanzhuangxinxiEntity;
import com.service.DiscusssanzhuangxinxiService;
import com.entity.vo.DiscusssanzhuangxinxiVO;
import com.entity.view.DiscusssanzhuangxinxiView;

@Service("discusssanzhuangxinxiService")
public class DiscusssanzhuangxinxiServiceImpl extends ServiceImpl<DiscusssanzhuangxinxiDao, DiscusssanzhuangxinxiEntity> implements DiscusssanzhuangxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusssanzhuangxinxiEntity> page = this.selectPage(
                new Query<DiscusssanzhuangxinxiEntity>(params).getPage(),
                new EntityWrapper<DiscusssanzhuangxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusssanzhuangxinxiEntity> wrapper) {
		  Page<DiscusssanzhuangxinxiView> page =new Query<DiscusssanzhuangxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscusssanzhuangxinxiVO> selectListVO(Wrapper<DiscusssanzhuangxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusssanzhuangxinxiVO selectVO(Wrapper<DiscusssanzhuangxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusssanzhuangxinxiView> selectListView(Wrapper<DiscusssanzhuangxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusssanzhuangxinxiView selectView(Wrapper<DiscusssanzhuangxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
