package com.entity.view;

import com.entity.BaosunfankuiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 报损反馈
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@TableName("baosunfankui")
public class BaosunfankuiView  extends BaosunfankuiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public BaosunfankuiView(){
	}
 
 	public BaosunfankuiView(BaosunfankuiEntity baosunfankuiEntity){
 	try {
			BeanUtils.copyProperties(this, baosunfankuiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
