package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 报损反馈
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@TableName("baosunfankui")
public class BaosunfankuiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public BaosunfankuiEntity() {
		
	}
	
	public BaosunfankuiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 租借编号
	 */
					
	private String zujiebianhao;
	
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：租借编号
	 */
	public void setZujiebianhao(String zujiebianhao) {
		this.zujiebianhao = zujiebianhao;
	}
	/**
	 * 获取：租借编号
	 */
	public String getZujiebianhao() {
		return zujiebianhao;
	}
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
