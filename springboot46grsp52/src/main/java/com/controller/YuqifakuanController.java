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

import com.entity.YuqifakuanEntity;
import com.entity.view.YuqifakuanView;

import com.service.YuqifakuanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 逾期罚款
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@RestController
@RequestMapping("/yuqifakuan")
public class YuqifakuanController {
    @Autowired
    private YuqifakuanService yuqifakuanService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YuqifakuanEntity yuqifakuan,
                @RequestParam(required = false) Double shituijinestart,
                @RequestParam(required = false) Double shituijineend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			yuqifakuan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<YuqifakuanEntity> ew = new EntityWrapper<YuqifakuanEntity>();
        if(shituijinestart!=null) ew.ge("shituijine", shituijinestart);
        if(shituijineend!=null) ew.le("shituijine", shituijineend);


        //查询结果
		PageUtils page = yuqifakuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuqifakuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YuqifakuanEntity yuqifakuan, 
                @RequestParam(required = false) Double shituijinestart,
                @RequestParam(required = false) Double shituijineend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YuqifakuanEntity> ew = new EntityWrapper<YuqifakuanEntity>();
        if(shituijinestart!=null) ew.ge("shituijine", shituijinestart);
        if(shituijineend!=null) ew.le("shituijine", shituijineend);

        //查询结果
		PageUtils page = yuqifakuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuqifakuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YuqifakuanEntity yuqifakuan){
       	EntityWrapper<YuqifakuanEntity> ew = new EntityWrapper<YuqifakuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yuqifakuan, "yuqifakuan")); 
        return R.ok().put("data", yuqifakuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YuqifakuanEntity yuqifakuan){
        EntityWrapper< YuqifakuanEntity> ew = new EntityWrapper< YuqifakuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yuqifakuan, "yuqifakuan")); 
		YuqifakuanView yuqifakuanView =  yuqifakuanService.selectView(ew);
		return R.ok("查询逾期罚款成功").put("data", yuqifakuanView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YuqifakuanEntity yuqifakuan = yuqifakuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yuqifakuan,deSens);
        return R.ok().put("data", yuqifakuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YuqifakuanEntity yuqifakuan = yuqifakuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yuqifakuan,deSens);
        return R.ok().put("data", yuqifakuan);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增逾期罚款") 
    public R save(@RequestBody YuqifakuanEntity yuqifakuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuqifakuan);
        yuqifakuanService.insert(yuqifakuan);
        return R.ok().put("data",yuqifakuan.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增逾期罚款")
    @RequestMapping("/add")
    public R add(@RequestBody YuqifakuanEntity yuqifakuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuqifakuan);
        yuqifakuanService.insert(yuqifakuan);
        return R.ok().put("data",yuqifakuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改逾期罚款")
    public R update(@RequestBody YuqifakuanEntity yuqifakuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuqifakuan);
        //全部更新
        yuqifakuanService.updateById(yuqifakuan);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除逾期罚款")
    public R delete(@RequestBody Long[] ids){
        yuqifakuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
