package com.vision.dao;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.Crypto;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.MenuVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ProfileData;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.VcMainDataSourceMetaDataVb;
import com.vision.vb.VcQueriesSrcVb;
import com.vision.vb.VcRGColumnMetadataVb;
import com.vision.vb.VisionUsersNewVb;
import com.vision.vb.VisionUsersVb;


public class CommonDao extends JdbcDaoSupport {
	
	protected static String url = "";
	protected static String userName = "";
	protected static String password = "";
	
	public static String getUrl() {
		return url;
	}
	public static void setUrl(String url) {
		CommonDao.url = url;
	}
	public static String getUserName() {
		return userName;
	}
	public static void setUserName(String userName) {
		CommonDao.userName = userName;
	}
	public static String getPassword() {
		return password;
	}
	public static void setPassword(String password) {
		CommonDao.password =ValidationUtil.passwordDecrypt(password);
	}
	public Connection getAppJdbcConnection(){
		return getConnection();
	}
	
	public List<CommonVb> findVerificationRequiredAndStaticDelete(String pTableName) throws DataAccessException {
		
		String sql = "select DELETE_TYPE,VERIFICATION_REQD FROM VISION_TABLES where UPPER(TABLE_NAME) = UPPER(?)";
		Object[] lParams = new Object[1];
		lParams[0] = pTableName;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setStaticDelete(rs.getString("DELETE_TYPE") == null || rs.getString("DELETE_TYPE").equalsIgnoreCase("S") ? true : false);
				commonVb.setVerificationRequired(rs.getString("VERIFICATION_REQD") == null || rs.getString("VERIFICATION_REQD").equalsIgnoreCase("Y") ? true : false);
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(sql, lParams, mapper);
		if(commonVbs == null || commonVbs.isEmpty()){
			commonVbs = new ArrayList<CommonVb>();
			CommonVb commonVb = new CommonVb();
			commonVb.setStaticDelete(true);
			commonVb.setVerificationRequired(true);
			commonVbs.add(commonVb);
		}
		return commonVbs;
	}

