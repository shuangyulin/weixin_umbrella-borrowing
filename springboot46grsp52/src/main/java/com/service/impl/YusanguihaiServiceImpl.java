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


import com.dao.YusanguihaiDao;
import com.entity.YusanguihaiEntity;
import com.service.YusanguihaiService;
import com.entity.vo.YusanguihaiVO;
import com.entity.view.YusanguihaiView;

@Service("yusanguihaiService")
public class YusanguihaiServiceImpl extends ServiceImpl<YusanguihaiDao, YusanguihaiEntity> implements YusanguihaiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YusanguihaiEntity> page = this.selectPage(
                new Query<YusanguihaiEntity>(params).getPage(),
                new EntityWrapper<YusanguihaiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YusanguihaiEntity> wrapper) {
		  Page<YusanguihaiView> page =new Query<YusanguihaiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YusanguihaiVO> selectListVO(Wrapper<YusanguihaiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YusanguihaiVO selectVO(Wrapper<YusanguihaiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YusanguihaiView> selectListView(Wrapper<YusanguihaiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YusanguihaiView selectView(Wrapper<YusanguihaiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
