package com.vision.wb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.web.context.WebApplicationContext;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.DashboardDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.PDFExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.RsChartsVb;
import com.vision.vb.RsDashboardVb;

public class DashboardWb  extends ReportWriterWb{
	public static Logger logger = Logger.getLogger(DashboardWb.class);
	private DashboardDao dashboardDao;
	
	public ExceptionCode getReportData(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts, String type){
		ExceptionCode exceptionCode = null;
		try{
			logger.info("STARTED 1 the extraction for Dashboard");
			List<ReportsWriterVb> subreports = getDashboardDao().getSubReportsForReport(reportsWriterVb);
			if(subreports == null || subreports.isEmpty()){
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorMsg("Invalid report configuration for Report Id:"+reportsWriterVb.getReportId());
				exceptionCode.setOtherInfo(reportsWriterVb);
				exceptionCode.setErrorCode(2);
				return exceptionCode;
			}
			//Change Request based on Inna Input.
			reportsWriterVb.setSessionId("SC"+SessionContextHolder.getContext().getVisionId());
			List<DataFetcher> threads = new ArrayList<DataFetcher>(subreports.size());
			//Get each sub report data in different threads.
			for(ReportsWriterVb subreportvb:subreports){
				DataFetcher fetcher = new DataFetcher(reportsWriterVb, subreportvb,prompts);
				fetcher.setDaemon(true);
				fetcher.start();
				threads.add(fetcher);
			}
			//childReports = new ArrayList<ReportsWriterVb>(subreports.size());
			for(DataFetcher df:threads){
				int count = 0;
				while(!df.dataFetched){
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					count++;
					if(count > 150){
						count = 0;
						logger.info("Data fetch in progress for the report :"+ df.toString());
						continue;
					}
				}
				if(df.errorOccured){
					if(df.exceptionCode != null){
						exceptionCode = df.exceptionCode;
						exceptionCode.setOtherInfo(reportsWriterVb);
						return exceptionCode;
					}
					exceptionCode = new ExceptionCode();
					exceptionCode.setErrorMsg(df.errorMsg);
					exceptionCode.setErrorCode(2);
					reportsWriterVb.setChildren(subreports);
					return exceptionCode;
				}/*else{
					childReports.add(df.reportsWriterVb);
				}*/
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			for(ReportsWriterVb subreportvb:subreports){
				if(subreportvb.isDrillFlag() == true){
					List<ReportsWriterVb> drillDownList = getReportWriterDao().getReportSuiteDataByDDReportId(subreportvb.getDrillDownId());
					if(drillDownList != null){
						subreportvb.setDrilDownList(drillDownList);
					}
				}
			}
			//reportsWriterVb.setChildren(childReports);
			reportsWriterVb.setChildren(subreports);
			exceptionCode.setOtherInfo(reportsWriterVb);
			// Insert Report Audit Trail Data  
			getReportWriterDao().InsetAuditTrialData(reportsWriterVb, prompts,type);	
			logger.info("Ended the extraction for Dashboard");
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ReportsWriterVb drillDownReport(String drillDownId){
		ReportsWriterVb vObjVb = new ReportsWriterVb();
			List<ReportsWriterVb> list = getReportWriterDao().getReportSuiteDataByDDReportId(drillDownId);
			if(list != null)
				vObjVb = list.get(0);
		return vObjVb;
	}
	public ExceptionCode exportDashboardToPdf(List<String> imageData, ReportsWriterVb reportWriterVb, List<PromptIdsVb> prompts){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			String imageFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getScreenDao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4DashboardMultiple(imageData, reportWriterVb, prompts, imageFolderUrl);
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	public ExceptionCode exportToPdf(String imageData, ReportsWriterVb reportWriterVb, List<PromptIdsVb> prompts){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			String imageFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getScreenDao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4Dashboard(imageData, reportWriterVb, prompts, imageFolderUrl);
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	public ExceptionCode exportToPdfSingleWidget(String imageData, ReportsWriterVb reportWriterVb, List<PromptIdsVb> prompts){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			String imageFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getScreenDao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4SingleWidget(imageData, reportWriterVb, prompts, imageFolderUrl);
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	public DashboardDao getDashboardDao() {
		return dashboardDao;
	}

	public void setDashboardDao(DashboardDao dashboardDao) {
		this.dashboardDao = dashboardDao;
	}
	class DataFetcher extends Thread {
		boolean dataFetched = false;
		boolean errorOccured = false;
		PromptTreeVb  promptTree = null;
		ReportsWriterVb reportsWriterVb = null;
		List<PromptIdsVb> prompts = null;
		List<ReportStgVb> reportsStg = null;
		List<ColumnHeadersVb> columnHeaders = null;
		List<RsChartsVb> chartTypesList = null;
		String errorMsg = "";
		ExceptionCode exceptionCode;
		ReportsWriterVb parentReportsWriterVb;
		String reportsStgTemp = "";
		public DataFetcher(ReportsWriterVb parentReportsWriterVb, ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts){
			this.parentReportsWriterVb = parentReportsWriterVb;
			this.reportsWriterVb = reportsWriterVb;
			this.prompts = prompts;
		}
		@Override
		public String toString(){
			StringBuilder sb = new StringBuilder();
			if(reportsWriterVb == null){
				sb.append("reportsWriterVb: null");
			}else{
				sb.append("reportsWriterVb: ").append(reportsWriterVb.getReportId());
			}
			sb.append(" , dataFetched: ").append(dataFetched).append(" , errorOccured :").append(errorOccured);
			return sb.toString();
		}
		public void run() {
			try{
				//reportsWriterVb.setSessionId(String.valueOf(System.currentTimeMillis()));
				//Changing based on Inna Request as Backend will not be able to handle if 2 users runs the same report.
				//reportsWriterVb.setSessionId(reportsWriterVb.getReportId());
				reportsWriterVb.setSessionId(parentReportsWriterVb.getSessionId() +"_"+reportsWriterVb.getReportId()+"_"+String.valueOf(System.currentTimeMillis()));
				RsDashboardVb dashboards = getDashboardDao().getDashboard(parentReportsWriterVb, reportsWriterVb);
				reportsWriterVb.setParameter1(parentReportsWriterVb.getParameter1());
				reportsWriterVb.setParameter2(parentReportsWriterVb.getParameter2());
				reportsWriterVb.setParameter3(parentReportsWriterVb.getParameter3());
				reportsWriterVb.setParameter4(parentReportsWriterVb.getParameter4());
				reportsWriterVb.setParameter5(parentReportsWriterVb.getParameter5());
				reportsWriterVb.setScalingFactor(parentReportsWriterVb.getScalingFactor());

				reportsWriterVb.setDashboards(dashboards);
//				reportsWriterVb.setReportType("L");           // testing purpose 
				logger.info(" Procedure START :: "+ reportsWriterVb.getReportId());
				logger.info(" Session Id : "+reportsWriterVb.getSessionId());
				if("L".equalsIgnoreCase(reportsWriterVb.getReportType())){    // List Reports 
					promptTree = getReportWriterDao().callProcToPopulateListReportData(reportsWriterVb, prompts);
					if(promptTree == null || "1".equalsIgnoreCase(promptTree.getStatus())){
						exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
						exceptionCode.setOtherInfo(reportsWriterVb);
					}
					logger.info(" Procedure End : "+ reportsWriterVb.getReportId());
					if(ValidationUtil.isValid(reportsWriterVb.getDrillDownId())){
						List<ReportsWriterVb> list = getReportWriterDao().getReportSuiteDataByDDReportId(reportsWriterVb.getDrillDownId());
						if(list.size()>0){
							reportsWriterVb.setDrilDownList(list);
							reportsWriterVb.setDrillFlag(true);
						}else{
							reportsWriterVb.setDrillFlag(false); 
						}
					}else{
						reportsWriterVb.setDrillFlag(false); 
					}
					columnHeaders = getReportWriterDao().getColumnHeaders(promptTree);
					List<String> coloumNames = new ArrayList<String>(columnHeaders.size());
					List<Integer> coloumNumbers = new ArrayList<Integer>(columnHeaders.size());
					for(ColumnHeadersVb colH:columnHeaders){
						if(colH.getColSpanNum() == 0){
							if(ValidationUtil.isValid(colH.getDbColumnName())){
								coloumNumbers.add(colH.getLabelColNum());
							}else{
								coloumNumbers.add(colH.getLabelColNum());
							}
						}
					}
					Collections.sort(coloumNumbers);
					for(int colNumber:coloumNumbers){
						for(ColumnHeadersVb colH:columnHeaders){
							if(colNumber == colH.getLabelColNum()){
								if(ValidationUtil.isValid(colH.getDbColumnName())){
									if(colH.getColSpanNum() == 0)
										coloumNames.add(colH.getDbColumnName());
								}else{
									if(colH.getColSpanNum() == 0)
										coloumNames.add(colH.getCaption());
								}
							}
						}
					}
					boolean isNewHeaderMethod = findRowAndColumnSpan(columnHeaders);
					reportsWriterVb.setNewHeaderMethod(isNewHeaderMethod);
					
					int maxOfRowLevels = getReportWriterDao().getMaxOfRowsInHeader(promptTree);
					int maxOfColumnCount = getReportWriterDao().getMaxOfColumCountInHeader(promptTree);
					int captoinColumnCount = getReportWriterDao().getCaptionColumnCount(reportsWriterVb);
					reportsWriterVb.setLabelRowCount(maxOfRowLevels);
					reportsWriterVb.setLabelColCount(maxOfColumnCount);
					reportsWriterVb.setCaptionLabelColCount(captoinColumnCount);
					reportsStgTemp = getReportWriterDao().getListReportDataAsXMLString(promptTree, coloumNames);
					reportsWriterVb.setReportsStgXML(reportsStgTemp);
					reportsWriterVb.setSessionId(promptTree.getSessionId());
					reportsWriterVb.setTotalRows(promptTree.getTotalRows());
					reportsWriterVb.setErrorStatus("0");
					int retVal = getReportWriterDao().InsetAuditTrialDataForReports(reportsWriterVb, prompts);
					if(retVal!=Constants.SUCCESSFUL_OPERATION){
						logger.error("Error  inserting into rs_Schedule Audit");
					}
					logger.info("List Report Response at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
					reportsWriterVb.setReportType("L");
					reportsWriterVb.setColumnHeaders(columnHeaders);
//					reportsWriterVb.setReportsData(reportsStg);
					
				}else if("D".equalsIgnoreCase(reportsWriterVb.getReportType())){
					reportsWriterVb = getDashboarData(reportsWriterVb, prompts, "reportsuite");
				}else{ // Regular Reports 
					promptTree = getReportWriterDao().callProcToPopulateReportData(reportsWriterVb, prompts);
					if(ValidationUtil.isValid(reportsWriterVb.getDrillDownId())){
						List<ReportsWriterVb> list = getReportWriterDao().getReportSuiteDataByDDReportId(reportsWriterVb.getDrillDownId());
						if(list.size()>0){
							reportsWriterVb.setDrilDownList(list);
							reportsWriterVb.setDrillFlag(true);
						}else{
							reportsWriterVb.setDrillFlag(false); 
						}
					}else{
						reportsWriterVb.setDrillFlag(false); 
					}
					logger.info(" Procedure End : "+ reportsWriterVb.getReportId());
					if(promptTree == null || !"0".equalsIgnoreCase(promptTree.getStatus())){
						columnHeaders = Collections.emptyList();
						reportsStg = Collections.emptyList();
						reportsWriterVb.setErrorStatus(promptTree.getStatus());
						reportsWriterVb.setErrorMessage(promptTree.getErrorMessage());
					}else{
						columnHeaders = getReportWriterDao().getColumnHeaders(promptTree);
						boolean isNewHeaderMethod = findRowAndColumnSpan(columnHeaders);
						reportsWriterVb.setNewHeaderMethod(isNewHeaderMethod);
						if(isNewHeaderMethod){
							int maxOfRowLevels = getReportWriterDao().getMaxOfRowsInHeader(promptTree);
							int maxOfColumnCount = getReportWriterDao().getMaxOfColumCountInHeader(promptTree);
							reportsWriterVb.setLabelRowCount(maxOfRowLevels);
							reportsWriterVb.setLabelColCount(maxOfColumnCount);
							int captoinColumnCount = getReportWriterDao().getCaptionColumnCount(reportsWriterVb);
							reportsWriterVb.setCaptionLabelColCount(captoinColumnCount);
						}
						reportsStg = getReportWriterDao().getReportsStgData(promptTree);
						reportsWriterVb.setErrorStatus("0");
					}
					reportsWriterVb.setColumnHeaders(columnHeaders);
					reportsWriterVb.setReportsData(reportsStg);
				} 
				dataFetched = true;
				getReportWriterDao().callProcToCleanUpTables(reportsWriterVb);
			}catch(RuntimeCustomException rex){
				dataFetched = true;
				errorOccured = true;
				exceptionCode = rex.getCode();
				System.out.println(rex.getMessage() +" Report Id"+ reportsWriterVb.getReportId());
				logger.error(rex.getMessage() +" Report Id"+ reportsWriterVb.getReportId(), rex);
			}catch(Exception e){
				dataFetched = true;
				errorOccured = true;
				errorMsg = e.getMessage();
				System.out.println(e.getMessage() +" Report Id"+ reportsWriterVb.getReportId());
				logger.error(e.getMessage() +" Report Id"+ reportsWriterVb.getReportId(), e);
			}
		}
	}
	public ReportsWriterVb getDashboarData(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts, String type){
		ExceptionCode exceptionCode = null;
		try{
			logger.info("STARTED the extraction for Sub Dashboard");
			List<ReportsWriterVb> subreports = getDashboardDao().getSubReportsForReport(reportsWriterVb);
			if(subreports == null || subreports.isEmpty()){
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorMsg("Invalid report configuration for Report Id:"+reportsWriterVb.getReportId());
				exceptionCode.setOtherInfo(reportsWriterVb);
				exceptionCode.setErrorCode(2);
				return reportsWriterVb;
			}
			//Change Request based on Inna Input.
			reportsWriterVb.setSessionId("SC"+SessionContextHolder.getContext().getVisionId());
			List<DataFetcher> threads = new ArrayList<DataFetcher>(subreports.size());
			//Get each sub report data in different threads.
			for(ReportsWriterVb subreportvb:subreports){
				DataFetcher fetcher = new DataFetcher(reportsWriterVb, subreportvb,prompts);
				fetcher.setDaemon(true);
				fetcher.start();
				threads.add(fetcher);
			}
			//childReports = new ArrayList<ReportsWriterVb>(subreports.size());
			for(DataFetcher df:threads){
				int count = 0;
				while(!df.dataFetched){
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					count++;
					if(count > 150){
						count = 0;
						logger.info("Data fetch in progress for the report :"+ df.toString());
						continue;
					}
				}
				if(df.errorOccured){
					if(df.exceptionCode != null){
						exceptionCode = df.exceptionCode;
						exceptionCode.setOtherInfo(reportsWriterVb);
						return reportsWriterVb;
					}
					exceptionCode = new ExceptionCode();
					exceptionCode.setErrorMsg(df.errorMsg);
					exceptionCode.setErrorCode(2);
					reportsWriterVb.setChildren(subreports);
					return reportsWriterVb;
				}/*else{
					childReports.add(df.reportsWriterVb);
				}*/
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			for(ReportsWriterVb subreportvb:subreports){
				if(subreportvb.isDrillFlag() == true){
					List<ReportsWriterVb> drillDownList = getReportWriterDao().getReportSuiteDataByDDReportId(subreportvb.getDrillDownId());
					if(drillDownList != null){
						subreportvb.setDrilDownList(drillDownList);
					}
				}
			}
			//reportsWriterVb.setChildren(childReports);
			reportsWriterVb.setChildren(subreports);
			// Insert Report Audit Trail Data  
			getReportWriterDao().InsetAuditTrialData(reportsWriterVb, prompts,type);	
			logger.info("Ended the extraction for Sub Dashboard");
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return reportsWriterVb;
		}
		return reportsWriterVb;
	}
	
}