	public List<ProfileData> getTopLevelMenu(int visionId) throws DataAccessException{
			
//		String sql = "SELECT distinct NST.NUM_SUBTAB_DESCRIPTION, PP.MENU_GROUP,PP.MENU_ICON ,"+
// 					 "PP.P_ADD, PP.P_MODIFY, PP.P_DELETE, PP.P_INQUIRY, PP.P_VERIFICATION , PP.P_EXCEL_UPLOAD "+
// 					 "FROM PROFILE_PRIVILEGES PP, VISION_USERS MU, NUM_SUB_TAB NST "+ 
// 					 "where PP.USER_GROUP = MU.USER_GROUP and PP.USER_PROFILE = MU.USER_PROFILE "+
// 					 "and  NST.NUM_SUB_TAB = PP.MENU_GROUP and MU.VISION_ID = ? AND PP.PROFILE_STATUS = 0 AND NST.NUM_SUBTAB_STATUS=0 "+
// 					 "and num_tab = 176 order by PP.MENU_GROUP";
//		
		System.out.println("%%%% GET TOP LEVEL MENU %%%%");
		String sql = "SELECT distinct NST.NUM_SUBTAB_DESCRIPTION, PP.MENU_GROUP,PP.MENU_ICON ,"+
		 "PP.P_ADD, PP.P_MODIFY, PP.P_DELETE, PP.P_INQUIRY, PP.P_VERIFICATION , PP.P_EXCEL_UPLOAD "+
		 "FROM PROFILE_PRIVILEGES PP, VISION_USERS MU WITH (NOLOCK), NUM_SUB_TAB NST "+ 
		 "where PP.USER_GROUP = MU.USER_GROUP and PP.USER_PROFILE = MU.USER_PROFILE "+
		 "and  NST.NUM_SUB_TAB = PP.MENU_GROUP and MU.VISION_ID = ? AND PP.PROFILE_STATUS = 0 AND NST.NUM_SUBTAB_STATUS=0 "+
		 "and num_tab = 176 order by PP.MENU_GROUP";
		
		Object[] lParams = new Object[1];
		lParams[0] = visionId;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProfileData profileData = new ProfileData();
				profileData.setMenuItem(rs.getString("NUM_SUBTAB_DESCRIPTION"));
				profileData.setMenuGroup(rs.getInt("MENU_GROUP"));
				profileData.setProfileAdd(rs.getString("P_ADD"));
				profileData.setProfileModify(rs.getString("P_MODIFY"));
				profileData.setProfileDelete(rs.getString("P_DELETE"));
				profileData.setProfileInquiry(rs.getString("P_INQUIRY"));
				profileData.setProfileVerification(rs.getString("P_VERIFICATION"));
				profileData.setProfileUpload(rs.getString("P_EXCEL_UPLOAD"));
				profileData.setMenuIcon(rs.getString("MENU_ICON"));
				return profileData;
			}
		};
		List<ProfileData> profileData = getJdbcTemplate().query(sql, lParams, mapper);
		return profileData;
	}
	public ArrayList<MenuVb> getSubMenuItemsForMenuGroup(int menuGroup) throws DataAccessException{
		
		String sql = "SELECT * FROM VISION_MENU WHERE MENU_GROUP = ? AND MENU_STATUS = 0 ORDER BY PARENT_SEQUENCE, MENU_SEQUENCE";
		Object[] lParams = new Object[1];
		lParams[0] = menuGroup;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MenuVb menuVb = new MenuVb();
				menuVb.setMenuProgram(rs.getString("MENU_PROGRAM"));
				menuVb.setMenuName(rs.getString("MENU_NAME"));
				menuVb.setMenuSequence(rs.getInt("MENU_SEQUENCE"));
				menuVb.setParentSequence(rs.getInt("PARENT_SEQUENCE"));
				menuVb.setSeparator(rs.getString("SEPARATOR"));
				menuVb.setMenuGroup(rs.getInt("MENU_GROUP"));
				menuVb.setMenuStatus(rs.getInt("MENU_STATUS"));
				menuVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return menuVb;
			}
		};
		ArrayList<MenuVb> menuList = (ArrayList<MenuVb>)getJdbcTemplate().query(sql, lParams, mapper);
		return menuList;
	}
	public String findVisionVariableValue(String pVariableName) throws DataAccessException {
		if(!ValidationUtil.isValid(pVariableName)){
			return null;
		}
		String sql = "select VALUE FROM VISION_VARIABLES where UPPER(VARIABLE) = UPPER(?)";
		Object[] lParams = new Object[1];
		lParams[0] = pVariableName;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("VALUE"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(sql, lParams, mapper);
		if(commonVbs != null && !commonVbs.isEmpty()){
			return commonVbs.get(0).getMakerName();
		}
		return null;
	}
	public void findDefaultHomeScreen(VisionUsersVb vObject) throws DataAccessException {
		int count = 0;
		String sql = "SELECT COUNT(1) FROM PWT_REPORT_SUITE WHERE VISION_ID = "+vObject.getVisionId();
		count = getJdbcTemplate().queryForInt(sql);
		/*if(count>0){
			vObject.setDefaultHomeScreen(true);
		}*/
	}
	public int getMaxOfId(){
		String sql = "select max(vision_id) from (Select max(vision_id) vision_id from vision_users UNION ALL select Max(vision_id) from vision_users_pend) AS NUM";
		int i = getJdbcTemplate().queryForInt(sql);
		return i;
	}
	public String getVisionBusinessDayForExpAnalysis(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("select FORMAT(BUSINESS_DATE,'MMM-yyyy') BUSINESS_DATE  from Vision_Business_Day  WHERE COUNTRY +'-'+ LE_BOOK=?",
				args,String.class);
	}
	
	public String getVisionBusinessDate(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("select FORMAT(BUSINESS_DATE,'dd-MMM-yyyy') BUSINESS_DATE  from Vision_Business_Day  WHERE COUNTRY +'-'+ LE_BOOK=?",
				args,String.class);
	}
	
	public String getVisionCurrentYearMonth(){
		return getJdbcTemplate().queryForObject("Select Format(convert(datetime,concat(Current_Year_Month,'01')),'MMM yyyy') CURRENT_YEAR_MONTH  from V_Curr_Year_Month",
				String.class);
	}

	public List<VcQueriesSrcVb> getQueryIdData(String queryId){
		String sql = "SELECT TAPPR.QUERY_ID, TAPPR.QUERY_DESCRIPTION, TAPPR.DATABASE_TYPE_AT, TAPPR.DATABASE_TYPE, TAPPR.DATABASE_CONNECTIVITY_DETAILS, "+
				" TAPPR.STG_DATABASE_CONNECTIVITY1, TAPPR.STG_DATABASE_CONNECTIVITY2,TAPPR.STG_DATABASE_CONNECTIVITY3,"+
				" TAPPR.LOOKUP_DATA_LOADING_AT, TAPPR.LOOKUP_DATA_LOADING, TAPPR.SQL_QUERY, "+
				" TAPPR.STG_QUERY1, TAPPR.STG_QUERY2, TAPPR.STG_QUERY3, TAPPR.POST_QUERY, TAPPR.VCQ_STATUS_NT, TAPPR.VCQ_STATUS, "+
				" TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR, TAPPR.MAKER, TAPPR.VERIFIER, "+
				" TAPPR.INTERNAL_STATUS, To_Char(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED, "+
				" To_Char(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "+
				" TAPPR.COLUMNS_METADATA, TAPPR.HASH_VARIABLE_SCRIPT,TAPPR.QUERY_TYPE_AT, TAPPR.QUERY_TYPE "+
				" FROM VC_QUERIES TAPPR "+
				"Where UPPER(TAppr.QUERY_ID) = UPPER(?) ";
		Object lParams[] = {queryId};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcQueriesSrcVb vcQueriesSrcVb = new VcQueriesSrcVb();
				vcQueriesSrcVb.setQueryId(rs.getString("QUERY_ID"));
				vcQueriesSrcVb.setQueryDescription(rs.getString("QUERY_DESCRIPTION"));
				vcQueriesSrcVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails1(rs.getString("STG_DATABASE_CONNECTIVITY1"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails2(rs.getString("STG_DATABASE_CONNECTIVITY2"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails3(rs.getString("STG_DATABASE_CONNECTIVITY3"));
				vcQueriesSrcVb.setLookupDataLoading(rs.getString("LOOKUP_DATA_LOADING"));
				try {
					vcQueriesSrcVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("SQL_QUERY"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery1(ValidationUtil.isValid(rs.getString("STG_QUERY1"))?URLEncoder.encode(rs.getString("STG_QUERY1"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY1"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery2(ValidationUtil.isValid(rs.getString("STG_QUERY2"))?URLEncoder.encode(rs.getString("STG_QUERY2"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY2"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery3(ValidationUtil.isValid(rs.getString("STG_QUERY3"))?URLEncoder.encode(rs.getString("STG_QUERY3"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY3"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setPostQuery(ValidationUtil.isValid(rs.getString("POST_QUERY"))?URLEncoder.encode(rs.getString("POST_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("POST_QUERY"));
					e.printStackTrace();
				}
				/*vcQueriesSrcVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY")):"");
				vcQueriesSrcVb.setStgQuery1(ValidationUtil.isValid(rs.getString("STG_QUERY1"))?URLEncoder.encode(rs.getString("STG_QUERY1")):"");
				vcQueriesSrcVb.setStgQuery2(ValidationUtil.isValid(rs.getString("STG_QUERY2"))?URLEncoder.encode(rs.getString("STG_QUERY2")):"");
				vcQueriesSrcVb.setStgQuery3(ValidationUtil.isValid(rs.getString("STG_QUERY3"))?URLEncoder.encode(rs.getString("STG_QUERY3")):"");
				vcQueriesSrcVb.setPostQuery(ValidationUtil.isValid(rs.getString("POST_QUERY"))?URLEncoder.encode(rs.getString("POST_QUERY")):"");*/
				vcQueriesSrcVb.setVcqStatusNt(rs.getInt("VCQ_STATUS_NT"));
				vcQueriesSrcVb.setVcqStatus(rs.getInt("VCQ_STATUS"));
				vcQueriesSrcVb.setDbStatus(rs.getInt("VCQ_STATUS"));
				vcQueriesSrcVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vcQueriesSrcVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vcQueriesSrcVb.setMaker(rs.getLong("MAKER"));
				vcQueriesSrcVb.setVerifier(rs.getLong("VERIFIER"));
				vcQueriesSrcVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vcQueriesSrcVb.setDateCreation(rs.getString("DATE_CREATION"));
				vcQueriesSrcVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vcQueriesSrcVb.setColumnsMetadataXML(ValidationUtil.isValid(rs.getString("COLUMNS_METADATA"))?rs.getString("COLUMNS_METADATA"):"");
				vcQueriesSrcVb.setHashVariableScript(ValidationUtil.isValid(rs.getString("HASH_VARIABLE_SCRIPT"))?rs.getString("HASH_VARIABLE_SCRIPT"):"");
				vcQueriesSrcVb.setQueryType(rs.getString("QUERY_TYPE"));
				return vcQueriesSrcVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	
	public String getDbScript(String macroVar){
		return getScriptValue(macroVar);
	}
	
	public String getScriptValue(String variableName){
		Object params[] = new Object[1];
		params[0] = variableName;
		String returnValue =getJdbcTemplate().queryForObject("select VARIABLE_SCRIPT from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE = 2 AND SCRIPT_TYPE='MACROVAR' AND UPPER(VARIABLE_NAME)=UPPER(?) ",
				params,String.class);
		return (!ValidationUtil.isValid(returnValue) ? "" : returnValue);
	}
	public boolean checkIfDataSourceIsLocal(String dbScript){
		try{
			String localIp = "", localPort = "", localSID = "";
			Matcher matObj = Pattern.compile("jdbc:oracle:thin:\\@(.*?):(.*?):(.*?)$",Pattern.DOTALL).matcher(getUrl());
			if(matObj.find()){
				localIp = String.valueOf(matObj.group(1));
				localPort = String.valueOf(matObj.group(2));
				localSID = String.valueOf(matObj.group(3));
			}
			String dbServiceName = CommonUtils.getValue(dbScript, "SERVICE_NAME");
			String  serNameChk =CommonUtils.getConstant(dbScript,"SERVICE_NAME");
			if(ValidationUtil.isValid(dbServiceName) && ValidationUtil.isValid(serNameChk)){
				if(serNameChk.equalsIgnoreCase("ENCRYPT")){
					dbServiceName =Crypto.decrypt(dbServiceName, "SERVICE_NAME");
				}
			}else{
				return false;
			}
			String dbOracleSid = CommonUtils.getValue(dbScript, "SID");
			String SidconstCheck =CommonUtils.getConstant(dbScript,"SERVICE_NAME");
			if(ValidationUtil.isValid(SidconstCheck) && SidconstCheck.equalsIgnoreCase("ENCRYPT")){
				dbOracleSid =Crypto.decrypt(dbOracleSid, "SERVICE_NAME");
			}
			/*if(!(dbServiceName.equalsIgnoreCase("")||dbOracleSid.equalsIgnoreCase(""))){
				return false;
			}*/
			if(ValidationUtil.isValid(dbServiceName) || ValidationUtil.isValid(dbOracleSid)){
				if(ValidationUtil.isValid(dbOracleSid)){
					if(!dbOracleSid.equalsIgnoreCase(localSID)){
						return false;
					}	
				}else{
					if(!dbServiceName.equalsIgnoreCase(localSID)){
						return false;
					}
					dbOracleSid =dbServiceName;
				}
			}
			
			
			String dbUserName = CommonUtils.getValue(dbScript, "USER");
			String ConstCheckUser =CommonUtils.getConstant(dbScript,"USER");
			if(ValidationUtil.isValid(ConstCheckUser) && ConstCheckUser.equalsIgnoreCase("ENCRYPT"))
				dbUserName = Crypto.decrypt(dbUserName, "USER");
			
			if(!ValidationUtil.isValid(dbUserName)){
				dbUserName = CommonUtils.getValue(dbScript, "DB_USER");
				ConstCheckUser =CommonUtils.getConstant(dbScript,"DB_USER");
				if(ValidationUtil.isValid(ConstCheckUser) && ConstCheckUser.equalsIgnoreCase("ENCRYPT"))
					dbUserName = Crypto.decrypt(dbUserName, "DB_USER");
			}
			if(!dbUserName.equalsIgnoreCase(getUserName())){
				return false;
			}
			String dbPassWord = CommonUtils.getValue(dbScript, "PWD");
			String ConstCheckPwd =CommonUtils.getConstant(dbScript,"USER");
			if(ValidationUtil.isValid(ConstCheckPwd) && ConstCheckPwd.equalsIgnoreCase("ENCRYPT"))
				dbPassWord = Crypto.decrypt(dbPassWord, "USER");
			
			if(!ValidationUtil.isValid(dbPassWord)){
				dbPassWord = CommonUtils.getValue(dbScript, "DB_PWD");
				ConstCheckPwd =CommonUtils.getConstant(dbScript,"DB_PWD");
				if(ValidationUtil.isValid(ConstCheckPwd) && ConstCheckPwd.equalsIgnoreCase("ENCRYPT"))
					dbPassWord = Crypto.decrypt(dbPassWord, "DB_PWD");
			}
			if(!dbPassWord.equals(getPassword())){
				return false;
			}
			String dbPortNumber = CommonUtils.getValue(dbScript, "DB_PORT");
			String ConstCheckPort =CommonUtils.getConstant(dbScript,"DB_PWD");
			if(ValidationUtil.isValid(ConstCheckPort) && ConstCheckPort.equalsIgnoreCase("ENCRYPT"))
				dbPortNumber = Crypto.decrypt(dbPortNumber, "DB_PWD");
					
			if(!dbPortNumber.equalsIgnoreCase(localPort)){
				return false;
			}
			String dbIp = CommonUtils.getValue(dbScript, "DB_IP");
			String ConstCheckIP =CommonUtils.getConstant(dbScript,"DB_PWD");
			if(ValidationUtil.isValid(ConstCheckIP) && ConstCheckIP.equalsIgnoreCase("ENCRYPT"))
				dbIp = Crypto.decrypt(dbIp,"DB_IP");
			if(!dbIp.equalsIgnoreCase(localIp)){
				return false;
			}
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
		return true;
	}
	@SuppressWarnings("resource")
	public ExceptionCode validateMutliSqlQuery(VcQueriesSrcVb vObj, String dbScript, String[] hashArr, String[] hashValArr, String type, List<List<PromptTreeVb>> promptData, String useCol, String disCol, String usedCols){
 		ExceptionCode exceptionCode = new ExceptionCode();
		Connection con = null;
		Connection constg1 = null;
		Statement stmt = null;
		ResultSet rs = null;
		Statement stmtfinal = null;
		ResultSet rsfinal = null;
		String level = "";
		String sessionId = String.valueOf(System.currentTimeMillis());
		exceptionCode = CommonUtils.getConnection(dbScript);
		if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
			con = (Connection) exceptionCode.getResponse();
		}else{
			return exceptionCode;
		}
		if(!ValidationUtil.isValid(vObj.getColumnsMetadataXML()) && ValidationUtil.isValid(vObj.getQueryColumnXML())){
			vObj.setColumnsMetadataXML(vObj.getQueryColumnXML());
		}
		String columnsMetadataXml = vObj.getColumnsMetadataXML();
		String stgTableName = "TVC_"+sessionId+"_STG_4";
		String returnTblName =  "";
		//L -Vc Config Linker
		if("L".equalsIgnoreCase(type)){
			returnTblName =usedCols;
			//columnsMetadataXml="";
		}
		String tempTblName = "";
		//R -Vc Report Generation
		if("R".equalsIgnoreCase(type)){
			sessionId = useCol;
			/*tempTblName = disCol;
			returnTblName = usedCols;*/
		}
		String stgTableName1 = "TVC_"+sessionId+"_STG_1";
		String stgTableName2 = "TVC_"+sessionId+"_STG_2";
		String stgTableName3 = "TVC_"+sessionId+"_STG_3";
		String stgTableNameMain = "TVC_"+sessionId+"_STG_MAIN";

		boolean isLocalDatasource = false;
		String tabQuery="";
		String insertSql = "";
		StringBuffer insertSmtValueSB = new StringBuffer(" VALUES (");
		PreparedStatement prepStmtForInsert = null;
	
		ArrayList<ArrayList<VcMainDataSourceMetaDataVb>> arrayListMain = null;
		ArrayList<VcMainDataSourceMetaDataVb> arrayListTree = null;
		TreeMap<Integer,HashMap<String,String>> columnTree = new TreeMap<Integer,HashMap<String,String>>();

		StringBuffer createStr = new StringBuffer("CREATE TABLE "+returnTblName+" ( ");
		StringBuffer insertStr = new StringBuffer("INSERT INTO "+returnTblName+" ( ");
		StringBuffer selectStrForDirectInsert = new StringBuffer("SELECT ");
		StringBuffer selectStrForDirectInsertQuery = new StringBuffer("SELECT ");

		
		final String COMMA = ",";
		final String SPACE = " ";
		final String NUMBER_STRING = " NUMBER";
		final String CHAR_STRING = " VARCHAR2";
		final String DECIMAL_STRING = " NUMBER";
		final String VARCHAR_STRING = " VARCHAR2";
		final String DATE_STRING = " DATE ";
		final String DATE_TIMESTAMP_STRING = " TIMESTAMP ";
		final String BYTE_STRING = " BYTE";
		final String NUMBER_MAX_LENGTH = "38";
		final String VARCHAR_MAX_LENGTH = "4000";
		final String DECIMAL_MAX_LENGTH = "38,10";
		final String CHAR_MAX_LENGTH = "2000";
		final String openBraket = "(";
		final String closeBraket = ")";
		
		LinkedHashMap<String,String> before2AfterChangeWordMap = new LinkedHashMap<String,String>();
		LinkedHashMap<String,String> before2AfterChangeIndexMap = new LinkedHashMap<String,String>();
		LinkedHashMap<String, String> columnsMetaData = new LinkedHashMap<String, String>();
		try {
			String sqlMainQuery="";
			Pattern pattern = Pattern.compile("#(.*?)#");
			Matcher matcher = null;
			for(int queryIndex=1; queryIndex<5; queryIndex++){
				String dbScriptStg ="";
				String stgQuery ="";
				String dbConnection ="";
				String dataBaseType = "";
				if(queryIndex==1 && ValidationUtil.isValid(vObj.getDatabaseConnectivityDetails1()) && ValidationUtil.isValid(vObj.getStgQuery1())){
					level = "Staging 1";
					tabQuery="Staging Query 1";
					stgQuery=vObj.getStgQuery1();
					dbConnection =vObj.getDatabaseConnectivityDetails1();
					dbScriptStg = getDbScript(vObj.getDatabaseConnectivityDetails1());
					dataBaseType =CommonUtils.getValue(dbScriptStg, "DATABASE_TYPE");
					returnTblName =stgTableName1;
				}else if (queryIndex==2 && ValidationUtil.isValid(vObj.getDatabaseConnectivityDetails2()) && ValidationUtil.isValid(vObj.getStgQuery2())){
					level = "Staging 2";
					tabQuery="Staging Query 2";
					stgQuery=vObj.getStgQuery2();
					dbConnection =vObj.getDatabaseConnectivityDetails2();
					dbScriptStg = getDbScript(vObj.getDatabaseConnectivityDetails2());
					dataBaseType =CommonUtils.getValue(dbScriptStg, "DATABASE_TYPE");
					returnTblName =stgTableName2;
				}else if (queryIndex==3 && ValidationUtil.isValid(vObj.getDatabaseConnectivityDetails3()) && ValidationUtil.isValid(vObj.getStgQuery3())){
					level = "Staging 3";
					tabQuery="Staging Query 3";
					stgQuery=vObj.getStgQuery3();
					dbConnection =vObj.getDatabaseConnectivityDetails3();
					dbScriptStg = getDbScript(vObj.getDatabaseConnectivityDetails3());
					dataBaseType =CommonUtils.getValue(dbScriptStg, "DATABASE_TYPE");
					returnTblName =stgTableName3;
				}else if (queryIndex==4  && ValidationUtil.isValid(vObj.getDatabaseConnectivityDetails()) && ValidationUtil.isValid(vObj.getSqlQuery())){
					level = "Main Query";
					tabQuery="Main Query";
					stgQuery=vObj.getSqlQuery();
					sqlMainQuery=vObj.getSqlQuery();
					dbConnection =vObj.getDatabaseConnectivityDetails();
					dbScriptStg = getDbScript(vObj.getDatabaseConnectivityDetails());
					dataBaseType =CommonUtils.getValue(dbScriptStg, "DATABASE_TYPE");
					returnTblName  = "TVC_"+sessionId+"_STG_4";
				}
				if((ValidationUtil.isValid(stgQuery) && ValidationUtil.isValid(dbConnection))){//&& !"V".equalsIgnoreCase(type)
					if(checkIfDataSourceIsLocal(dbScriptStg)){
						isLocalDatasource = true;
					}
					matcher = pattern.matcher(stgQuery);
					while(matcher.find()){
						if("TVC_SESSIONID_STG_1".equalsIgnoreCase(matcher.group(1))){
							stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", stgTableName1);
							returnTblName =stgTableName1;
						}
						if("TVC_SESSIONID_STG_2".equalsIgnoreCase(matcher.group(1))){
							stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", stgTableName2);
							returnTblName =stgTableName2;
						}
						if("TVC_SESSIONID_STG_3".equalsIgnoreCase(matcher.group(1))){
							stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", stgTableName3);
							returnTblName =stgTableName3;
						}
						if(queryIndex==4){
							if(!"TVC_SESSIONID_STG_1".equalsIgnoreCase(matcher.group(1)) && !"TVC_SESSIONID_STG_2".equalsIgnoreCase(matcher.group(1)) && !"TVC_SESSIONID_STG_3".equalsIgnoreCase(matcher.group(1))){
								sqlMainQuery = sqlMainQuery.replaceAll("#"+matcher.group(1)+"#", "#"+String.valueOf(matcher.group(1)).toUpperCase().replaceAll("\\s", "\\_")+"#");
								stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", "#"+String.valueOf(matcher.group(1)).toUpperCase().replaceAll("\\s", "\\_")+"#");
								returnTblName  = "TVC_"+sessionId+"_STG_4";
							}else{
								returnTblName  = "TVC_"+sessionId+"_STG_4";
							}
						}
					}
					boolean hashArrChecKNULL=false;
					if(hashArr!=null){ 
						for(String variable:hashArr){
							if(hashArrChecKNULL ==false && !ValidationUtil.isValid(variable)){
								hashArrChecKNULL=true;
							}
						}
					}
					if(hashArrChecKNULL==true){
						hashArr=null;
						hashValArr=null;
					}
					if(queryIndex==4){
						if(hashArr!=null && hashValArr!=null && hashArr.length==hashValArr.length){
							int k=0;
							for(String variable:hashArr){
								boolean checkHash = stgQuery.contains("#"+variable+"#");
								if(checkHash==false){
									variable=variable.toUpperCase();
									String up=hashArr[k].toUpperCase();
									hashArr[k]=up;
								}
								if(checkHash==false){
									variable=variable.toLowerCase();
									String lw=hashArr[k].toUpperCase();
									hashArr[k]=lw;
								}
								k++;
							}
						}
					}
								
								
					if(queryIndex==4){
						int index = 0;
						if(hashArr!=null && hashValArr!=null && hashArr.length==hashValArr.length){
							for(String variable:hashArr){
								int varGuessIndex = sqlMainQuery.indexOf("#"+variable+"#");
								while(varGuessIndex >= 0){
									String preString = sqlMainQuery.substring(0, varGuessIndex);
									String wholeWordBefChange = "";
									String wholeWordAfterChange = "";
									int startIndexOfMainSQL = 0;
									startIndexOfMainSQL = preString.indexOf(" ")!=-1?preString.lastIndexOf(" "):-1;
									int endIndexOfMainSQL = 0;
									endIndexOfMainSQL = sqlMainQuery.indexOf(" ",varGuessIndex+1);
									/* Get whole word  */
									wholeWordBefChange = (startIndexOfMainSQL != -1 && endIndexOfMainSQL != -1)
											? sqlMainQuery.substring(startIndexOfMainSQL, endIndexOfMainSQL)
											: (startIndexOfMainSQL == -1 && endIndexOfMainSQL != -1)
													? sqlMainQuery.substring(0, endIndexOfMainSQL)
													: sqlMainQuery.substring(startIndexOfMainSQL, sqlMainQuery.length());
									wholeWordBefChange = wholeWordBefChange.trim();
									wholeWordAfterChange = wholeWordBefChange.replaceFirst("#"+hashArr[index]+"#", hashValArr[index]).trim();
									String storingIndex = "";
									if(before2AfterChangeIndexMap.get(wholeWordAfterChange)!=null)
										storingIndex = before2AfterChangeIndexMap.get(wholeWordAfterChange);
									storingIndex = storingIndex + varGuessIndex + ",";
									before2AfterChangeIndexMap.put(wholeWordAfterChange.toUpperCase(),storingIndex);
									before2AfterChangeWordMap.put(wholeWordAfterChange.toUpperCase(), wholeWordBefChange);
									/* change the value in main query */
									if(startIndexOfMainSQL!=-1  && endIndexOfMainSQL!=-1)
										sqlMainQuery = sqlMainQuery.substring(0,startIndexOfMainSQL) + " " + wholeWordAfterChange + " " + sqlMainQuery.substring(endIndexOfMainSQL,sqlMainQuery.length());
									else if(startIndexOfMainSQL==-1)
										sqlMainQuery = wholeWordAfterChange + " " + sqlMainQuery.substring(endIndexOfMainSQL,sqlMainQuery.length());
									else if(endIndexOfMainSQL==-1)
										sqlMainQuery = sqlMainQuery.substring(0,startIndexOfMainSQL) + " " + wholeWordAfterChange;
									
									varGuessIndex = sqlMainQuery.indexOf("#"+variable+"#", varGuessIndex + 1);
								}
								index++;
							}
						}
					}else{
						String que=stgQuery;
						Pattern patternFreeTxt = Pattern.compile("select", Pattern.CASE_INSENSITIVE);
						Matcher matcherFreeTxt = patternFreeTxt.matcher(que);
						while(matcherFreeTxt.find()){
							String[] parts =que.split(matcherFreeTxt.group(0));
							int h=0;
							for(String partStr:parts){
								if(h==0){
									stgQuery ="Select ";
								}else if(h==1){
									stgQuery+= " "+partStr;
								}else{
									stgQuery+= " Select"+partStr;
								}
								h++;
							}
						}
					}
					if(queryIndex==4){
						if("R".equalsIgnoreCase(type)){
							returnTblName = usedCols;
						}
					}
					createStr = new StringBuffer("CREATE TABLE "+returnTblName+" ( ");
					insertStr = new StringBuffer("INSERT INTO "+returnTblName+" ( ");
					selectStrForDirectInsert = new StringBuffer("SELECT ");
					selectStrForDirectInsertQuery = new StringBuffer("SELECT ");
					insertSql = "";
					insertSmtValueSB = new StringBuffer(" VALUES (");
					
					
					
				
					stgQuery = CommonUtils.replaceHashTag(stgQuery, hashArr, hashValArr);
					
					//logger.error(tabQuery+"--"+isLocalDatasource+"--"+stgQuery);
					try{
					if(!isLocalDatasource){
						exceptionCode = CommonUtils.getConnection(dbScriptStg);
						if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
							constg1 = (Connection) exceptionCode.getResponse();
						}else{
							exceptionCode.setErrorMsg("["+tabQuery+"]. Cause - "+exceptionCode.getErrorMsg());
							return exceptionCode;
						}
						stmt = constg1.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
						try{
							rs =stmt.executeQuery(stgQuery);
							ResultSetMetaData metaData = rs.getMetaData();
							int columnCount = metaData.getColumnCount();
							String columnName="";
							for (int i = 1; i <= columnCount; i++) {
								  String coltype="D";
							      String display="T";
							      String format="-1";
								  int colTypeVal =metaData.getColumnType(i);
							      columnName = before2AfterChangeWordMap.get(metaData.getColumnName(i).toUpperCase());
							      if(!ValidationUtil.isValid(columnName)){
							    	   columnName =metaData.getColumnName(i);
							      }
		 					      if(colTypeVal ==2 || colTypeVal ==3 || colTypeVal ==4 || colTypeVal ==5 || colTypeVal ==6 || colTypeVal ==8){//2 NUMERIC/3	DECIMAL/4	INTEGER/5	SMALLINT/6	FLOAT/8 DOUBLE
										if(colTypeVal ==4 || colTypeVal ==5){//INTEGER/5	SMALLINT/6
											coltype="M";
											display="C";
											format="102";
										}else{
											coltype="M";
											display="N";
											format="1";
										}
							      }else if(colTypeVal ==12){
							    	  	coltype="D";
										display="T";
										format="-1";
							      }else if(colTypeVal ==91 || colTypeVal ==93){//Date//datetime
							    	  	coltype="D";
										display="D";
							    	    if(colTypeVal ==91){//91 date
											format="201";
										}else{
											format="202";
										}
							      }
					    		 columnsMetaData.put(columnName, coltype+"@-@"+display+"@-@"+format);
							  }
						}catch(Exception e){
							e.printStackTrace();
							logger.error(stgQuery);
							System.out.println(stgQuery);
							exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
							exceptionCode.setErrorMsg("Problem in creating table with QueryId -- ["+tabQuery+"]. Cause - "+e.getMessage());
							return exceptionCode;
						}
					}else{
						stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
						try{
							rs =stmt.executeQuery(stgQuery);
							ResultSetMetaData metaData = rs.getMetaData();
							int columnCount = metaData.getColumnCount();
							String columnName="";
							for (int i = 1; i <= columnCount; i++) {
								  String coltype="D";
							      String display="T";
							      String format="-1";
								  int colTypeVal =metaData.getColumnType(i);
							      columnName = before2AfterChangeWordMap.get(metaData.getColumnName(i).toUpperCase());
							      if(!ValidationUtil.isValid(columnName)){
							    	   columnName =metaData.getColumnName(i);
							      }
		 					      if(colTypeVal ==2 || colTypeVal ==3 || colTypeVal ==4 || colTypeVal ==5 || colTypeVal ==6 || colTypeVal ==8){//2 NUMERIC/3	DECIMAL/4	INTEGER/5	SMALLINT/6	FLOAT/8 DOUBLE
										if(colTypeVal ==4 || colTypeVal ==5){//INTEGER/5	SMALLINT/6
											coltype="M";
											display="C";
											format="102";
										}else{
											coltype="M";
											display="N";
											format="1";
										}
							      }else if(colTypeVal ==12){
							    	  	coltype="D";
										display="T";
										format="-1";
							      }else if(colTypeVal ==91 || colTypeVal ==93){//Date//datetime
							    	  	coltype="D";
										display="D";
							    	    if(colTypeVal ==91){//91 date
											format="201";
										}else{
											format="202";
										}
							      }
					    		 columnsMetaData.put(columnName, coltype+"@-@"+display+"@-@"+format);
							  }
						}catch(Exception e){
							e.printStackTrace();
							logger.error(stgQuery);
							System.out.println(stgQuery);
							exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
							exceptionCode.setErrorMsg("Problem in creating table with QueryId in ["+tabQuery+"]. Cause - "+e.getMessage());
							return exceptionCode;
						}
					}
					if(!isLocalDatasource){
						ResultSetMetaData metaData = rs.getMetaData();
						int columnCount = metaData.getColumnCount();
					    for (int i = 1; i <= columnCount; i++) {
					    	String columnName = metaData.getColumnName(i).toUpperCase();
					    	VcRGColumnMetadataVb tmpColumn = new VcRGColumnMetadataVb();
					    	if(vObj.getColMetadataAL()!=null){
					    		tmpColumn = vObj.getColMetadataAL().stream()
									.filter(tmpObj -> (tmpObj.getColName().equalsIgnoreCase(columnName))).findAny()
									.orElse(null);
					    	}
					    	if(!ValidationUtil.isValid(tmpColumn.getColDisplayType())){
					    		tmpColumn.setColDisplayType("Y");
					    	}
					     if((tmpColumn!=null && tmpColumn.getColDisplayType().equalsIgnoreCase("Y")) || (tmpColumn!=null && type.equalsIgnoreCase("R"))){
					    	String colType =metaData.getColumnTypeName(i);
					    	int colTypeVal =metaData.getColumnType(i);
					    	int precision =metaData.getPrecision(i);
					    	int scaling =metaData.getScale(i);
					    	String columnFormat="";
					    	createStr.append(columnName+SPACE);
					    	if(colTypeVal ==2 || colTypeVal ==3 || colTypeVal ==4 || colTypeVal ==5 || colTypeVal ==6 || colTypeVal ==8){//2 NUMERIC/3	DECIMAL/4	INTEGER/5	SMALLINT/6	FLOAT/8 DOUBLE
								insertStr.append(columnName);
								insertSmtValueSB.append("?");	
								if(colTypeVal ==4 || colTypeVal ==5){//INTEGER/5	SMALLINT/6
									columnFormat ="999999999999999990";
									createStr.append(NUMBER_STRING+openBraket+(NUMBER_MAX_LENGTH)+closeBraket);
								}else{
									columnFormat ="999,999,999,999,999,990.00";
									createStr.append(NUMBER_STRING+openBraket+(DECIMAL_MAX_LENGTH)+closeBraket);
								}
								selectStrForDirectInsert.append("trim(TO_CHAR("+columnName+", '"+columnFormat+"'))"+SPACE+columnName);
								selectStrForDirectInsertQuery.append(columnName);
					    	}else if(colTypeVal ==12){//VARCHAR2(2000 BYTE)
								createStr.append(VARCHAR_STRING+openBraket+VARCHAR_MAX_LENGTH+SPACE+BYTE_STRING+closeBraket);
								insertStr.append(columnName);
								insertSmtValueSB.append("?");
								selectStrForDirectInsert.append(columnName);
								selectStrForDirectInsertQuery.append(columnName);
					    	}else if(colTypeVal ==91 || colTypeVal ==93){//Date//datetime
					    		if(colTypeVal ==91){
					    			createStr.append(DATE_STRING);
					    		}else{
					    			createStr.append(DATE_TIMESTAMP_STRING);
					    		}
								insertStr.append(columnName);
								insertSmtValueSB.append("?");
								if(dataBaseType.equalsIgnoreCase("MYSQL")){
									if(colTypeVal ==91){
										selectStrForDirectInsert.append("DATE_FORMAT("+columnName+",'%d-%b-%Y')"+SPACE+columnName);
										selectStrForDirectInsertQuery.append("DATE_FORMAT("+columnName+",'%d-%b-%Y')"+SPACE+columnName);
									}else{
										selectStrForDirectInsert.append("DATE_FORMAT("+columnName+",'%d-%b-%Y %r')"+SPACE+columnName);
										selectStrForDirectInsertQuery.append("DATE_FORMAT("+columnName+",'%d-%b-%Y %r')"+SPACE+columnName);
									}
								}else if(dataBaseType.equalsIgnoreCase("MSSQL")){
									if(colTypeVal ==93){
										selectStrForDirectInsert.append("REPLACE(UPPER(convert(varchar, "+columnName+", 106)),' ','-')+' '+convert(varchar, "+columnName+", 8) "+SPACE+columnName);
										selectStrForDirectInsertQuery.append("REPLACE(UPPER(convert(varchar, "+columnName+", 106)),' ','-')+' '+convert(varchar, "+columnName+", 8) "+SPACE+columnName);
									}else{
										selectStrForDirectInsert.append("REPLACE(UPPER(convert(varchar, "+columnName+", 106)),' ','-') "+SPACE+columnName);
										selectStrForDirectInsertQuery.append("REPLACE(UPPER(convert(varchar, "+columnName+", 106)),' ','-') "+SPACE+columnName);
									}
								}else{
									if(colTypeVal ==91){
										selectStrForDirectInsert.append("TO_CHAR("+columnName+", 'DD-MON-YYYY')"+SPACE+columnName);
										selectStrForDirectInsertQuery.append("TO_CHAR("+columnName+", 'DD-MON-YYYY')"+SPACE+columnName);
									}else{
										selectStrForDirectInsert.append("TO_CHAR("+columnName+", 'DD-MON-YYYY HH:MI:SS AM')"+SPACE+columnName);
										selectStrForDirectInsertQuery.append("TO_CHAR("+columnName+", 'DD-MON-YYYY HH:MI:SS AM')"+SPACE+columnName);
									}
								}
					    	}else {
					    		createStr.append(VARCHAR_STRING+openBraket+VARCHAR_MAX_LENGTH+SPACE+BYTE_STRING+closeBraket);
								insertStr.append(columnName);
								insertSmtValueSB.append("?");
								selectStrForDirectInsert.append(columnName);
								selectStrForDirectInsertQuery.append(columnName);
					    	}
				    	
				    	createStr.append(COMMA+SPACE);
						selectStrForDirectInsertQuery.append(COMMA+SPACE);
						selectStrForDirectInsert.append(COMMA+SPACE);
						insertStr.append(COMMA+SPACE);
						insertSmtValueSB.append(COMMA+SPACE);
					    }
				    }
				    
					    if(createStr.lastIndexOf(",") != -1){
					    	 createStr = new StringBuffer(createStr.substring(0, createStr.lastIndexOf(",")));
						   createStr = new StringBuffer(createStr.substring(0, (createStr.length())) + ")");
					    }
					    if(insertStr.lastIndexOf(",") != -1){
					    	insertStr = new StringBuffer(insertStr.substring(0, insertStr.lastIndexOf(",")));
					    	insertStr = new StringBuffer(insertStr.substring(0, (insertStr.length())) + ")");
					    }
					    if(insertSmtValueSB.lastIndexOf(",") != -1){
					    	insertSmtValueSB = new StringBuffer(insertSmtValueSB.substring(0, insertSmtValueSB.lastIndexOf(",")));
					    	insertSmtValueSB = new StringBuffer(insertSmtValueSB.substring(0, (insertSmtValueSB.length())) + ")");
					    }
						insertSql = insertStr + "" + insertSmtValueSB;
	
						if(selectStrForDirectInsert.lastIndexOf(",") != -1){
							selectStrForDirectInsert = new StringBuffer(selectStrForDirectInsert.substring(0, selectStrForDirectInsert.lastIndexOf(",")));
							selectStrForDirectInsert = new StringBuffer(selectStrForDirectInsert.substring(0, (selectStrForDirectInsert.length())) + " FROM ");
						}
						if(selectStrForDirectInsertQuery.lastIndexOf(",") != -1){
							selectStrForDirectInsertQuery = new StringBuffer(selectStrForDirectInsertQuery.substring(0, selectStrForDirectInsertQuery.lastIndexOf(",")));
							selectStrForDirectInsertQuery = new StringBuffer(selectStrForDirectInsertQuery.substring(0, (selectStrForDirectInsertQuery.length())) + " FROM ");
						}
					}
					
					String dbScriptStgFinal =getDbScript(vObj.getDatabaseConnectivityDetails());
				    try{
						stmtfinal = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
					}catch(Exception e){
						e.printStackTrace();
						exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
						exceptionCode.setErrorMsg("Problem in creating table with QueryId : ["+tabQuery+"]. Cause - "+e.getMessage());
						return exceptionCode;
					}
				    
					if(queryIndex ==4){
						if("R".equalsIgnoreCase(type)){ 
							sessionId = useCol;
							tempTblName = disCol;
							returnTblName = usedCols;
						}
						try{ stmt.executeQuery("DROP TABLE "+tempTblName+" PURGE"); }catch(Exception e){}
						try{ stmt.executeQuery("DROP TABLE "+returnTblName+" PURGE"); }catch(Exception e){}
					}else{
						try{ stmt.executeQuery("DROP TABLE "+tempTblName+" PURGE"); }catch(Exception e){}
					}
					//CHECK PURPOSE  
					if(!isLocalDatasource){
						   // droptable(returnTblName);
							exceptionCode = executeSql(String.valueOf(createStr), null);
						if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
							logger.error(String.valueOf(createStr));
							System.out.println(String.valueOf(createStr));
							exceptionCode.setErrorMsg("Problem in creating table with QueryId - ["+tabQuery+"]. Cause - "+exceptionCode.getErrorMsg());
							return exceptionCode;
						     }
					}        
						if(isLocalDatasource){
						try{
							if(queryIndex==4){
								if(ValidationUtil.isValid(vObj.getColumnsMetadataXML())){
									  Set<String> keys = columnsMetaData.keySet();
									  LinkedHashMap<String, String> columnsMetaDataT = new LinkedHashMap<String, String>();
									  for(String columnName:keys){
										  String coltype="D";
									      String display="T";
									      String format="-1";
									      Matcher matcher2 = Pattern.compile("<column><name>"+columnName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>", Pattern.DOTALL).matcher(vObj.getColumnsMetadataXML());
									      if(matcher2.find()) {
									    	  coltype =ValidationUtil.isValid(matcher2.group(1)) ? matcher2.group(1) : "";
									    	  display =ValidationUtil.isValid(matcher2.group(3)) ? matcher2.group(3) : "D";
									    	  format =ValidationUtil.isValid(matcher2.group(4)) ? matcher2.group(4) : "";
									    	  columnsMetaDataT.put(columnName, coltype+"@-@"+display+"@-@"+format);
									      }else{
									    	  columnsMetaDataT.put(columnName,columnsMetaData.get(columnName)); 
									      }
									  }
									  columnsMetaData = columnsMetaDataT;
									
							    	String columnType = "D"; //Dimension/Measure/Identifier
									String columnDisplay = "T"; //Text/Date/Number/Count
									String columnFormat = "-1"; //Date/Number/Count
									String dateColumnFormat ="";
									String dateColumnConvert ="";
									String length = "2000";//columnName.length()

									
								if(vObj.getColMetadataAL()!=null){	
									for(String k:keys){
										VcRGColumnMetadataVb tmpColumn = vObj.getColMetadataAL().stream()
												.filter(tmpObj -> (tmpObj.getColName().equalsIgnoreCase(k))).findAny()
												.orElse(null);
										
									if((tmpColumn!=null && tmpColumn.getColDisplayType().equalsIgnoreCase("Y")) || (vObj.getReportType().equalsIgnoreCase("S"))){

										String colDetails = columnsMetaData.get(k);
										String[] colData=	colDetails.split("@-@");
										String columnName = k;
										columnType = colData[0];
										columnDisplay = colData[1];
										columnFormat = colData[2];
										
										if("null".equalsIgnoreCase(columnFormat)){
										 	columnFormat="";
										}
										if(!ValidationUtil.isValid(columnDisplay) || "null".equalsIgnoreCase(columnDisplay)){
												if("T".equalsIgnoreCase(columnType) || "D".equalsIgnoreCase(columnType)){
													columnDisplay="T";
													columnFormat="-1";
												}else if("M".equalsIgnoreCase(columnType) || "N".equalsIgnoreCase(columnType)){
													columnDisplay="N";
													columnFormat="1";
												}
											}
											if(ValidationUtil.isValid(columnFormat) && columnFormat.equalsIgnoreCase("-1") && "D".equalsIgnoreCase(columnDisplay)){
												columnFormat="201";
											}
											if(ValidationUtil.isValid(columnFormat) && !columnFormat.equalsIgnoreCase("-1")){
												if(columnDisplay=="D"){
													dateColumnFormat =getMacroVarTag(dataBaseType, "DATE_FORMAT",columnFormat);
													dateColumnConvert =getMacroVarTag(dataBaseType, "DATE_CONVERT",columnFormat);
												}else{
													int[] colFormat= new int[]{Integer.parseInt(columnFormat)}; 	
													List collTemp = findNumSubTabsByNumTabAndNumSubTab(40,colFormat);
													if(collTemp!=null && collTemp.size()>0){
														NumSubTabVb numSubTabVb = (NumSubTabVb)collTemp.get(0);
														columnFormat =numSubTabVb.getDescription();
													}
												}
											}
											createStr.append(columnName+SPACE);
											if("C".equalsIgnoreCase(columnDisplay)) {
												createStr.append(NUMBER_STRING+openBraket+(NUMBER_MAX_LENGTH)+closeBraket);
												selectStrForDirectInsert.append("trim(TO_CHAR("+columnName+", '"+columnFormat+"'))"+SPACE+columnName);
												selectStrForDirectInsertQuery.append(columnName);
											} else if("D".equalsIgnoreCase(columnDisplay)) {
												createStr.append(DATE_STRING);
												if(ValidationUtil.isValid("E")){//EXPORT
													selectStrForDirectInsert.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
													if(ValidationUtil.isValid(dateColumnFormat)){
														String fmt =dateColumnFormat.replace("#VALUE#", columnName);
														selectStrForDirectInsertQuery.append(fmt+SPACE+columnName);	
													}else{
														selectStrForDirectInsertQuery.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
													}
												}else {
													if(ValidationUtil.isValid(dateColumnFormat)){
														String fmt =dateColumnFormat.replace("#VALUE#", columnName);
														selectStrForDirectInsert.append(fmt+SPACE+columnName);	
														selectStrForDirectInsertQuery.append(fmt+SPACE+columnName);	
													}else{
														selectStrForDirectInsert.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
														selectStrForDirectInsertQuery.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
													}
												}
											} else if("N".equalsIgnoreCase(columnDisplay)) {
												createStr.append(DECIMAL_STRING+openBraket+(DECIMAL_MAX_LENGTH)+closeBraket);
												selectStrForDirectInsert.append("trim(TO_CHAR("+columnName+", '"+columnFormat+"'))"+SPACE+columnName);
												selectStrForDirectInsertQuery.append(columnName);
											} else if("T".equalsIgnoreCase(columnDisplay)) {
												createStr.append(CHAR_STRING+openBraket+(ValidationUtil.isValid(length)?length:CHAR_MAX_LENGTH)+SPACE+BYTE_STRING+closeBraket);
												selectStrForDirectInsert.append(columnName);
												selectStrForDirectInsertQuery.append(columnName);
											} else if("Y".equalsIgnoreCase(columnDisplay)) {
												createStr.append(VARCHAR_STRING+openBraket+(ValidationUtil.isValid(length)?length:VARCHAR_MAX_LENGTH)+SPACE+BYTE_STRING+closeBraket);
												selectStrForDirectInsert.append(columnName);
												selectStrForDirectInsertQuery.append(columnName);
											} else {
												exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
												exceptionCode.setErrorMsg("No proper data-type maintained for the column ["+columnName+"] column meta data in QueryId ["+vObj.getQueryId()+"]");
												return exceptionCode;
											}
											if("T".equalsIgnoreCase(columnType)) {
												if("D".equalsIgnoreCase(columnDisplay)) {
													insertStr.append(columnName);
													if(ValidationUtil.isValid(dateColumnConvert)){
														String fmt =dateColumnConvert.replace("#VALUE#", "?");
														insertSmtValueSB.append(fmt);	
													}else{
														insertSmtValueSB.append("TO_DATE(?, '"+columnFormat+"')");
													}
												} else {
													insertStr.append(columnName);
													insertSmtValueSB.append(" ?");
												}
											} else {
												if("D".equalsIgnoreCase(columnDisplay)) {
													insertStr.append(columnName);
													if(ValidationUtil.isValid(dateColumnConvert)){
														String fmt =dateColumnConvert.replace("#VALUE#", "?");
														insertSmtValueSB.append(fmt);
													}else{
														insertSmtValueSB.append("TO_DATE(?, '"+columnFormat+"')");
													}
												} else {
													insertStr.append(columnName);
													insertSmtValueSB.append(" ?");
												}
											}
											createStr.append(COMMA+SPACE);
											selectStrForDirectInsertQuery.append(COMMA+SPACE);
											selectStrForDirectInsert.append(COMMA+SPACE);
											insertStr.append(COMMA+SPACE);
											insertSmtValueSB.append(COMMA+SPACE);
									  }
									}
								}else{
									for(String k:keys){

									String colDetails = columnsMetaData.get(k);
									String[] colData=	colDetails.split("@-@");
									String columnName = k;
									columnType = colData[0];
									columnDisplay = colData[1];
									columnFormat = colData[2];
									
									if("null".equalsIgnoreCase(columnFormat)){
									 	columnFormat="";
									}
									if(!ValidationUtil.isValid(columnDisplay) || "null".equalsIgnoreCase(columnDisplay)){
											if("T".equalsIgnoreCase(columnType) || "D".equalsIgnoreCase(columnType)){
												columnDisplay="T";
												columnFormat="-1";
											}else if("M".equalsIgnoreCase(columnType) || "N".equalsIgnoreCase(columnType)){
												columnDisplay="N";
												columnFormat="1";
											}
										}
										if(ValidationUtil.isValid(columnFormat) && columnFormat.equalsIgnoreCase("-1") && "D".equalsIgnoreCase(columnDisplay)){
											columnFormat="201";
										}
										if(ValidationUtil.isValid(columnFormat) && !columnFormat.equalsIgnoreCase("-1")){
											if(columnDisplay=="D"){
												dateColumnFormat =getMacroVarTag(dataBaseType, "DATE_FORMAT",columnFormat);
												dateColumnConvert =getMacroVarTag(dataBaseType, "DATE_CONVERT",columnFormat);
											}else{
												int[] colFormat= new int[]{Integer.parseInt(columnFormat)}; 	
												List collTemp = findNumSubTabsByNumTabAndNumSubTab(40,colFormat);
												if(collTemp!=null && collTemp.size()>0){
													NumSubTabVb numSubTabVb = (NumSubTabVb)collTemp.get(0);
													columnFormat =numSubTabVb.getDescription();
												}
											}
										}
										createStr.append(columnName+SPACE);
										if("C".equalsIgnoreCase(columnDisplay)) {
											createStr.append(NUMBER_STRING+openBraket+(NUMBER_MAX_LENGTH)+closeBraket);
											selectStrForDirectInsert.append("trim(TO_CHAR("+columnName+", '"+columnFormat+"'))"+SPACE+columnName);
											selectStrForDirectInsertQuery.append(columnName);
										} else if("D".equalsIgnoreCase(columnDisplay)) {
											createStr.append(DATE_STRING);
											if(ValidationUtil.isValid("E")){//EXPORT
												selectStrForDirectInsert.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
												if(ValidationUtil.isValid(dateColumnFormat)){
													String fmt =dateColumnFormat.replace("#VALUE#", columnName);
													selectStrForDirectInsertQuery.append(fmt+SPACE+columnName);	
												}else{
													selectStrForDirectInsertQuery.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
												}
											}else {
												if(ValidationUtil.isValid(dateColumnFormat)){
													String fmt =dateColumnFormat.replace("#VALUE#", columnName);
													selectStrForDirectInsert.append(fmt+SPACE+columnName);	
													selectStrForDirectInsertQuery.append(fmt+SPACE+columnName);	
												}else{
													selectStrForDirectInsert.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
													selectStrForDirectInsertQuery.append("TO_CHAR("+columnName+", '"+columnFormat+"')"+SPACE+columnName);
												}
											}
										} else if("N".equalsIgnoreCase(columnDisplay)) {
											createStr.append(DECIMAL_STRING+openBraket+(DECIMAL_MAX_LENGTH)+closeBraket);
											selectStrForDirectInsert.append("trim(TO_CHAR("+columnName+", '"+columnFormat+"'))"+SPACE+columnName);
											selectStrForDirectInsertQuery.append(columnName);
										} else if("T".equalsIgnoreCase(columnDisplay)) {
											createStr.append(CHAR_STRING+openBraket+(ValidationUtil.isValid(length)?length:CHAR_MAX_LENGTH)+SPACE+BYTE_STRING+closeBraket);
											selectStrForDirectInsert.append(columnName);
											selectStrForDirectInsertQuery.append(columnName);
										} else if("Y".equalsIgnoreCase(columnDisplay)) {
											createStr.append(VARCHAR_STRING+openBraket+(ValidationUtil.isValid(length)?length:VARCHAR_MAX_LENGTH)+SPACE+BYTE_STRING+closeBraket);
											selectStrForDirectInsert.append(columnName);
											selectStrForDirectInsertQuery.append(columnName);
										} else {
											exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
											exceptionCode.setErrorMsg("No proper data-type maintained for the column ["+columnName+"] column meta data in QueryId ["+vObj.getQueryId()+"]");
											return exceptionCode;
										}
										if("T".equalsIgnoreCase(columnType)) {
											if("D".equalsIgnoreCase(columnDisplay)) {
												insertStr.append(columnName);
												if(ValidationUtil.isValid(dateColumnConvert)){
													String fmt =dateColumnConvert.replace("#VALUE#", "?");
													insertSmtValueSB.append(fmt);	
												}else{
													insertSmtValueSB.append("TO_DATE(?, '"+columnFormat+"')");
												}
											} else {
												insertStr.append(columnName);
												insertSmtValueSB.append(" ?");
											}
										} else {
											if("D".equalsIgnoreCase(columnDisplay)) {
												insertStr.append(columnName);
												if(ValidationUtil.isValid(dateColumnConvert)){
													String fmt =dateColumnConvert.replace("#VALUE#", "?");
													insertSmtValueSB.append(fmt);
												}else{
													insertSmtValueSB.append("TO_DATE(?, '"+columnFormat+"')");
												}
											} else {
												insertStr.append(columnName);
												insertSmtValueSB.append(" ?");
											}
										}
										createStr.append(COMMA+SPACE);
										selectStrForDirectInsertQuery.append(COMMA+SPACE);
										selectStrForDirectInsert.append(COMMA+SPACE);
										insertStr.append(COMMA+SPACE);
										insertSmtValueSB.append(COMMA+SPACE);
									}
								}

									if("R".equalsIgnoreCase(type)){
										sessionId = useCol;
										tempTblName = disCol;
										returnTblName = usedCols;
									
										rs = stmt.executeQuery("CREATE TABLE "+ tempTblName +" AS "+stgQuery);
										try{
											rs = stmt.executeQuery("CREATE TABLE "+ returnTblName +" AS SELECT * FROM "+tempTblName);
										}catch(Exception e){
											exceptionCode.setErrorMsg("Create table. Cause - "+"CREATE TABLE "+ returnTblName +" AS "+tempTblName);
											exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
											return exceptionCode;
										}	
									
										try{ stmt.executeQuery("DROP TABLE "+tempTblName+" PURGE"); }catch(Exception e){}
									}else{
										try{
											if(!ValidationUtil.isValid(returnTblName)){
												returnTblName  = "TVC_"+sessionId+"_STG_4";
											}
											rs = stmt.executeQuery("CREATE TABLE "+ returnTblName +" AS "+stgQuery);
										}catch(Exception e){
											exceptionCode.setErrorMsg("Create table. Cause -- "+"CREATE TABLE "+ returnTblName +" AS "+stgQuery);
											exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
											return exceptionCode;
										}
										try{
											String check= selectStrForDirectInsertQuery.toString();
											if(!check.equalsIgnoreCase("SELECT ")){
												selectStrForDirectInsertQuery = new StringBuffer(selectStrForDirectInsertQuery.substring(0, selectStrForDirectInsertQuery.lastIndexOf(",")));
												selectStrForDirectInsertQuery = new StringBuffer(selectStrForDirectInsertQuery.substring(0, (selectStrForDirectInsertQuery.length())) + " FROM ");
												rs = stmt.executeQuery(selectStrForDirectInsertQuery +" "+returnTblName);
											}else{
												rs = stmt.executeQuery("SELECT* from "+ returnTblName +"");
											}
										}catch(Exception e){
											exceptionCode.setErrorMsg("Create table. Cause - "+selectStrForDirectInsertQuery +" "+stgQuery);
											exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
											return exceptionCode;
										}
									}
								}else{
									rs = stmt.executeQuery(stgQuery);
								}
							}else{
								rs = stmt.executeQuery("CREATE TABLE "+ returnTblName +" AS "+stgQuery);
							}
						}catch(Exception e){
							exceptionCode.setErrorMsg("["+tabQuery+"] Create table. Cause - "+"CREATE TABLE "+ returnTblName +" AS "+stgQuery+" ["+e.getMessage()+"] ");
							exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
							return exceptionCode;
						}
					}else{
						if(!"L".equalsIgnoreCase(type)){
                        	Connection connectionForInsert = null;
							ResultSetMetaData rsmd = null;
							exceptionCode = CommonUtils.getConnection(dbScriptStgFinal);
							if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
								connectionForInsert = getAppJdbcConnection();
							}else{
								exceptionCode.setErrorMsg("["+tabQuery+"]. Cause - "+exceptionCode.getErrorMsg());
								return exceptionCode;
							}
							connectionForInsert = getAppJdbcConnection();
							prepStmtForInsert = connectionForInsert.prepareStatement(insertSql,ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
							int fetchSize = 500;
							stmt.setFetchSize(fetchSize);
							
							String q =selectStrForDirectInsertQuery+" ("+stgQuery.trim()+") a";
							String q1 =selectStrForDirectInsertQuery+" ("+stgQuery.trim()+ " OFFSET 0 rows) a";
									
							if(dataBaseType.equalsIgnoreCase("MYSQL")){
								rs = stmt.executeQuery(q);
							}else if(dataBaseType.equalsIgnoreCase("MSSQL")){
								try{
									rs = stmt.executeQuery(q1);
								}catch(Exception e){
									System.out.println("MSSQL Query Running without Offset....!");
									rs = stmt.executeQuery(q);
								}
							}else{
								rs = stmt.executeQuery(q);
							}
							
							rsmd = rs.getMetaData();
							int colCount = rsmd.getColumnCount();
							int recordCount = 0;
							while(rs.next()){
								for(int colIndex = 1;colIndex<=colCount;colIndex++){
									String colName = rsmd.getColumnName(colIndex);
									try{
										prepStmtForInsert.setObject(colIndex, rs.getObject(colName));
									}catch(Exception e){
										e.printStackTrace();
									}
								}
								prepStmtForInsert.addBatch();
								if(recordCount%1000==0){
									try{
										prepStmtForInsert.executeBatch();
										exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
									}catch(Exception e){
										e.printStackTrace();
										exceptionCode.setErrorMsg("["+tabQuery+"] Problem in inserting record into created temp table at record count "+recordCount+". Cause - "+e.getMessage());
										exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
										return exceptionCode;
									}
								}
								recordCount++;
							}
							if(recordCount%1000!=0){
								try{
									prepStmtForInsert.executeBatch();
									exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
								}catch(Exception e){
									e.printStackTrace();
									exceptionCode.setErrorMsg("["+tabQuery+"] Problem in inserting record into created temp table at record count "+recordCount+". Cause - "+e.getMessage());
									exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
									return exceptionCode;
								}
							}
							JdbcUtils.closeStatement(prepStmtForInsert);
							DataSourceUtils.releaseConnection(connectionForInsert, getDataSource());
							exceptionCode = CommonUtils.getConnection(dbScriptStgFinal);
							if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
								connectionForInsert = (Connection) exceptionCode.getResponse();
							}else{
								exceptionCode.setErrorMsg("["+tabQuery+"]. Cause - "+exceptionCode.getErrorMsg());
								return exceptionCode;
							}
					 }
						
					}
				}catch(Exception e){
					e.printStackTrace();
					exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
					exceptionCode.setErrorMsg("Problem in creating table with QueryId in ["+tabQuery+"]. Cause ----- "+e.getMessage());
					return exceptionCode;
				}
				}
			}

				//V -Vc Query
				//M -Vc Config- Manual query table formation
				//P -Vc Report Generation - Prompts
				//D -Vc Report Design - Validate
				//R -Vc Report Generation
				String columnName ="";
				if("R".equalsIgnoreCase(type)){
					exceptionCode.setRequest("Main Query["+selectStrForDirectInsertQuery+" ("+sqlMainQuery+")]");
				}else if("V".equalsIgnoreCase(type)){
					exceptionCode.setRequest(columnsMetaData);
				}else if("M".equalsIgnoreCase(type)){
					int colCount = rs.getMetaData().getColumnCount();
					VcMainDataSourceMetaDataVb vObjTableDSMD = new VcMainDataSourceMetaDataVb();
					List<VcMainDataSourceMetaDataVb> colList = new ArrayList<VcMainDataSourceMetaDataVb>();
					VcMainDataSourceMetaDataVb vObjColDSMD = null;
					for (int  columnIndex= 1 ;columnIndex <= colCount; columnIndex++){
						vObjColDSMD = new VcMainDataSourceMetaDataVb();
						vObjColDSMD.setColumnName(rs.getMetaData().getColumnName(columnIndex));
						vObjColDSMD.setColumnType((rs.getMetaData().getColumnType(columnIndex)==2)?"M":"D");
						colList.add(vObjColDSMD);
					}
					vObjTableDSMD.setTableName(vObj.getTableName());
					vObjTableDSMD.setTabColumsMetaData(vObj.getColPrp1());
					vObjTableDSMD.setChild(colList);
					arrayListTree = new ArrayList<VcMainDataSourceMetaDataVb>();
					arrayListTree.add(vObjTableDSMD);
					arrayListMain = new ArrayList<ArrayList<VcMainDataSourceMetaDataVb>>();
					arrayListTree.get(0).setJsonFormationFor("ManualQuery");
					arrayListMain.add(arrayListTree);
					exceptionCode.setOtherInfo(arrayListMain);
				}else if("P".equalsIgnoreCase(type)){
					List<PromptTreeVb> promptTree = new ArrayList<PromptTreeVb>();
					while (rs.next()) {
						PromptTreeVb promptInputVb =new PromptTreeVb();
						String mapData= rs.getString(useCol);
						if(ValidationUtil.isValid(usedCols)){
							String[] data=usedCols.split("@-@");
							for (int i = 0; i < data.length; i++) {
						         if(ValidationUtil.isValid(mapData)){
						        	 mapData= mapData+"@-@"+rs.getString(data[i]);
						         }
							 }	
						}
						promptInputVb.setField1(mapData);
						promptInputVb.setField2(rs.getString(disCol));
						promptTree.add(promptInputVb);
			        }
					promptData.add(promptTree);
					 ResultSetMetaData metaData = rs.getMetaData();
					 int columnCount = metaData.getColumnCount();
				    ArrayList<String> columns = new ArrayList<String>();
				    for (int i = 1; i < columnCount; i++) {
				      columnName = metaData.getColumnName(i);
				      columns.add(columnName);
				    }
					exceptionCode.setRequest(promptData);
				}else if("D".equalsIgnoreCase(type)){
		    		int j=1;
		    		Matcher colMatcher = Pattern.compile("\\<column\\>(.*?)\\<\\/column\\>", Pattern.DOTALL).matcher(columnsMetadataXml);
		    		while(colMatcher.find()){
						HashMap<String,String> columns =new HashMap<String,String>();
		    			String colData = colMatcher.group(1);
		    			Matcher colNameMatcher = Pattern.compile("\\<name\\>(.*?)\\<\\/name\\>", Pattern.DOTALL).matcher(colData);
		    			String colName = colNameMatcher.find()?colNameMatcher.group(1):"";
		    			Matcher colTypeMatcher = Pattern.compile("\\<type\\>(.*?)\\<\\/type\\>", Pattern.DOTALL).matcher(colData);
		    			String colAttributeType = colTypeMatcher.find()?colTypeMatcher.group(1):"";
		    			columns.put(colName,colAttributeType);
		    			columnTree.put(j,columns);
		    			j=j+1;
		    		}
		    		exceptionCode.setRequest(columnTree);
				}
			
			String dbSetParam1 = CommonUtils.getValue(dbScript, "DB_SET_PARAM1");
			String dbSetParam2 = CommonUtils.getValue(dbScript, "DB_SET_PARAM2");
			String dbSetParam3 = CommonUtils.getValue(dbScript, "DB_SET_PARAM3");
			
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			if(ValidationUtil.isValid(dbSetParam1)){
				level = "DB Param 1";
				stmt.executeUpdate(dbSetParam1);
			}
			if(ValidationUtil.isValid(dbSetParam2)){
				level = "DB Param 2";
				stmt.executeUpdate(dbSetParam2);
			}
			if(ValidationUtil.isValid(dbSetParam3)){
				level = "DB Param 3";
				stmt.executeUpdate(dbSetParam3);
			}
			if(ValidationUtil.isValid(vObj.getPostQuery())){
				String stgQuery = vObj.getPostQuery();
				matcher = pattern.matcher(stgQuery);
				while(matcher.find()){
					if("TVC_SESSIONID_STG_1".equalsIgnoreCase(matcher.group(1)))
						stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", stgTableName1);
					if("TVC_SESSIONID_STG_2".equalsIgnoreCase(matcher.group(1)))
						stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", stgTableName2);
					if("TVC_SESSIONID_STG_3".equalsIgnoreCase(matcher.group(1)))
						stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", stgTableName3);
					if("TVC_SESSIONID_STG_MAIN".equalsIgnoreCase(matcher.group(1)))
						stgQuery = stgQuery.replaceAll("#"+matcher.group(1)+"#", stgTableNameMain);
				}
				level = "Post Query";
				try{
					stgQuery = CommonUtils.replaceHashTag(stgQuery, hashArr, hashValArr);
					stmt.executeUpdate(stgQuery);
				}catch(Exception e){
					e.printStackTrace();
					exceptionCode.setOtherInfo(vObj);
					exceptionCode.setErrorCode(9999);
					exceptionCode.setErrorMsg("Warning - Post Query Execution Failed - Cause:"+e.getMessage());
					return exceptionCode;
				}
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("Validation failed at level - "+level+" - Cause SQLException:"+e.getMessage());
			exceptionCode.setOtherInfo(vObj);
			return exceptionCode;
		}catch(Exception e){
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("Validation failed at level - "+level+" - Cause Exception:"+e.getMessage());
			exceptionCode.setOtherInfo(vObj);
			return exceptionCode;
		}finally{
			if("M".equalsIgnoreCase(type)){
				exceptionCode.setOtherInfo(arrayListMain);
			}else if("R".equalsIgnoreCase(type)){
				exceptionCode.setOtherInfo(selectStrForDirectInsert.toString());
				exceptionCode.setRequest(exceptionCode.getRequest());
				exceptionCode.setResponse(returnTblName);
			}else if("D".equalsIgnoreCase(type)){
				if(exceptionCode.getErrorCode()!=Constants.ERRONEOUS_OPERATION){
					exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				}
				if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
					ExceptionCode msg=CommonUtils.getResultObject("Hash List", Constants.SUCCESSFUL_OPERATION, Constants.Verification, "");
					exceptionCode.setErrorMsg(msg.getErrorMsg());
					exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				}
			}else if("V".equalsIgnoreCase(type)){
				if(exceptionCode.getErrorCode()!=Constants.ERRONEOUS_OPERATION){
					exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				}else{
					exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				}
		    	exceptionCode.setRequest(columnsMetaData);
			}
			if(exceptionCode.getErrorCode()!=Constants.ERRONEOUS_OPERATION){
				exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			}
			try{
				if(ValidationUtil.isValid(stgTableName1))
					stmt.executeUpdate("DROP TABLE "+stgTableName1+" PURGE");
			}catch(Exception e){}
			try{
				if(ValidationUtil.isValid(stgTableName2))
					stmt.executeUpdate("DROP TABLE "+stgTableName2+" PURGE");
			}catch(Exception e){}
			try{
				if(ValidationUtil.isValid(stgTableName3))
					stmt.executeUpdate("DROP TABLE "+stgTableName3+" PURGE");
			}catch(Exception e){}
			try{
				stmt.executeUpdate("DROP TABLE "+stgTableName+" PURGE");
			}catch(Exception e){}
			try{
				if(rs!=null)
					rs.close();
				if(stmt!=null)
					stmt.close();
				if(con!=null)
					con.close();
			}catch(Exception e){
				e.printStackTrace();
			}
		}				
		return exceptionCode;
	}
	public ExceptionCode executeSql(String sql, Object[] args){
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			if(args==null)
				getJdbcTemplate().execute(sql);
			else
				getJdbcTemplate().update(sql,args);
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
		}catch(Exception e){
			if(args!=null)
				e.printStackTrace();
			exceptionCode.setErrorMsg(e.getMessage());
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
		}
		return exceptionCode;
	}	
	public String getMacroVarTag(String macroVarName, String macroVarType, String tagType){
		try{
			String sql = "SELECT DISPLAY_NAME FROM MACROVAR_TAGGING WHERE MACROVAR_NAME ='"+macroVarName+"' and MACROVAR_TYPE = '"+macroVarType+"' and TAG_TYPE= '"+tagType+"'";
			return getJdbcTemplate().queryForObject(sql, String.class);
		}catch(Exception e){
			logger.error("Num Sub Tab not maintained for 2012 - Date Format");
			e.printStackTrace();
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<NumSubTabVb> findNumSubTabsByNumTabAndNumSubTab(int pNumTab, int[] numSubTab) throws DataAccessException {
		String query = "SELECT * FROM NUM_SUB_TAB WHERE NUM_SUBTAB_STATUS = 0 AND NUM_SUB_TAB IN (";
		String params = Arrays.toString(numSubTab);
		params = params.substring(1,params.length()-1);
		query = query + params + ") AND NUM_TAB = ? ORDER BY NUM_SUB_TAB";
		Object[] lParams = new Object[1];
		lParams[0] = pNumTab;
		return getJdbcTemplate().query(query, lParams, getMapper());
	}	
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				NumSubTabVb numSubTabVb = new NumSubTabVb();
				numSubTabVb.setNumTab(rs.getInt("NUM_TAB"));
				numSubTabVb.setNumSubTab(rs.getInt("NUM_SUB_TAB"));
				numSubTabVb.setDescription(rs.getString("NUM_SUBTAB_DESCRIPTION"));
				numSubTabVb.setNumSubTabStatusNt(rs.getInt("NUM_SUBTAB_STATUS_NT"));
				numSubTabVb.setNumSubTabStatus(rs.getInt("NUM_SUBTAB_STATUS"));
				numSubTabVb.setDbStatus(rs.getInt("NUM_SUBTAB_STATUS"));
				numSubTabVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				numSubTabVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				numSubTabVb.setMaker(rs.getLong("MAKER"));
				numSubTabVb.setVerifier(rs.getLong("VERIFIER"));
				numSubTabVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				numSubTabVb.setDateCreation(rs.getString("DATE_CREATION"));
				numSubTabVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return numSubTabVb;
			}
		};
		return mapper;
	}

	public String getyearMonthForTop10Deals(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("select FORMAT(BUSINESS_DATE,'yyyyMM') BUSINESS_DATE  from Vision_Business_Day  WHERE COUNTRY +'-'+ LE_BOOK=?",
				args,String.class);
	}

	public int doScreenClickAudit(MenuVb vObject,HttpServletRequest request) throws IOException{
		VisionUsersVb visionUsersVb =  SessionContextHolder.getContext();
		VisionUsersNewVb vObjMain = new VisionUsersNewVb();
		vObjMain.setVisionId(visionUsersVb.getVisionId());
		String ipAddress = request.getRemoteAddr();
		if("0:0:0:0:0:0:0:1".equalsIgnoreCase(ipAddress)){
			ipAddress = InetAddress.getLocalHost().getHostAddress() ;
		}
		InetAddress addr = InetAddress.getByName(ipAddress);
		String hostname = addr.getHostName();
		String macAddress = getMacAddress(ipAddress);
		vObject.setMenuGroupNt(176);
		vObject.setMenuProgram(vObject.getMenuProgram().substring(0, vObject.getMenuProgram().indexOf(".")));
		
		String node = System.getenv("VISION_NODE_NAME");
		if(!ValidationUtil.isValid(node)){
			node="A1";
		}
		String query = "Insert Into VISION_USERS_SCREEN_AUDIT (VISION_ID, IP_ADDRESS, HOST_NAME, ACCESS_DATE, "+
			"MENU_GROUP_NT, MENU_GROUP, MENU_NAME, MENU_PROGRAM,MAC_ADDRESS, NODE_NAME) "+
			"Values (?, ?, ?, getDate(), ?, ?, ?, ?, ?, ?)";
		Object[] args = {visionUsersVb.getVisionId() ,ipAddress, hostname, vObject.getMenuGroupNt(), vObject.getMenuGroup(),vObject.getMenuName(), 
			vObject.getMenuProgram(),macAddress, node};  
		return getJdbcTemplate().update(query,args);
	}
	public static String getMacAddress(String ip) throws IOException {
        String address = null;
        String str = "";
        String macAddress = "";
        try {
        	 String cmd = "arp -a " + ip;
        	    Scanner s = new Scanner(Runtime.getRuntime().exec(cmd).getInputStream());
        	    Pattern pattern = Pattern.compile("(([0-9A-Fa-f]{2}[-:]){5}[0-9A-Fa-f]{2})|(([0-9A-Fa-f]{4}\\.){2}[0-9A-Fa-f]{4})");
        	    try {
        	        while (s.hasNext()) {
        	            str = s.next();
        	            Matcher matcher = pattern.matcher(str);
        	            if (matcher.matches()){
        	                break;
        	            }
        	            else{
        	                str = null;
        	            }
        	        }
        	    }
        	    finally {
        	        s.close();
        	    }
        	    if(!ValidationUtil.isValid(str)){
        	    	return ip;
        	    }
        	    return (str != null) ? str.toUpperCase(): null;
        	
        } catch (SocketException ex) {
            ex.printStackTrace();
            return ip;
        }
    }
	public int getUploadCount(){
		  String sql = "Select count(1) from Vision_Upload where Upload_Status = 1 AND FILE_NAME LIKE '%XLSX' " ;
		  int i = getJdbcTemplate().queryForInt(sql);
		  return i;
	}
}