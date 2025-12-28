package com.entity.model;

import com.entity.YusanzujieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 雨伞租借
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
public class YusanzujieModel  implements Serializable {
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
	 * 雨伞类别
	 */
	
	private String yusanleibie;
		
	/**
	 * 伞桩位置
	 */
	
	private String sanzhuangweizhi;
		
	/**
	 * 租金
	 */
	
	private Double zujin;
		
	/**
	 * 租借天数
	 */
	
	private Integer zujietianshu;
		
	/**
	 * 押金
	 */
	
	private Integer yajin;
		
	/**
	 * 总金额
	 */
	
	private String zongjine;
		
	/**
	 * 应还日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date yinghairiqi;
		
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
	 * 借用时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jieyongshijian;
		
	/**
	 * 是否支付
	 */
	
	private String ispay;
				
	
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
	 * 设置：雨伞类别
	 */
	 
	public void setYusanleibie(String yusanleibie) {
		this.yusanleibie = yusanleibie;
	}
	
	/**
	 * 获取：雨伞类别
	 */
	public String getYusanleibie() {
		return yusanleibie;
	}
				
	
	/**
	 * 设置：伞桩位置
	 */
	 
	public void setSanzhuangweizhi(String sanzhuangweizhi) {
		this.sanzhuangweizhi = sanzhuangweizhi;
	}
	
	/**
	 * 获取：伞桩位置
	 */
	public String getSanzhuangweizhi() {
		return sanzhuangweizhi;
	}
				
	
	/**
	 * 设置：租金
	 */
	 
	public void setZujin(Double zujin) {
		this.zujin = zujin;
	}
	
	/**
	 * 获取：租金
	 */
	public Double getZujin() {
		return zujin;
	}
				
	
	/**
	 * 设置：租借天数
	 */
	 
	public void setZujietianshu(Integer zujietianshu) {
		this.zujietianshu = zujietianshu;
	}
	
	/**
	 * 获取：租借天数
	 */
	public Integer getZujietianshu() {
		return zujietianshu;
	}
				
	
	/**
	 * 设置：押金
	 */
	 
	public void setYajin(Integer yajin) {
		this.yajin = yajin;
	}
	
	/**
	 * 获取：押金
	 */
	public Integer getYajin() {
		return yajin;
	}
				
	
	/**
	 * 设置：总金额
	 */
	 
	public void setZongjine(String zongjine) {
		this.zongjine = zongjine;
	}
	
	/**
	 * 获取：总金额
	 */
	public String getZongjine() {
		return zongjine;
	}
				
	
	/**
	 * 设置：应还日期
	 */
	 
	public void setYinghairiqi(Date yinghairiqi) {
		this.yinghairiqi = yinghairiqi;
	}
	
	/**
	 * 获取：应还日期
	 */
	public Date getYinghairiqi() {
		return yinghairiqi;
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
	 * 设置：借用时间
	 */
	 
	public void setJieyongshijian(Date jieyongshijian) {
		this.jieyongshijian = jieyongshijian;
	}
	
	/**
	 * 获取：借用时间
	 */
	public Date getJieyongshijian() {
		return jieyongshijian;
	}
				
	
	/**
	 * 设置：是否支付
	 */
	 
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}
	
	/**
	 * 获取：是否支付
	 */
	public String getIspay() {
		return ispay;
	}
			
}
