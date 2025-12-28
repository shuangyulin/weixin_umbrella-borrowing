package com.entity.view;

import com.entity.YusanguihaiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 雨伞归还
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@TableName("yusanguihai")
public class YusanguihaiView  extends YusanguihaiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public YusanguihaiView(){
	}
 
 	public YusanguihaiView(YusanguihaiEntity yusanguihaiEntity){
 	try {
			BeanUtils.copyProperties(this, yusanguihaiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
