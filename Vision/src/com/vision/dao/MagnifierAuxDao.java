package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.vb.MagnifierResultVb;

public class MagnifierAuxDao extends AbstractDao<MagnifierResultVb> {

	public RowMapper getTwoColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnOne(rs.getString(1));
				magnifierResultVb.setColumnThree(rs.getString(2));
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	public RowMapper getThreeColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnOne(rs.getString(1));
				magnifierResultVb.setColumnTwo(rs.getString(2));
				magnifierResultVb.setColumnThree(rs.getString(3));
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	public RowMapper getLevel1ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnOne(rs.getString(1));
				magnifierResultVb.setColumnTwo(rs.getString(2));
				magnifierResultVb.setColumnThree(rs.getString(3));
				magnifierResultVb.setColumnFour(rs.getString(4));
				magnifierResultVb.setColumnFive(rs.getString(5));
				magnifierResultVb.setColumnSix(rs.getString(6));
				magnifierResultVb.setColumnSeven(rs.getString(7));
				magnifierResultVb.setColumnEight(rs.getString(8));
				magnifierResultVb.setColumnNine(rs.getString(9));
				magnifierResultVb.setColumnTen(rs.getString(10));
				
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	public RowMapper getLevel2ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnThree(rs.getString(1));
				magnifierResultVb.setColumnFour(rs.getString(2));
				magnifierResultVb.setColumnFive(rs.getString(3));
				magnifierResultVb.setColumnSix(rs.getString(4));
				magnifierResultVb.setColumnSeven(rs.getString(5));
				magnifierResultVb.setColumnEight(rs.getString(6));
				magnifierResultVb.setColumnNine(rs.getString(7));
				magnifierResultVb.setColumnTen(rs.getString(8));
				return magnifierResultVb;
			}
		};
		return mapper;
	}	
	public RowMapper getLevel3ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnFive(rs.getString(1));
				magnifierResultVb.setColumnSix(rs.getString(2));
				magnifierResultVb.setColumnSeven(rs.getString(3));
				magnifierResultVb.setColumnEight(rs.getString(4));
				magnifierResultVb.setColumnNine(rs.getString(5));
				magnifierResultVb.setColumnTen(rs.getString(6));
				return magnifierResultVb;
			}
		};
		return mapper;
	}	
	public RowMapper getLevel4ColMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnSeven(rs.getString(1));
				magnifierResultVb.setColumnEight(rs.getString(2));
				magnifierResultVb.setColumnNine(rs.getString(3));
				magnifierResultVb.setColumnTen(rs.getString(4));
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
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", "", params, getLevel1ColMapper());
			else if(dObj.getNumberOfCols() > 6)
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", "", params, getLevel2ColMapper());
			else if(dObj.getNumberOfCols() > 4)
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", "", params, getLevel3ColMapper());
			else if(dObj.getNumberOfCols() >3 )
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", "", params, getLevel4ColMapper());			
			else if(dObj.getNumberOfCols() > 2)
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", "", params, getThreeColMapper());
			else
				return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, "", "", params, getTwoColMapper());
			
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
