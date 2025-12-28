package com.entity.view;

import com.entity.YusanzujieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 雨伞租借
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@TableName("yusanzujie")
public class YusanzujieView  extends YusanzujieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public YusanzujieView(){
	}
 
 	public YusanzujieView(YusanzujieEntity yusanzujieEntity){
 	try {
			BeanUtils.copyProperties(this, yusanzujieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
