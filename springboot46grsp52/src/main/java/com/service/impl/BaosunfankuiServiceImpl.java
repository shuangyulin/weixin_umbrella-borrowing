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


import com.dao.BaosunfankuiDao;
import com.entity.BaosunfankuiEntity;
import com.service.BaosunfankuiService;
import com.entity.vo.BaosunfankuiVO;
import com.entity.view.BaosunfankuiView;

@Service("baosunfankuiService")
public class BaosunfankuiServiceImpl extends ServiceImpl<BaosunfankuiDao, BaosunfankuiEntity> implements BaosunfankuiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<BaosunfankuiEntity> page = this.selectPage(
                new Query<BaosunfankuiEntity>(params).getPage(),
                new EntityWrapper<BaosunfankuiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<BaosunfankuiEntity> wrapper) {
		  Page<BaosunfankuiView> page =new Query<BaosunfankuiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<BaosunfankuiVO> selectListVO(Wrapper<BaosunfankuiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public BaosunfankuiVO selectVO(Wrapper<BaosunfankuiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<BaosunfankuiView> selectListView(Wrapper<BaosunfankuiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public BaosunfankuiView selectView(Wrapper<BaosunfankuiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
