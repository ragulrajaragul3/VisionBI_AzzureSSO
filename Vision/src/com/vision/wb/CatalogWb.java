package com.vision.wb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.CatalogDao;
import com.vision.dao.CatalogScheduleReportDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.CreateCsv;
import com.vision.util.ExcelExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.CatalogVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RCColumnsVb;
import com.vision.vb.RCReleationsVb;
import com.vision.vb.RCReportFieldsVb;
import com.vision.vb.RCReportVb;
import com.vision.vb.RCTreeVb;
import com.vision.vb.ScheduleReportVb;


public class CatalogWb extends AbstractWorkerBean<CatalogVb>{

	private CatalogDao catalogDao;
	private CatalogScheduleReportDao catalogScheduleReportDao;
	@Override
	protected AbstractDao<CatalogVb> getScreenDao() {
		return catalogDao;
	}

	@Override
	protected void setAtNtValues(CatalogVb object) {
	}

	@Override
	protected void setVerifReqDeleteType(CatalogVb object) {
	}

	public CatalogDao getCatalogDao() {
		return catalogDao;
	}

	public void setCatalogDao(CatalogDao catalogDao) {
		this.catalogDao = catalogDao;
	}
	
	
	@SuppressWarnings("unchecked")
	public ArrayList getPageLoadValues(){
		try{
			ArrayList lResult = new ArrayList(1);
			List<CatalogVb> catalogs =null;
			catalogs = getCatalogDao().getCatalogAccess();
			if(catalogs != null && !catalogs.isEmpty()){
			}else{
				catalogs = getCatalogDao().getAvailableCatalogs();
			}
			if(catalogs != null && !catalogs.isEmpty()){
				Map<String,List<RCReportVb>> reports = getCatalogDao().getAllReportsForUser();
				if(reports != null && !reports.isEmpty()){
					for(CatalogVb catlCatalogVb: catalogs){
						catlCatalogVb.setReports(reports.get(catlCatalogVb.getCatalogueId()));
						Map<String,List<RCReportFieldsVb>> fields = getCatalogDao().getReportFields(catlCatalogVb);
						if(fields != null && !fields.isEmpty()){
							for(RCReportVb tree:catlCatalogVb.getReports()){
								tree.setReportFields(fields.get(tree.getReportId()));
							}
						}
					}
				}
			}
			lResult.add(catalogs);
			return lResult;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode deleteReport(RCReportVb rcReportVb){
		ExceptionCode exceptionCode = null;
		try{
			if(rcReportVb == null){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.ERRONEOUS_OPERATION, "Delete", "");
				exceptionCode.setOtherInfo(rcReportVb);
				return exceptionCode;
			}
			exceptionCode = getCatalogDao().deleteReport(rcReportVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}catch(Exception rex){
			logger.error("Delete Exception " + rex.getMessage());
			exceptionCode = new ExceptionCode();
			exceptionCode.setErrorMsg(rex.getMessage());
			exceptionCode.setErrorCode(0);
			return exceptionCode;
		}
	}
	public ExceptionCode getCatalogReportData(RCReportVb rcReportVb, List<PromptIdsVb> prompts,String action,String[] colTypebasket){
		ExceptionCode exceptionCode = null;
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());
			rcReportVb.setSessionId(sessionId);
			long userId = SessionContextHolder.getContext().getVisionId();
			if(!ValidationUtil.isValid(rcReportVb.getReportName())){
				rcReportVb.setReportName(getCatalogDao().getMaxOfReportNamePerUser(rcReportVb.getCatalogueId(),0));
			}
			//PromptTreeVb promptTreeNew = getCatalogDao().callProcToReplaceCatalogQueryValues(rcReportVb.getReportName(), rcReportVb.getCatalogueId(), userId, rcReportVb.getQueryString());
			//rcReportVb.setReplaceQueryString(promptTreeNew.getTableName());
			rcReportVb.setReplaceQueryString(rcReportVb.getQueryString());
			PromptTreeVb promptTree = getCatalogDao().createTempTableWithQuery(rcReportVb, true);
			List<Object> result = getCatalogDao().getReportDataAsXMLString(promptTree, rcReportVb.getReportFields(),colTypebasket);
			if(!"add".equalsIgnoreCase(action)){
				if(promptTree.getTotalRows() == 0 ){
					exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
					exceptionCode.setOtherInfo(rcReportVb);
					return exceptionCode;
				}
			}
			rcReportVb.setTotalRows(promptTree.getTotalRows());
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			if(promptTree.getTotalRows() != 0 && !"add".equalsIgnoreCase(action)){
				exceptionCode.setRequest(result.get(0));
				exceptionCode.setResponse(result.get(1));
			}
			exceptionCode.setOtherInfo(rcReportVb);
			if(action=="execute"){
			/*int retVal = getCatalogDao().InsetAuditTrialDataForCatalog(rcReportVb);
			if(retVal!=Constants.SUCCESSFUL_OPERATION){
				logger.error("Error  inserting into rs_Schedule Audit");
			 }*/
			}
			try{
				getCatalogDao().callProcToCleanUpTables(rcReportVb);
			}catch(Exception e){
				//Do Nothing
			}
			
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(rcReportVb);
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ExceptionCode shareReport(RCReportVb reportVb, List<String> visionIds){
		ExceptionCode exceptionCode = null;
		try{
			if(reportVb == null){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.ERRONEOUS_OPERATION, "Share Report", "");
				return exceptionCode;
			}
			exceptionCode = getCatalogDao().shareReport(reportVb, visionIds); 
			if(exceptionCode != null && exceptionCode.getErrorCode() == 1){
				return exceptionCode;
			}else{
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.ERRONEOUS_OPERATION, "Share Report", "");
			}
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}catch(Exception rex){
			logger.error("Insert Exception " + rex.getMessage());
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.ERRONEOUS_OPERATION, "Share Report", "");
		}
		return exceptionCode;
	}
	public ExceptionCode getReportsForCatalog(CatalogVb catalogVb){
		ExceptionCode exceptionCode = null;
		try{
			List<RCReportVb> result = getCatalogDao().getavailableActiveReportsForUser(catalogVb);
			if(result == null || result.isEmpty() ){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				exceptionCode.setOtherInfo(catalogVb);
				return exceptionCode;
			}
			Map<String,List<RCReportFieldsVb>> fields = getCatalogDao().getReportFields(catalogVb);
			if(fields != null && !fields.isEmpty()){
				for(RCReportVb tree:result){
					tree.setReportFields(fields.get(tree.getReportId()));
				}
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(catalogVb);
			exceptionCode.setResponse(result);
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(catalogVb);
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ExceptionCode getCatalogForEdit(CatalogVb catalogVb){
		ExceptionCode exceptionCode = null;
		try{
			List<RCTreeVb> tables = getCatalogDao().getAvailableActiveCatalogTables(catalogVb);
			if(tables == null || tables.size() == 0 ){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(),
						Constants.WE_HAVE_ERROR_DESCRIPTION, "Query", "Invalid Catalog Configuration for Catalog Id["+catalogVb.getCatalogueId()+"]");
				return exceptionCode;
			}
			Map<String,List<RCColumnsVb>> tableColumns =  getCatalogDao().getAvailableActiveCatalogTablesColumns(catalogVb);
			if(tableColumns != null && !tableColumns.isEmpty()){
				for(RCTreeVb tree:tables){
					tree.setChildren(tableColumns.get(tree.getTableId()));
				}
			}
			List<RCReleationsVb> relations = getCatalogDao().getTableReleations(catalogVb);
		
			//relations = createPraentChildRelations(relations, tables);
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(catalogVb);
			exceptionCode.setResponse(tables);
			exceptionCode.setRequest(relations);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(catalogVb);
			return exceptionCode;
		}
	}
	public List<List<NumSubTabVb>> getCatalogDisplayPageLoadValues(){
		List<NumSubTabVb> collTemp = null;
		try{
			ArrayList<List<NumSubTabVb>> lResult = new ArrayList<List<NumSubTabVb>>(2);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(41);
			lResult.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(40);
			lResult.add(collTemp);
			return lResult;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	public ExceptionCode saveReport(RCReportVb rcReportVb){
		ExceptionCode exceptionCode = null;
		try{
			if(rcReportVb == null){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.ERRONEOUS_OPERATION, "Save", "");
				exceptionCode.setOtherInfo(rcReportVb);
				return exceptionCode;
			}
			String sessionId = String.valueOf(System.currentTimeMillis());
			rcReportVb.setSessionId(sessionId);
			PromptTreeVb promptTree = getCatalogDao().createTempTableWithQuery(rcReportVb, true);
			/*List<Object> result = getCatalogDao().getReportDataAsXMLString(promptTree, rcReportVb.getReportFields());
			if(promptTree.getTotalRows() == 0 ){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				exceptionCode.setOtherInfo(rcReportVb);
				return exceptionCode;
			}*/
			exceptionCode = getCatalogDao().saveOrUpdate(rcReportVb);
			exceptionCode.setOtherInfo(rcReportVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(rcReportVb);
			return exceptionCode;
		}
	}
	public ExceptionCode exportListDataToCSV(List<ColumnHeadersVb> columnHeaders, RCReportVb rcReportVb){
		String csvSeparator = ",";
		String lineSeparator = "\n";
		PrintWriter out = null;
		FileWriter fw = null;
		long min = 0;
		long max = 5000;
		CreateCsv csv = new CreateCsv();
		try{
			if(!ValidationUtil.isValid(rcReportVb.getReportName())){
				rcReportVb.setReportName("Vision_Catalog_Report");
			}
			String sessionId = String.valueOf(System.currentTimeMillis());
			rcReportVb.setSessionId(sessionId);
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			fw = new FileWriter(filePath+ValidationUtil.encode(rcReportVb.getReportName())+".csv");
			out = new PrintWriter(fw);

			PromptTreeVb promptTree = getCatalogDao().createTempTableWithQuery(rcReportVb, true);
			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				out.print(columnHeadersVb.getCaption().replaceAll("_", " "));
				out.print(csvSeparator);
				colTyps.add(columnHeadersVb.getColType());
			}
			out.print(lineSeparator);
			//Add data now.
			//Fetch every 5000 records and write to file.
			String xmlData = getCatalogDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			do{
				csv.writeDataToCSV(xmlData, out, csvSeparator, lineSeparator, colTyps );
				min = max;
				max += 5000;
				xmlData = getCatalogDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(xmlData));
			out.flush();
			out.close();
			fw.close();
			try{
				getCatalogDao().callProcToCleanUpTables(rcReportVb);
			}catch(Exception e){
				//Do Nothing
			}
			return CommonUtils.getResultObject("", 1, "", "");
		}catch(Exception e){
			throw new RuntimeCustomException(e.getMessage());
		}
	}
	public ExceptionCode listExportToXls(String imageData, List<ColumnHeadersVb> columnHeaders, RCReportVb rcReportVb){
		String sessionId = String.valueOf(System.currentTimeMillis());
		rcReportVb.setSessionId(sessionId);
		FileOutputStream fileOS = null;
		XSSFWorkbook workbook = null;
		SXSSFWorkbook workBook = null;
		File lFile =  null;
		try{
			PromptTreeVb promptTree = getCatalogDao().createTempTableWithQuery(rcReportVb, true);
			Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
				ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt); 
				colTyps.add(columnHeadersVb.getColType());
				columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			lFile = new File(filePath+ValidationUtil.encode(rcReportVb.getReportName())+".xlsx");
			ExcelExportUtil.createTemplateFile(lFile);
			long min = 0;
			long max = ExcelExportUtil.MAX_FETCH_RECORDS;
			int rowNum = 0;
			boolean createHeadersAndFooters = true;
			logger.info("TSTEXPORTFILE :"+filePath+ValidationUtil.encode(rcReportVb.getReportName())+".xlsx");
			System.out.println("TSTEXPORTFILE :"+filePath+ValidationUtil.encode(rcReportVb.getReportName())+".xlsx");

			logger.info("Excel Export Catalog Start :"+rcReportVb.getReportName());
			System.out.println("Excel Export Catalog Start :"+rcReportVb.getReportName());

			String xmlData =  getCatalogDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			OPCPackage pkg = OPCPackage.open(new FileInputStream(lFile.getAbsolutePath()));
			 workbook = new XSSFWorkbook(pkg);
			 workBook = new SXSSFWorkbook(workbook);
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workBook);
			SXSSFSheet sheet = (SXSSFSheet)workBook.getSheetAt(workBook.getActiveSheetIndex());
			do{
				if((max % SpreadsheetVersion.EXCEL2007.getMaxRows())==0){
					rowNum = 6;
					sheet = (SXSSFSheet)workBook.createSheet();
					createHeadersAndFooters = true;
				}
				int headerCnt  = colTyps.size();
				//Add headers
				if(createHeadersAndFooters){
					ExcelExportUtil.writeHeadersForListData(sheet, columnHeaders, styls, rowNum, columnWidths);
					++rowNum;
				}
				rowNum = ExcelExportUtil.writeListData(sheet, colTyps, styls, xmlData, rowNum, columnWidths);
//				
//				if(createHeadersAndFooters){
//					ExcelExportUtil.addImageAndAutoSizeColsForListData(workBook, sheet,imageData,headerCnt,rowNum, columnWidths);
//				}
				createHeadersAndFooters = false;
				min = max;
				max += ExcelExportUtil.MAX_FETCH_RECORDS;
				xmlData =  getCatalogDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(xmlData));
			int noOfSheets = workBook.getNumberOfSheets();
			for(int a =0 ;a < noOfSheets;a++) {
				sheet = (SXSSFSheet) workBook.getSheetAt(a);
				int loopCount = 0;
				for(loopCount=0; loopCount<colTyps.size();loopCount++){
					sheet.setColumnWidth(loopCount, columnWidths.get(loopCount));
				}
			}
			fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			logger.info("Excel Export Catalog End :"+rcReportVb.getReportName());
			System.out.println("Excel Export Catalog End :"+rcReportVb.getReportName());
		}catch (Exception e) {
			if(fileOS != null){
				try{fileOS.close();}catch(Exception ex){}
			}
			if(ValidationUtil.isValid(lFile) &&  lFile.exists()){
				lFile.delete();
			}
			throw new RuntimeCustomException(e.getMessage());
		}finally{
			workBook.dispose();
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	
	public ExceptionCode getCatalogScheduleListResults(ScheduleReportVb vObject){
		int intStatus = 0;
		List<ScheduleReportVb> collTemp = getCatalogScheduleReportDao().getCatalogScheduleListQueryResults(vObject,intStatus);
		if(collTemp !=null && collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
//			doSetDesctiptionsAfterQuery(collTemp.get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			collTemp.get(0).setVerifier(vObject.getVerifier());
			exceptionCode.setOtherInfo(collTemp.get(0));
			return exceptionCode;
		}
	}
	public ExceptionCode getCatalogMagListResults(MagnifierResultVb vObject){
		int intStatus = 0;
		List<MagnifierResultVb> collTemp = getCatalogDao().getCatalogMagListQueryResults(vObject,intStatus);
		if(collTemp !=null && collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
//			doSetDesctiptionsAfterQuery(collTemp.get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			collTemp.get(0).setVerifier(vObject.getVerifier());
			exceptionCode.setOtherInfo(collTemp);
			return exceptionCode;
		}
	}
	
		public CatalogScheduleReportDao getCatalogScheduleReportDao() {
		return catalogScheduleReportDao;
	}

	public void setCatalogScheduleReportDao(CatalogScheduleReportDao catalogScheduleReportDao) {
		this.catalogScheduleReportDao = catalogScheduleReportDao;
	}
}