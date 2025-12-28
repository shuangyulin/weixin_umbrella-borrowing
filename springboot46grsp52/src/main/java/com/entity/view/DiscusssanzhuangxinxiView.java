package com.entity.view;

import com.entity.DiscusssanzhuangxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 伞桩信息评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-22 17:53:03
 */
@TableName("discusssanzhuangxinxi")
public class DiscusssanzhuangxinxiView  extends DiscusssanzhuangxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscusssanzhuangxinxiView(){
	}
 
 	public DiscusssanzhuangxinxiView(DiscusssanzhuangxinxiEntity discusssanzhuangxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, discusssanzhuangxinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
