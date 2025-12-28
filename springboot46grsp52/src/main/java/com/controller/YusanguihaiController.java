package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;


import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.YusanguihaiEntity;
import com.entity.view.YusanguihaiView;

import com.service.YusanguihaiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 雨伞归还
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@RestController
@RequestMapping("/yusanguihai")
public class YusanguihaiController {
    @Autowired
    private YusanguihaiService yusanguihaiService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YusanguihaiEntity yusanguihai,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			yusanguihai.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<YusanguihaiEntity> ew = new EntityWrapper<YusanguihaiEntity>();


        //查询结果
		PageUtils page = yusanguihaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yusanguihai), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YusanguihaiEntity yusanguihai, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YusanguihaiEntity> ew = new EntityWrapper<YusanguihaiEntity>();

        //查询结果
		PageUtils page = yusanguihaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yusanguihai), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YusanguihaiEntity yusanguihai){
       	EntityWrapper<YusanguihaiEntity> ew = new EntityWrapper<YusanguihaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yusanguihai, "yusanguihai")); 
        return R.ok().put("data", yusanguihaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YusanguihaiEntity yusanguihai){
        EntityWrapper< YusanguihaiEntity> ew = new EntityWrapper< YusanguihaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yusanguihai, "yusanguihai")); 
		YusanguihaiView yusanguihaiView =  yusanguihaiService.selectView(ew);
		return R.ok("查询雨伞归还成功").put("data", yusanguihaiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YusanguihaiEntity yusanguihai = yusanguihaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yusanguihai,deSens);
        return R.ok().put("data", yusanguihai);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YusanguihaiEntity yusanguihai = yusanguihaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yusanguihai,deSens);
        return R.ok().put("data", yusanguihai);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增雨伞归还") 
    public R save(@RequestBody YusanguihaiEntity yusanguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yusanguihai);
        yusanguihaiService.insert(yusanguihai);
        return R.ok().put("data",yusanguihai.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增雨伞归还")
    @RequestMapping("/add")
    public R add(@RequestBody YusanguihaiEntity yusanguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yusanguihai);
        yusanguihaiService.insert(yusanguihai);
        return R.ok().put("data",yusanguihai.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改雨伞归还")
    public R update(@RequestBody YusanguihaiEntity yusanguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yusanguihai);
        //全部更新
        yusanguihaiService.updateById(yusanguihai);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除雨伞归还")
    public R delete(@RequestBody Long[] ids){
        yusanguihaiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
