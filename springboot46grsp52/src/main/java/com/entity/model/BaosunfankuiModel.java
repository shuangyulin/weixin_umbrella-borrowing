package com.entity.model;

import com.entity.BaosunfankuiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 报损反馈
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public class BaosunfankuiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 伞桩编号
	 */
	
	private String sanzhuangbianhao;
		
	/**
	 * 图片
	 */
	
	private String tupian;
		
	/**
	 * 报损原因
	 */
	
	private String baosunyuanyin;
		
	/**
	 * 报损详情
	 */
	
	private String baosunxiangqing;
		
	/**
	 * 用户账号
	 */
	
	private String yonghuzhanghao;
		
	/**
	 * 用户姓名
	 */
	
	private String yonghuxingming;
		
	/**
	 * 联系方式
	 */
	
	private String lianxifangshi;
		
	/**
	 * 报损时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date baosunshijian;
		
	/**
	 * 回复内容
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：伞桩编号
	 */
	 
	public void setSanzhuangbianhao(String sanzhuangbianhao) {
		this.sanzhuangbianhao = sanzhuangbianhao;
	}
	
	/**
	 * 获取：伞桩编号
	 */
	public String getSanzhuangbianhao() {
		return sanzhuangbianhao;
	}
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
				
	
	/**
	 * 设置：报损原因
	 */
	 
	public void setBaosunyuanyin(String baosunyuanyin) {
		this.baosunyuanyin = baosunyuanyin;
	}
	
	/**
	 * 获取：报损原因
	 */
	public String getBaosunyuanyin() {
		return baosunyuanyin;
	}
				
	
	/**
	 * 设置：报损详情
	 */
	 
	public void setBaosunxiangqing(String baosunxiangqing) {
		this.baosunxiangqing = baosunxiangqing;
	}
	
	/**
	 * 获取：报损详情
	 */
	public String getBaosunxiangqing() {
		return baosunxiangqing;
	}
				
	
	/**
	 * 设置：用户账号
	 */
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	/**
	 * 设置：用户姓名
	 */
	 
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
				
	
	/**
	 * 设置：联系方式
	 */
	 
	public void setLianxifangshi(String lianxifangshi) {
		this.lianxifangshi = lianxifangshi;
	}
	
	/**
	 * 获取：联系方式
	 */
	public String getLianxifangshi() {
		return lianxifangshi;
	}
				
	
	/**
	 * 设置：报损时间
	 */
	 
	public void setBaosunshijian(Date baosunshijian) {
		this.baosunshijian = baosunshijian;
	}
	
	/**
	 * 获取：报损时间
	 */
	public Date getBaosunshijian() {
		return baosunshijian;
	}
				
	
	/**
	 * 设置：回复内容
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}
			
}
