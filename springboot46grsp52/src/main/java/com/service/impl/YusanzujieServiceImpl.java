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


import com.dao.YusanzujieDao;
import com.entity.YusanzujieEntity;
import com.service.YusanzujieService;
import com.entity.vo.YusanzujieVO;
import com.entity.view.YusanzujieView;

@Service("yusanzujieService")
public class YusanzujieServiceImpl extends ServiceImpl<YusanzujieDao, YusanzujieEntity> implements YusanzujieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YusanzujieEntity> page = this.selectPage(
                new Query<YusanzujieEntity>(params).getPage(),
                new EntityWrapper<YusanzujieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YusanzujieEntity> wrapper) {
		  Page<YusanzujieView> page =new Query<YusanzujieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YusanzujieVO> selectListVO(Wrapper<YusanzujieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YusanzujieVO selectVO(Wrapper<YusanzujieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YusanzujieView> selectListView(Wrapper<YusanzujieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YusanzujieView selectView(Wrapper<YusanzujieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<YusanzujieEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<YusanzujieEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<YusanzujieEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
