package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.vb.MagnifierResultVb;

public class MagnifierDao extends AbstractDao<MagnifierResultVb> {

	public RowMapper getTwoColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnOne(rs.getString(2));
				magnifierResultVb.setColumnThree(rs.getString(3));
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	public RowMapper getThreeColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnOne(rs.getString(2));
				magnifierResultVb.setColumnTwo(rs.getString(3));
				magnifierResultVb.setColumnThree(rs.getString(4));
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	public RowMapper getLevel1ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnOne(rs.getString(2));
				magnifierResultVb.setColumnTwo(rs.getString(3));
				magnifierResultVb.setColumnThree(rs.getString(4));
				magnifierResultVb.setColumnFour(rs.getString(5));
				magnifierResultVb.setColumnFive(rs.getString(6));
				magnifierResultVb.setColumnSix(rs.getString(7));
				magnifierResultVb.setColumnSeven(rs.getString(8));
				magnifierResultVb.setColumnEight(rs.getString(9));
				magnifierResultVb.setColumnNine(rs.getString(10));
				magnifierResultVb.setColumnTen(rs.getString(11));
				
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	public RowMapper getLevel2ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnThree(rs.getString(2));
				magnifierResultVb.setColumnFour(rs.getString(3));
				magnifierResultVb.setColumnFive(rs.getString(4));
				magnifierResultVb.setColumnSix(rs.getString(5));
				magnifierResultVb.setColumnSeven(rs.getString(6));
				magnifierResultVb.setColumnEight(rs.getString(7));
				magnifierResultVb.setColumnNine(rs.getString(8));
				magnifierResultVb.setColumnTen(rs.getString(9));
				return magnifierResultVb;
			}
		};
		return mapper;
	}	
	public RowMapper getLevel3ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnFive(rs.getString(2));
				magnifierResultVb.setColumnSix(rs.getString(3));
				magnifierResultVb.setColumnSeven(rs.getString(4));
				magnifierResultVb.setColumnEight(rs.getString(5));
				magnifierResultVb.setColumnNine(rs.getString(6));
				magnifierResultVb.setColumnTen(rs.getString(7));
				return magnifierResultVb;
			}
		};
		return mapper;
	}	
	public RowMapper getLevel4ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnSeven(rs.getString(2));
				magnifierResultVb.setColumnEight(rs.getString(3));
				magnifierResultVb.setColumnNine(rs.getString(4));
				magnifierResultVb.setColumnTen(rs.getString(5));
				return magnifierResultVb;
			}
		};
		return mapper;
	}	
	public List<MagnifierResultVb> getQueryPopupResults(MagnifierResultVb dObj){

		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		try
		{
			dObj.setVerificationRequired(false);
			dObj.setRecordIndicator(0);
			strBufApprove = new StringBuffer(dObj.getQuery());
			if(dObj.getNumberOfCols() > 8)
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", dObj.getOrderByCond(), params, getLevel1ColMapper());
			else if(dObj.getNumberOfCols() > 6)
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", dObj.getOrderByCond(), params, getLevel2ColMapper());
			else if(dObj.getNumberOfCols() > 4)
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", dObj.getOrderByCond(), params, getLevel3ColMapper());
			else if(dObj.getNumberOfCols() >3 )
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", dObj.getOrderByCond(), params, getLevel4ColMapper());			
			else if(dObj.getNumberOfCols() > 2)
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", dObj.getOrderByCond(), params, getThreeColMapper());
			else
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", dObj.getOrderByCond(), params, getTwoColMapper());
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
}
