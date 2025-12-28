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
 * 逾期罚款
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-02-22 17:53:01
 */
@TableName("yuqifakuan")
public class YuqifakuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YuqifakuanEntity() {
		
	}
	
	public YuqifakuanEntity(T t) {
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
	 * 归还编号
	 */
					
	private String guihaibianhao;
	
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
	 * 应还日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date yinghairiqi;
	
	/**
	 * 归还时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date guihaishijian;
	
	/**
	 * 逾期天数
	 */
					
	private String yuqitianshu;
	
	/**
	 * 租金
	 */
					
	private Double zujin;
	
	/**
	 * 罚款金额
	 */
					
	private Double fakuanjine;
	
	/**
	 * 押金
	 */
					
	private Integer yajin;
	
	/**
	 * 实退金额
	 */
					
	private Double shituijine;
	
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
	 * 是否支付
	 */
					
	private String ispay;
	
	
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
	 * 设置：归还编号
	 */
	public void setGuihaibianhao(String guihaibianhao) {
		this.guihaibianhao = guihaibianhao;
	}
	/**
	 * 获取：归还编号
	 */
	public String getGuihaibianhao() {
		return guihaibianhao;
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
	 * 设置：归还时间
	 */
	public void setGuihaishijian(Date guihaishijian) {
		this.guihaishijian = guihaishijian;
	}
	/**
	 * 获取：归还时间
	 */
	public Date getGuihaishijian() {
		return guihaishijian;
	}
	/**
	 * 设置：逾期天数
	 */
	public void setYuqitianshu(String yuqitianshu) {
		this.yuqitianshu = yuqitianshu;
	}
	/**
	 * 获取：逾期天数
	 */
	public String getYuqitianshu() {
		return yuqitianshu;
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
	 * 设置：罚款金额
	 */
	public void setFakuanjine(Double fakuanjine) {
		this.fakuanjine = fakuanjine;
	}
	/**
	 * 获取：罚款金额
	 */
	public Double getFakuanjine() {
		return fakuanjine;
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
	 * 设置：实退金额
	 */
	public void setShituijine(Double shituijine) {
		this.shituijine = shituijine;
	}
	/**
	 * 获取：实退金额
	 */
	public Double getShituijine() {
		return shituijine;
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
