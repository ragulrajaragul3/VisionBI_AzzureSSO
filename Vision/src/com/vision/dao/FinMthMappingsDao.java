package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;

import com.vision.vb.FinMthMappingsVb;

public class FinMthMappingsDao extends AbstractDao<FinMthMappingsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinMthMappingsVb finMappingsVb = new FinMthMappingsVb();
					finMappingsVb.setFrlLineBs(rst.getString("FRL_LINE_BS"));
					finMappingsVb.setFrlLineBsDesc(rst.getString("FRL_LINE_BS_Desc"));
					finMappingsVb.setFrlLinePl(rst.getString("FRL_LINE_PL"));
					finMappingsVb.setFrlLinePlDesc(rst.getString("FRL_LINE_PL_Desc"));
					finMappingsVb.setMrlLine(rst.getString("MRL_LINE"));
					finMappingsVb.setMrlLineDesc(rst.getString("MRL_LINE_Desc"));
					finMappingsVb.setProduct(rst.getString("PRODUCT"));
					finMappingsVb.setProductDesc(rst.getString("PRODUCT_Desc"));
					finMappingsVb.setGlProduct(rst.getString("GL_PRODUCT"));
					finMappingsVb.setGlProductDesc(rst.getString("GL_PRODUCT_Desc"));
					finMappingsVb.setOucOverride(rst.getString("OUC_OVERRIDE"));
					finMappingsVb.setOucOverrideDesc(rst.getString("OUC_OVERRIDE_Desc"));
					finMappingsVb.setOucProduct(rst.getString("OUC_PRODUCT"));
					finMappingsVb.setOucProductDesc(rst.getString("OUC_PRODUCT_Desc"));
				return finMappingsVb;
			}
		};
		return mapper;
	}

	public List<FinMthMappingsVb> getQueryResults(FinMthMappingsVb dObj){

		List<FinMthMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("select TAppr.frl_line_bs,(select frl_description from frl_lines where frl_line = TAppr.frl_line_bs) as frl_line_bs_desc,"+ 
				  "TAppr.frl_line_pl,(select frl_description from frl_lines where frl_line = TAppr.frl_line_pl) as frl_line_pl_desc, "+ 
				  "TAppr.mrl_line, (select mrl_description from mrl_lines where mrl_line = TAppr.mrl_line ) as mrl_line_desc,"+
				  "TAppr.product, (select product_description from product_codes where product = TAppr.product) as product_desc ,"+ 
				  "TAppr.gl_product,(select product_description from product_codes where product = TAppr.gl_product) as gl_product_desc,"+ 
				  "TAppr.OUC_OVERRIDE, (select ouc_description from ouc_codes where vision_ouc = TAppr.OUC_OVERRIDE) as OUC_OVERRIDE_desc,"+
				  "TAppr.ouc_product, (select product_description from product_codes where product = TAppr.ouc_product) as ouc_product_desc " +
				  "from FIN_MTH_MAPPINGS TAppr  Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.SEQUENCE_FM = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getSequenceFm());	//[SEQUENCE_FM]
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}

}
