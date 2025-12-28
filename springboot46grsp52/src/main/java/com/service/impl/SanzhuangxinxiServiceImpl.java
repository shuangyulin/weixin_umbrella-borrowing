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


import com.dao.SanzhuangxinxiDao;
import com.entity.SanzhuangxinxiEntity;
import com.service.SanzhuangxinxiService;
import com.entity.vo.SanzhuangxinxiVO;
import com.entity.view.SanzhuangxinxiView;

@Service("sanzhuangxinxiService")
public class SanzhuangxinxiServiceImpl extends ServiceImpl<SanzhuangxinxiDao, SanzhuangxinxiEntity> implements SanzhuangxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SanzhuangxinxiEntity> page = this.selectPage(
                new Query<SanzhuangxinxiEntity>(params).getPage(),
                new EntityWrapper<SanzhuangxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SanzhuangxinxiEntity> wrapper) {
		  Page<SanzhuangxinxiView> page =new Query<SanzhuangxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<SanzhuangxinxiVO> selectListVO(Wrapper<SanzhuangxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public SanzhuangxinxiVO selectVO(Wrapper<SanzhuangxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<SanzhuangxinxiView> selectListView(Wrapper<SanzhuangxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SanzhuangxinxiView selectView(Wrapper<SanzhuangxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
