package com.entity.view;

import com.entity.SanzhuangxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 伞桩信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@TableName("sanzhuangxinxi")
public class SanzhuangxinxiView  extends SanzhuangxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public SanzhuangxinxiView(){
	}
 
 	public SanzhuangxinxiView(SanzhuangxinxiEntity sanzhuangxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, sanzhuangxinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
