package com.vision.wb;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.web.context.WebApplicationContext;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AlcoReportDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.ExcelExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RCReportFieldsVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class AlcoReportWb extends AbstractWorkerBean<CommonVb>  implements ApplicationContextAware{
	private AlcoReportDao alcoReportDao;
	public ApplicationContext applicationContext;	
	public ArrayList getPageLoadValues(){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List collTemp = null;
		try{
			collTemp = getAlcoReportDao().getLeBookData();
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getYearMonth();
			arrListLocal.add(collTemp);
			/*List<DataFetcher> threads = new ArrayList<DataFetcher>(3);
			//Get each sub report data in different threads.
			logger.info(" ALOC Dashboard Start at "+(new Date()).toString());
			for(int loopCount=1;loopCount<= 2; loopCount++){
				ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
				reportsWriterVb.setMakerName("KE-01");
				reportsWriterVb.setVerifierName("201910");
				DataFetcher fetcher = new DataFetcher(String.valueOf(loopCount), reportsWriterVb, reportsWriterVb.getMakerName(), reportsWriterVb.getVerifierName());
				fetcher.setDaemon(true);
				fetcher.start();
				threads.add(fetcher);
			}
			//childReports = new ArrayList<ReportsWriterVb>(subreports.size());
			for(DataFetcher df:threads){
				while(!df.dataFetched){
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				arrListLocal.addAll(df.arrListLocal);
			}
			logger.info(" ALOC Dashboard End at "+(new Date()).toString());*/
//			arrListLocal.add(reportsDataList);
			/*collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "1");
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "2");
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "3");
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "4");
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "5");
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "6");
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "7");
			arrListLocal.add(collTemp);
			collTemp = getAlcoReportDao().getReportsStgData("TEMP_1", "8");
			arrListLocal.add(collTemp);*/
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getReportsData1(ReportsWriterVb  reportsWriterVb){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		logger.info(" ALOC Dashboard Start at "+(new Date()).toString());
		int intCurrentUserId = SessionContextHolder.getContext().getVisionId();
		for(int loopCount=1;loopCount<= 23; loopCount++){
			boolean isMultipleReports = false;
			int subreportCOunt = 1;
			if(loopCount == 1 || loopCount == 3 || loopCount == 13 || loopCount == 14 
					|| loopCount == 15 || loopCount == 16 || loopCount == 17
					|| loopCount == 20 || loopCount == 21){
				isMultipleReports = true;
				if(loopCount == 1)
					subreportCOunt = 5;
				else if(loopCount == 13 || loopCount == 14 || loopCount == 15 || loopCount == 17)
					subreportCOunt = 4;
				else if(loopCount == 16)
					subreportCOunt = 7;
				else if(loopCount == 20)
					subreportCOunt = 3;
				else if(loopCount == 21 || loopCount == 3 )
					subreportCOunt = 2;
			}
			if(isMultipleReports){
				ArrayList<Object> subArrList = new ArrayList<Object>();
				for(int subLoopCount=1;subLoopCount<= subreportCOunt; subLoopCount++){
					PromptTreeVb vObj = new PromptTreeVb();
					String reportId = "AL00"+loopCount+"_"+subLoopCount;
					if(loopCount>9){
						reportId = "AL0"+loopCount+"_"+subLoopCount;
					}
					String sessionId = reportId; //"AL001_"+loopCount;
					String reportProcedure = "PR_RS_"+reportId;
					reportsWriterVb.setProcedure1(reportProcedure);
					reportsWriterVb.setSessionId(intCurrentUserId+"_"+reportId);
					reportsWriterVb.setReportId(reportId);	
					logger.info(" Procedure "+reportProcedure+""+" Start at "+(new Date()).toString());
					ArrayList<Object> arrListHeaderAndData = new ArrayList<Object>(0);
					System.out.println("SessionId : "+sessionId+" Reprot Id : "+reportsWriterVb.getReportId()+" getProcedure : "+reportsWriterVb.getProcedure1());
					vObj = getAlcoReportDao().callProcToPopulateReportData(reportsWriterVb, reportsWriterVb.getMakerName(), reportsWriterVb.getVerifierName());
 					if(!"-1".equalsIgnoreCase(vObj.getStatus())){
						List<ColumnHeadersVb> columnHeadersList = getAlcoReportDao().getColumnHeaders(vObj);
						int maxOfColumnCount = getAlcoReportDao().getMaxOfColumCountInHeader(vObj);
						arrListHeaderAndData.add(columnHeadersList);
						List<ReportStgVb> reportsStgData =  getAlcoReportDao().getReportsStgData(vObj);
						arrListHeaderAndData.add(reportsStgData);
						arrListHeaderAndData.add(maxOfColumnCount);
						System.out.println("columnHeadersList:"+columnHeadersList.size());
						System.out.println("reportsStgData:"+reportsStgData.size());
						getAlcoReportDao().callProcToCleanUpTables(reportsWriterVb);
				    }else{
	//					List<ColumnHeadersVb> columnHeadersList = getAlcoReportDao().getColumnHeaders(vObj);
						arrListHeaderAndData.add(new ArrayList<ColumnHeadersVb>());
						arrListHeaderAndData.add(new ArrayList<ReportStgVb>());
				    }
					logger.info(" Procedure "+reportProcedure+" End at "+(new Date()).toString());
					subArrList.add(arrListHeaderAndData);
				}
				arrListLocal.add(subArrList);
			}else{
				PromptTreeVb vObj = new PromptTreeVb();
				String reportId = "AL00"+loopCount;
				if(loopCount>9){
					reportId = "AL0"+loopCount;
				}
				String sessionId = reportId; //"AL001_"+loopCount;
				String reportProcedure = "PR_RS_"+reportId;
				reportsWriterVb.setProcedure1(reportProcedure);
				reportsWriterVb.setSessionId(intCurrentUserId+"_"+reportId);
				reportsWriterVb.setReportId(reportId);	
				logger.info(" Procedure "+reportProcedure+" Start at "+(new Date()).toString());
				ArrayList<Object> arrListHeaderAndData = new ArrayList<Object>(0);
				System.out.println("SessionId : "+sessionId+" Reprot Id : "+reportsWriterVb.getReportId()+" getProcedure : "+reportsWriterVb.getProcedure1());
				if(loopCount == 8 ){
					vObj = getAlcoReportDao().callListProcToPopulateReportData(reportsWriterVb, reportsWriterVb.getMakerName(), reportsWriterVb.getVerifierName());
					if(!"-1".equalsIgnoreCase(vObj.getStatus())){
						List<ReportStgVb> reportsStgData =  getAlcoReportDao().getNotesData(vObj);
						arrListHeaderAndData.add(reportsStgData);
						System.out.println("reportsStgData:"+reportsStgData.size());
						getAlcoReportDao().callProcToCleanUpTables(reportsWriterVb);
				    }else{
						arrListHeaderAndData.add(new ArrayList<ColumnHeadersVb>());
						arrListHeaderAndData.add(new ArrayList<ReportStgVb>());
				    }
				}else{
					vObj = getAlcoReportDao().callProcToPopulateReportData(reportsWriterVb, reportsWriterVb.getMakerName(), reportsWriterVb.getVerifierName());
					if(!"-1".equalsIgnoreCase(vObj.getStatus())){
						List<ColumnHeadersVb> columnHeadersList = getAlcoReportDao().getColumnHeaders(vObj);
						arrListHeaderAndData.add(columnHeadersList);
						int maxOfColumnCount = getAlcoReportDao().getMaxOfColumCountInHeader(vObj);
						List<ReportStgVb> reportsStgData =  getAlcoReportDao().getReportsStgData(vObj);
						arrListHeaderAndData.add(reportsStgData);
						arrListHeaderAndData.add(maxOfColumnCount);
						System.out.println("columnHeadersList:"+columnHeadersList.size());
						System.out.println("reportsStgData:"+reportsStgData.size());
						getAlcoReportDao().callProcToCleanUpTables(reportsWriterVb);
				    }else{
						arrListHeaderAndData.add(new ArrayList<ColumnHeadersVb>());
						arrListHeaderAndData.add(new ArrayList<ReportStgVb>());
				    }
				}
				logger.info(" Procedure "+reportProcedure+" End at "+(new Date()).toString());
				arrListLocal.add(arrListHeaderAndData);
			
			}
		}
		logger.info(" ALOC Dashboard End at "+(new Date()).toString());
		return arrListLocal;
	}
	public ArrayList getReportsData2(ReportsWriterVb  reportsWriterVb){
		ArrayList<ReportsWriterVb> childs = new ArrayList<>();
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List<DataFetcher> threads = new ArrayList<DataFetcher>(20);
		//Get each sub report data in different threads.
		logger.info(" ALOC Dashboard Start at "+(new Date()).toString());
		for(int loopCount=1;loopCount<= 20; loopCount++){
			ReportsWriterVb reportsWriterChidlVb = new ReportsWriterVb();	
			reportsWriterChidlVb.setProcedure1("PR_RS_ALCO00"+loopCount);
			reportsWriterChidlVb.setSessionId("ALCO_"+loopCount);
			reportsWriterChidlVb.setReportId("ALCO_"+loopCount);
			childs.add((loopCount-1), reportsWriterChidlVb);
		}
		for(int loopCount=1;loopCount<= 20; loopCount++){
			ReportsWriterVb reportsWriterChidlVb = childs.get((loopCount-1));
			DataFetcher fetcher = new DataFetcher(String.valueOf(loopCount), reportsWriterVb, reportsWriterChidlVb, reportsWriterVb.getMakerName(), reportsWriterVb.getVerifierName(), reportsWriterVb.getReportSubject(), reportsWriterVb.getReportBody());
			fetcher.setDaemon(true);
			/*Robot robot;
			try {
				robot = new Robot();
				robot.delay(2500);
			} catch (AWTException e) {
			}*/
			try {
				fetcher.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			fetcher.start();
			threads.add(fetcher);
		}
		for(DataFetcher df:threads){
			while(!df.dataFetched){
				try {
					Thread.sleep(150);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
//			arrListHeaderAndData.add(df.arrListLocal);
		}
		logger.info(" ALOC Dashboard End at "+(new Date()).toString());
		List<Integer> otherValues= new ArrayList<Integer>();
		for(ReportsWriterVb writerVb : childs){
			ArrayList<Object> arrListHeaderAndData = new ArrayList<Object>(0);
			arrListHeaderAndData.add(writerVb.getColumnHeaders());
			/*if("ALCO_19".equalsIgnoreCase(writerVb.getReportId()) || "ALCO_20".equalsIgnoreCase(writerVb.getReportId())){
				arrListHeaderAndData.add(writerVb.getReportsTemplateData());
				otherValues.add(writerVb.getInternalStatus());
			}else{
				arrListHeaderAndData.add(writerVb.getReportsData());
				otherValues.add(writerVb.getLabelColCount());
			}*/
			arrListHeaderAndData.add(writerVb.getReportsData());
			otherValues.add(writerVb.getLabelColCount());
			arrListLocal.add(arrListHeaderAndData);
		}
		arrListLocal.add(otherValues);
		return arrListLocal;
	}
	class DataFetcher extends Thread {
		boolean dataFetched = false;
		boolean errorOccured = false;
//		ArrayList<Object> arrListLocal = new ArrayList<Object>(0);
//		ArrayList<Object> arrListHeaderAndData = new ArrayList<Object>(0);
		int scalingFactor;
		String method;
		String countryLeBook = "";
		String reportingDate = "";
		String frequencey = "";
		String previousDate = "";
		ReportsWriterVb  reportsWriterVb = null;
		ReportsWriterVb reportsWriterChidlVb = null;
//		public DataFetcher(String method, String promptVal1,String promptVal2,String promptVal3,String promptVal4,int ScalingFactor){
		public DataFetcher(String method, ReportsWriterVb reportsWriterVb,ReportsWriterVb reportsWriterChidlVb, String countryLeBook, String reportingDate, String frequencey, String previousDate){
			this.reportsWriterVb = reportsWriterVb;
			this.method= method;
			this.countryLeBook = countryLeBook;
			this.reportingDate = reportingDate;
			this.frequencey = frequencey;
			this.previousDate = previousDate;
			this.reportsWriterChidlVb = reportsWriterChidlVb;
		}
		@Override
		public String toString(){
			StringBuilder sb = new StringBuilder();
			sb.append(", method: ").append(method);
			sb.append(", scalingFactor : ").append(scalingFactor);
			sb.append(" , dataFetched: ").append(dataFetched).append(" , errorOccured :").append(errorOccured);
			return sb.toString();
		}
		public void run() {
			try{
				PromptTreeVb vObj = new PromptTreeVb();
				logger.info(" Procedure "+method+" Start at "+(new Date()).toString());
//				System.out.println("Session Id : "+reportsWriterChidlVb.getSessionId());
//				System.out.println("SessionId : "+reportsWriterChidlVb.getSessionId()+" Reprot Id : "+reportsWriterChidlVb.getReportId()+" getProcedure : "+reportsWriterChidlVb.getProcedure1());
//				vObj = getAlcoReportDao().callProcToPopulateReportData(reportsWriterChidlVb, countryLeBook, reportingDate, frequencey, previousDate);
				if(!"-1".equalsIgnoreCase(vObj.getStatus())){
					List<ColumnHeadersVb> columnHeadersList = getAlcoReportDao().getColumnHeaders(vObj);
					int maxOfColumnCount = getAlcoReportDao().getMaxOfColumCountInHeader(vObj);
					reportsWriterChidlVb.setColumnHeaders(columnHeadersList);
					reportsWriterChidlVb.setLabelColCount(maxOfColumnCount);
					/*if("6".equalsIgnoreCase(method)){
						vObj.setSessionId("ALCO_00"+method);
						vObj.setReportId("ALCO_00"+method);
						System.out.println(vObj.getStatus());
					}*/
					/*if("19".equalsIgnoreCase(method)|| "20".equalsIgnoreCase(method)){
						if(ValidationUtil.isValid(vObj.getTableName())){
							List<RCReportFieldsVb> reportsStgData = getAlcoReportDao().getAlcoReportData(vObj);
							reportsWriterChidlVb.setReportsTemplateData(reportsStgData);
							int countOfRows = getAlcoReportDao().getMaxOfRowsCountInHeader(vObj);
							reportsWriterChidlVb.setInternalStatus(countOfRows);
						}else{
							reportsWriterChidlVb.setReportsTemplateData(new ArrayList<RCReportFieldsVb>());
							int countOfRows = 0;
							reportsWriterChidlVb.setInternalStatus(countOfRows);
						}
					}else{
						List<ReportStgVb> reportsStgData =  getAlcoReportDao().getReportsStgData(vObj);
						reportsWriterChidlVb.setReportsData(reportsStgData);
					}*/
					List<ReportStgVb> reportsStgData =  getAlcoReportDao().getReportsStgData(vObj);
					reportsWriterChidlVb.setReportsData(reportsStgData);
			    }else{
//					List<ColumnHeadersVb> columnHeadersList = getAlcoReportDao().getColumnHeaders(vObj);
					reportsWriterChidlVb.setColumnHeaders(new ArrayList<ColumnHeadersVb>());
					reportsWriterChidlVb.setReportsData(new ArrayList<ReportStgVb>());
			    }
				logger.info(" Procedure "+method+" End at "+(new Date()).toString());
				//getAlcoReportDao().callProcToCleanUpTables(reportsWriterVb);
				dataFetched = true;
				errorOccured = false;
			}catch(Exception e){
				dataFetched = true;
				errorOccured = true;
				reportsWriterChidlVb.setColumnHeaders(new ArrayList<ColumnHeadersVb>());
				reportsWriterChidlVb.setReportsData(new ArrayList<ReportStgVb>());
//				logger.info("Exception on Thread while running customer 360 Dashboard: "+e.getMessage()+"!!!!!!");
			}
		}
	}
	public ExceptionCode exportMprDashboardToXls(ReportsWriterVb reportWriterMainVb, ExceptionCode exceptionCodeTmp,  List<Object> columnHeadersTemp, 
			List<Object> reportStgdataList, 
			List<PromptIdsVb> prompts, int currentUserId){
		int  rowNum = 1;
		SXSSFWorkbook workBook = null;
		try{ 
			workBook = new SXSSFWorkbook(3000);
			logger.info("ALCO Export Excel Start at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
			for(int index = 0; index <20; index ++){
				String sheetName = "";
				ReportsWriterVb reportWriterVb =new ReportsWriterVb();
				List<String> colTypes = new ArrayList<String>();
				rowNum= 1;
				int columnCount = 0;
				List<ColumnHeadersVb> columnHeaders =  null;
				List<ReportStgVb> reportStgDataList =  null;
				sheetName = getSheetTitle(index, reportWriterVb);
//				reportWriterVb.setReportTitle(sheetName);
				logger.info("Write Data Into Excel sheet[" +sheetName+"] start at : "+(new Date()).toString());
				SXSSFSheet sheet = (SXSSFSheet) workBook.createSheet(sheetName);
				Map<Integer, XSSFCellStyle>  styls = ExcelExportUtil.createStyles(workBook);
				if(index==0){
					rowNum= 6;
					String assetFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
					reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
					getAlcoReportDao().fetchMakerVerifierNames(reportWriterVb);
					ExcelExportUtil.createPrompts(reportWriterVb, prompts, sheet, workBook, assetFolderUrl, styls, 5);
				}
				if("4.1".equalsIgnoreCase(sheetName)){
					System.out.println("1");
				}
				columnHeaders =  (List<ColumnHeadersVb>) columnHeadersTemp.get(index);
				reportStgDataList = (List<ReportStgVb>)reportStgdataList.get(index);
				if(columnHeaders != null && columnHeaders.size()>0){
					columnCount = reportWriterVb.getLabelColCount();
					if(reportWriterVb.getCaptionLabelColCount() == 0)
						reportWriterVb.setCaptionLabelColCount(1);
					Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
					int maxColn = 0;
					int maxRow = 0;
					for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
						ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt);
						if(columnHeadersVb.getColspan() ==0 &&  maxColn<columnHeadersVb.getLabelColNum()){
							maxColn = columnHeadersVb.getLabelColNum();
						}
						if(maxRow<columnHeadersVb.getLabelRowNum() ){
							maxRow = columnHeadersVb.getLabelRowNum();
						}
						columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
					}
					reportWriterVb.setLabelColCount(maxColn);
					reportWriterVb.setLabelRowCount(maxRow);
					if(ValidationUtil.isValid(reportWriterVb.getReportTitle())){
						Row rowTitle = sheet.createRow(rowNum);
						rowTitle.setHeightInPoints(30);
						Cell cell = rowTitle.createCell(0);
						cell.setCellValue(reportWriterVb.getReportTitle());
						cell.setCellStyle(styls.get(13));
						sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 5));
						rowNum = rowNum+2;
					}
					int headerCnt  = 0;
					headerCnt = ExcelExportUtil.writeAlcoMultiRowHeaders(reportWriterVb, columnHeaders, rowNum, sheet, styls, colTypes,columnWidths);
					sheet.createFreezePane(reportWriterVb.getCaptionLabelColCount(), rowNum+reportWriterVb.getLabelRowCount());
	//				++rowNum;
					if(reportStgDataList != null && reportStgDataList.size()>0){
						rowNum= rowNum+reportWriterVb.getLabelRowCount();
						if(index == 5 || index == 13 || index == 16 || index == 17){
							ExcelExportUtil.writeAlcoReportDataColord(reportStgDataList, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes, columnWidths, workBook, index);
						}else{
							ExcelExportUtil.writeAlcoReportData(reportStgDataList, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes, columnWidths, workBook, index);
						}
					}
					for(int loopCount=0; loopCount<columnCount;loopCount++){
						sheet.setColumnWidth((short) loopCount, columnWidths.get(loopCount));
	//					sheet.autoSizeColumn(loopCount, true);
					}
				}
				logger.info("Write Data Into Excel sheet[" +sheetName+"] End at : "+(new Date()).toString());
				
				
			}
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			File lFile = new File(filePath+ValidationUtil.encode(reportWriterMainVb.getReportTitle())+"_"+currentUserId+".xlsx");
			if(lFile.exists()){
				lFile.delete();
			}
			lFile.createNewFile();
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			logger.info("ALCO Export Excel End at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("ALCO Export Excel Exception at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
			throw new RuntimeCustomException(e.getMessage());
		}finally {
		   if(workBook != null)
			    workBook.dispose();
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}

	public ExceptionCode exportALCODashboardToXls(ReportsWriterVb reportWriterMainVb, ExceptionCode exceptionCodeTmp,  ArrayList list, 
			List<PromptIdsVb> prompts, int currentUserId, List<String> imageDataList){
		int  rowNum = 1;
		SXSSFWorkbook workBook = null;
		try{
			workBook = new SXSSFWorkbook(3000);
			logger.info("ALCO Export Excel Start at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
			for(int loopCount=1;loopCount<= 23; loopCount++){
				boolean isMultipleReports = false;
				int subreportCOunt = 1;
				if(loopCount == 1 || loopCount == 3 || loopCount == 13 || loopCount == 14 
						|| loopCount == 15 || loopCount == 16 || loopCount == 17
						|| loopCount == 20 || loopCount == 21){
					isMultipleReports = true;
					if(loopCount == 1)
						subreportCOunt = 5;
					else if(loopCount == 13 || loopCount == 14 || loopCount == 15 || loopCount == 17)
						subreportCOunt = 4;
					else if(loopCount == 16)
						subreportCOunt = 7;
					else if(loopCount == 20)
						subreportCOunt = 3;
					else if(loopCount == 21 || loopCount == 3 )
						subreportCOunt = 2;
				}
				String sheetName = "";
				ReportsWriterVb reportWriterVb =new ReportsWriterVb();
				List<String> colTypes = new ArrayList<String>();
				rowNum= 1;
				int columnCount = 0;
				int headerCount = 0;
				List<ColumnHeadersVb> columnHeaders =  null;
				List<ReportStgVb> reportStgDataList =  null;
				sheetName = getSheetTitle((loopCount-1), reportWriterVb);
				sheetName = reportWriterVb.getReportTitle();
//				reportWriterVb.setReportTitle(sheetName);
				logger.info("Write Data Into Excel sheet[" +sheetName+"] start at : "+(new Date()).toString());
				SXSSFSheet sheet = (SXSSFSheet) workBook.createSheet(sheetName);
				Map<Integer, XSSFCellStyle>  styls = ExcelExportUtil.createStyles(workBook);
				List listTemp = (ArrayList)list.get((loopCount-1));
/*				if(loopCount==0){
					rowNum= 6;
					String assetFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
					reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
					getAlcoReportDao().fetchMakerVerifierNames(reportWriterVb);
					ExcelExportUtil.createPrompts(reportWriterVb, prompts, sheet, workBook, assetFolderUrl, styls, 5);
				}*/
				//if(subreportCOunt>1){
				if(loopCount == 1 || loopCount == 3 || loopCount == 13 || loopCount == 14 
						|| loopCount == 15 || loopCount == 16 || loopCount == 17
						|| loopCount == 20 || loopCount == 21){
					if(ValidationUtil.isValid(reportWriterVb.getReportTitle())){
						Row rowTitle = sheet.createRow(rowNum);
						rowTitle.setHeightInPoints(30);
						Cell cell = rowTitle.createCell(0);
						cell.setCellValue(reportWriterVb.getReportTitle());
						cell.setCellStyle(styls.get(13));
						sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 5));
						rowNum = rowNum+2;
					}
					for(int index = 0; index<subreportCOunt; index++){
						List listTempSub = (ArrayList)listTemp.get(index);
						columnHeaders = (ArrayList)listTempSub.get(0);
						reportStgDataList= (ArrayList)listTempSub.get(1);
						headerCount= (Integer)listTempSub.get(2);
						if(columnHeaders != null && columnHeaders.size()>0){
							if(reportWriterVb.getCaptionLabelColCount() == 0)
								reportWriterVb.setCaptionLabelColCount(1);
							Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
							int maxColn = 0;
							int maxRow = 0;
							for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
								ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt);
								if(columnHeadersVb.getColspan() ==0 &&  maxColn<columnHeadersVb.getLabelColNum()){
									maxColn = columnHeadersVb.getLabelColNum();
								}
								if(maxRow<columnHeadersVb.getLabelRowNum() ){
									maxRow = columnHeadersVb.getLabelRowNum();
								}
								columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
							}
							reportWriterVb.setLabelColCount(headerCount);
							reportWriterVb.setLabelRowCount(maxRow);
							reportWriterVb.setCaptionLabelColCount(1);
							int headerCnt  = 0;
							headerCnt = ExcelExportUtil.writeAlcoMultiRowHeaders(reportWriterVb, columnHeaders, rowNum, sheet, styls, colTypes,columnWidths);
//							headerCnt = ExcelExportUtil.writeHeaders(reportWriterVb, columnHeaders, rowNum, sheet, styls, colTypes,columnWidths);
//							sheet.createFreezePane(reportWriterVb.getCaptionLabelColCount(), rowNum+reportWriterVb.getLabelRowCount());
//							++rowNum;
							if(reportStgDataList != null && reportStgDataList.size()>0){
								rowNum= rowNum+reportWriterVb.getLabelRowCount();
								rowNum = ExcelExportUtil.writeAlcoReportData(reportStgDataList, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes, columnWidths, workBook, index);
//								rowNum = ExcelExportUtil.writeReportData(reportStgDataList, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes, columnWidths);
							}
							rowNum = rowNum+2;
							for(int loopCount1=0; loopCount1<headerCount;loopCount1++){
								sheet.setColumnWidth((short) loopCount1, columnWidths.get(loopCount1));
							}
						}
					}
					
					if(loopCount == 1){
						String DataURI="";
						if(imageDataList != null){
							DataURI = imageDataList.get(0).replaceFirst("data:image/png;base64,", "");
						}
						int pictureIdx = workBook.addPicture(com.itextpdf.text.pdf.codec.Base64.decode(DataURI), Workbook.PICTURE_TYPE_PNG);
						Drawing drawing = sheet.createDrawingPatriarch();
//						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)4, (short)4);
						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,0, 0, 0, 0);
						anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
						anchor.setCol1(0); //Column B
						anchor.setRow1(rowNum+2); //Row 3
						anchor.setCol2(7); //Column C
						anchor.setRow2(rowNum+10);
						
						Picture pic = drawing.createPicture(anchor, pictureIdx);
						pic.resize(1);
					}else if(loopCount == 3){
						String DataURI="";
						if(imageDataList != null && ValidationUtil.isValid(imageDataList.get(1))){
							DataURI = imageDataList.get(1).replaceFirst("data:image/png;base64,", "");
						}
						int pictureIdx = workBook.addPicture(com.itextpdf.text.pdf.codec.Base64.decode(DataURI), Workbook.PICTURE_TYPE_PNG);
						Drawing drawing = sheet.createDrawingPatriarch();
//						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)4, (short)4);
						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,0, 0, 0, 0);
						anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
						anchor.setCol1(0); //Column B
						anchor.setRow1(rowNum+2); //Row 3
						anchor.setCol2(7); //Column C
						anchor.setRow2(rowNum+10);
						
						Picture pic = drawing.createPicture(anchor, pictureIdx);
						pic.resize(1);
						
						DataURI="";
						if(imageDataList != null && ValidationUtil.isValid(imageDataList.get(2))){
							DataURI = imageDataList.get(2).replaceFirst("data:image/png;base64,", "");
						}
						pictureIdx = workBook.addPicture(com.itextpdf.text.pdf.codec.Base64.decode(DataURI), Workbook.PICTURE_TYPE_PNG);
						drawing = sheet.createDrawingPatriarch();
//						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)4, (short)4);
						anchor = new XSSFClientAnchor(0,0,0,0,0, 0, 0, 0);
						anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
						anchor.setCol1(7); //Column B
						anchor.setRow1(rowNum+2); //Row 3
						anchor.setCol2(14); //Column C
						anchor.setRow2(rowNum+10);
						
						pic = drawing.createPicture(anchor, pictureIdx);
						pic.resize(1);
						
					}else if(loopCount == 16){
						String DataURI="";
						if(imageDataList != null && ValidationUtil.isValid(imageDataList.get(3))){
							DataURI = imageDataList.get(3).replaceFirst("data:image/png;base64,", "");
						}
						int pictureIdx = workBook.addPicture(com.itextpdf.text.pdf.codec.Base64.decode(DataURI), Workbook.PICTURE_TYPE_PNG);
						Drawing drawing = sheet.createDrawingPatriarch();
//						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)4, (short)4);
						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,0, 0, 0, 0);
						anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
						anchor.setCol1(0); //Column B
						anchor.setRow1(rowNum+2); //Row 3
						anchor.setCol2(7); //Column C
						anchor.setRow2(rowNum+10);
						
						Picture pic = drawing.createPicture(anchor, pictureIdx);
						pic.resize(1);
					}else if(loopCount == 21){
						String DataURI="";
						if(imageDataList != null && ValidationUtil.isValid(imageDataList.get(4))){
							DataURI = imageDataList.get(4).replaceFirst("data:image/png;base64,", "");
						}
						int pictureIdx = workBook.addPicture(com.itextpdf.text.pdf.codec.Base64.decode(DataURI), Workbook.PICTURE_TYPE_PNG);
						Drawing drawing = sheet.createDrawingPatriarch();
//						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)4, (short)4);
						XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,0, 0, 0, 0);
						anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
						anchor.setCol1(0); //Column B
						anchor.setRow1(rowNum+2); //Row 3
						anchor.setCol2(7); //Column C
						anchor.setRow2(rowNum+10);
						
						Picture pic = drawing.createPicture(anchor, pictureIdx);
						pic.resize(1);
					}
				}else if(loopCount == 8){
					reportStgDataList= (ArrayList)listTemp.get(0);
					columnCount = reportWriterVb.getLabelColCount();
					if(reportWriterVb.getCaptionLabelColCount() == 0)
						reportWriterVb.setCaptionLabelColCount(1);
					reportWriterVb.setLabelColCount(2);
					Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(10);
					
					columnWidths.put(0, Integer.valueOf(-1));
					columnWidths.put(1, Integer.valueOf(-1));
					
					if(reportStgDataList != null && reportStgDataList.size()>0){
						rowNum= rowNum+reportWriterVb.getLabelRowCount();
						rowNum = ExcelExportUtil.writeAlco8ReportData(reportStgDataList, reportWriterVb, sheet, rowNum, 0, styls, colTypes, columnWidths, workBook, 0);
					}
 //2,4, 5 6 7  9 10 11 12  18 19
				}else if(loopCount == 2 || loopCount == 4  || loopCount == 5 || loopCount == 6 || loopCount == 7 || loopCount == 9 
						|| loopCount == 10 || loopCount == 11 ||  loopCount == 12 ||loopCount == 18 ||loopCount == 19 || loopCount == 22 ||loopCount == 23){
						columnHeaders = (ArrayList)listTemp.get(0);
						reportStgDataList= (ArrayList)listTemp.get(1);
						headerCount= (Integer)listTemp.get(2);
						if(columnHeaders != null && columnHeaders.size()>0){
							columnCount = reportWriterVb.getLabelColCount();
							if(reportWriterVb.getCaptionLabelColCount() == 0)
								reportWriterVb.setCaptionLabelColCount(1);
							Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
							int maxColn = 0;
							int maxRow = 0;
							for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
								ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt);
								if(columnHeadersVb.getColspan() ==0 &&  maxColn<columnHeadersVb.getLabelColNum()){
									maxColn = columnHeadersVb.getLabelColNum();
								}
								if(maxRow<columnHeadersVb.getLabelRowNum() ){
									maxRow = columnHeadersVb.getLabelRowNum();
								}
								columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
							}
							reportWriterVb.setLabelColCount(headerCount);
							reportWriterVb.setCaptionLabelColCount(1);
							reportWriterVb.setLabelRowCount(maxRow);
							int headerCnt  = 0;
							headerCnt = ExcelExportUtil.writeAlcoMultiRowHeaders(reportWriterVb, columnHeaders, rowNum, sheet, styls, colTypes,columnWidths);
							if(reportStgDataList != null && reportStgDataList.size()>0){
								rowNum= rowNum+reportWriterVb.getLabelRowCount();
								rowNum = ExcelExportUtil.writeAlcoReportData(reportStgDataList, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes, columnWidths, workBook, 0);
							}
							for(int loopCount1=0; loopCount1<columnCount;loopCount1++){
								sheet.setColumnWidth((short) loopCount1, columnWidths.get(loopCount1));
							}
					}
				}
				logger.info("Write Data Into Excel sheet[" +sheetName+"] End at : "+(new Date()).toString());
				
			}
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			File lFile = new File(filePath+ValidationUtil.encode(reportWriterMainVb.getReportTitle())+"_"+currentUserId+".xlsx");
			if(lFile.exists()){
				lFile.delete();
			}
			lFile.createNewFile();
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			logger.info("ALCO Export Excel End at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("ALCO Export Excel Exception at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
			throw new RuntimeCustomException(e.getMessage());
		}finally {
		   if(workBook != null)
			    workBook.dispose();
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	
	public ExceptionCode exportMprDashboardToXls(ReportsWriterVb reportWriterMainVb, List<RCReportFieldsVb> templateStgData,  List<Object> columnHeadersTemp, 
			List<PromptIdsVb> prompts, int currentUserId){
		int  rowNum = 1;
		SXSSFWorkbook workBook = null;
//		ArrayList arrListMain = (ArrayList) exceptionCodeTmp.getResponse();
		try{
			workBook = new SXSSFWorkbook(500);
			logger.info("ALCO Export Excel Start at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
				String sheetName = "";
				ReportsWriterVb reportWriterVb =new ReportsWriterVb();
				reportWriterVb.setCaptionLabelColCount(1);
				List<String> colTypes = new ArrayList<String>();
				rowNum= 1;
				int columnCount = 0;
				List<ColumnHeadersVb> columnHeaders =  null;
				List<List<ColumnHeadersVb>> columnSubHeaders =  null;
				sheetName = getSheetTitle(0, reportWriterVb);
				Map<Integer, XSSFCellStyle>  styls = ExcelExportUtil.createStyles(workBook);
				SXSSFSheet sheet = (SXSSFSheet) workBook.createSheet(sheetName);
/*				for(int rowIndex = 1; rowIndex <= 1000; rowIndex++){
					Row row = sheet.createRow(rowIndex);
					for(int colIndex = 0; colIndex<50; colIndex++){
						Cell cell = row.createCell(colIndex);
					}
				}*/
				int freezColumn = 0;
				int freezRow = 0;
				for(RCReportFieldsVb result:templateStgData){
					 /*int noOfsheets = workBook.getNumberOfSheets();
					 if(Integer.parseInt(result.getTabelId()) > (noOfsheets-1)){
						 workBook.createSheet(result.getTabelId());
					 }*/
					 sheet = (SXSSFSheet) workBook.getSheet(sheetName);
					 Row row = null;
				     row = sheet.getRow(Integer.parseInt(result.getRowId())-1);
//				     System.out.println("RowId : "+result.getRowId()+" ColId : "+result.getColId()+" Cell Value : "+result.getValue1());
				     if(row == null){
				    	 row = sheet.createRow(Integer.parseInt(result.getRowId())-1);
				     }
				     Cell cell = row.getCell(Integer.parseInt(result.getColId()));
				     if(cell == null){
				    	cell = row.createCell(Integer.parseInt(result.getColId()));
				     }
				     if(cell == null || row == null){
						throw new RuntimeCustomException("Invalid Report data,Tab ID["+result.getTabelId()+"] Row Id["+Integer.parseInt(result.getRowId())+"], Col Id["+Integer.parseInt(result.getColId())+"] does not exists in template.");
					 }
				    if(( ValidationUtil.isValid(result.getRowSpanNum()) && result.getRowSpanNum() !=0) || (ValidationUtil.isValid(result.getColSpanNum()) && result.getColSpanNum() !=0) ){
						int rowStart = Integer.parseInt(result.getRowId())-1;
						int rowEnd = rowStart+(result.getRowSpanNum() != 0 ?result.getRowSpanNum()-1:0);
				    	int colId = Integer.parseInt(result.getColId());
				    	if(result.getRowSpanNum() !=0){
				    		sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colId, colId));
				    	}else{
				    		sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colId, result.getColSpanNum()));
				    	}
				    }
				    String value= result.getValue1();
				    if(ValidationUtil.isValid(value)){
				    	value = value.replaceAll(",", "");
				    }
					if(!ValidationUtil.isValid(value)){
						
					}else if("H".equalsIgnoreCase(result.getRowStyle())){
						cell.setCellStyle(styls.get(13));
						cell.setCellValue(value);
					}else if(("S".equalsIgnoreCase(result.getRowStyle()) || "G".equalsIgnoreCase(result.getRowStyle()) )&& !"N".equalsIgnoreCase(result.getColType())){
						cell.setCellStyle(styls.get(7));
						cell.setCellValue(value);
					}else if(("S".equalsIgnoreCase(result.getRowStyle()) || "G".equalsIgnoreCase(result.getRowStyle()))&& "N".equalsIgnoreCase(result.getColType())){
						cell.setCellStyle(styls.get(8));
						cell.setCellValue(Double.parseDouble(value));
					}else if("N".equalsIgnoreCase(result.getColType())){
						if("RED".equalsIgnoreCase(result.getBackgroundColor()))
							cell.setCellStyle(styls.get(21));
						else if("GREEN".equalsIgnoreCase(result.getBackgroundColor()))
							cell.setCellStyle(styls.get(22));
						else if("YELLOW".equalsIgnoreCase(result.getBackgroundColor()))
							cell.setCellStyle(styls.get(23));
						else
							cell.setCellStyle(styls.get(20));
						cell.setCellValue(Double.parseDouble(value));
					}else if(!"N".equalsIgnoreCase(result.getColType()) && result.getRowSpanNum() != 0 ){
						cell.setCellStyle(styls.get(24));
						cell.setCellValue(value);
					}else{
						cell.setCellStyle(styls.get(19));
						cell.setCellValue(value);
					}
					if("Y".equalsIgnoreCase(result.getForegroundColor())){
						freezRow = Integer.parseInt(result.getRowId());
						freezColumn = Integer.parseInt(result.getColId());
					}
					/*if(ValidationUtil.isValid(result.getSheetName())){
						workBook.setSheetName(Integer.parseInt(result.getTabelId()),result.getSheetName());
				    }*/
					/*if(ValidationUtil.isValid(result.getRowStyle())){
						byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
						XSSFColor greenXClor = new XSSFColor(greenClr);
						if("FHT".equalsIgnoreCase(result.getRowStyle())){
							cell.setCellStyle(cs);
						}if("FHTF".equalsIgnoreCase(result.getRowStyle())){
							sheet.createFreezePane(0, Integer.parseInt(result.getRowId()));
							cell.setCellStyle(cs);
						}
					}*/
				}
				//int numberOfSheets = workBook.getNumberOfSheets();
			    //for (int i = 0; i < numberOfSheets; i++) {
				sheet = (SXSSFSheet) workBook.getSheet(sheetName);
		        if (sheet.getPhysicalNumberOfRows() > 0) {
		        	for(int rowIndex = 1; rowIndex< sheet.getPhysicalNumberOfRows(); rowIndex++){
			            Row row = sheet.getRow(rowIndex);
			            if(row !=null){
				            Iterator<Cell> cellIterator = row.cellIterator();
				            while (cellIterator.hasNext()) {
				                Cell cell = cellIterator.next();
				                int columnIndex = cell.getColumnIndex();
				                sheet.autoSizeColumn(columnIndex);
				            }
			            }
		        	}
		        }
		        sheet.createFreezePane(freezColumn+1, freezRow);
			    //}
//				System.out.println(sheetName);
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			File lFile = new File(filePath+ValidationUtil.encode(reportWriterMainVb.getReportTitle())+"_"+currentUserId+".xlsx");
			if(lFile.exists()){
				lFile.delete();
			}
			lFile.createNewFile();
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			logger.info("ALCO Export Excel End at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("ALCO Export Excel Exception at: " + reportWriterMainVb.getReportId()+" : "+reportWriterMainVb.getReportTitle());
			throw new RuntimeCustomException(e.getMessage());
		}finally {
		   if(workBook != null)
			    workBook.dispose();
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	private String getSheetTitle(int index, ReportsWriterVb reportWriterVb){
		String sheetName = "";
		switch(index){
			case 0:{
				sheetName="1. Macro economic Outlook.";
				reportWriterVb.setLabelRowCount(2);
				reportWriterVb.setLabelColCount(13);
				reportWriterVb.setReportTitle("1. Macro economic Outlook.");
			};break;
			case 1:{
				reportWriterVb.setLabelRowCount(2);
				reportWriterVb.setLabelColCount(13);
				reportWriterVb.setReportTitle("2. Master");
			};break;
			case 2:{
				reportWriterVb.setLabelRowCount(2);
				reportWriterVb.setLabelColCount(6);
				reportWriterVb.setReportTitle("2.1.GRAPHS");
			};break;
			case 3:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(7);
				reportWriterVb.setReportTitle("3. Rate spread - LCY");
			};break;
			case 4:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(7);
				reportWriterVb.setReportTitle("4. Rate spread  FCY");
			};break;
			case 5:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setReportTitle("5. Capital Mat LCY");
			};break;
			case 6:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setReportTitle("6. Capital Mat USD");
			};break;
			case 7:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(12);
				reportWriterVb.setReportTitle("7. Assump");
			};break;
			case 8:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(12);
				reportWriterVb.setReportTitle("8.Liquidity-Cont");
			};break;
			case 9:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setCaptionLabelColCount(2);
				reportWriterVb.setReportTitle("9. Liquidity Behav NA");
			};break;
			case 10:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(7);
				reportWriterVb.setReportTitle("10.  Liquidity USD");
			};break;
			case 11:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(10);
				reportWriterVb.setReportTitle("11.  Liquidity USD (2)");
			};break;
			case 12:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(10);
				reportWriterVb.setReportTitle("12. Rate Gap LCY");
			};break;
			case 13:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setReportTitle("13. Rate Gap FCY");
			};break;
			case 14:{
				reportWriterVb.setLabelRowCount(2);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setReportTitle("14. Sensitivity LCYE");
			};break;
			case 15:{
				reportWriterVb.setLabelRowCount(2);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setReportTitle("15.TOPFIVE");
			};break;
			case 16:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setReportTitle("16. Industry Conc");
			};break;
			case 17:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setReportTitle("17.a. induT ON+OFF");
			};break;
			case 18:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setCaptionLabelColCount(4);
				reportWriterVb.setReportTitle("17.b. induT ON+OFF (CREDIT)");
			};break;
			case 19:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setCaptionLabelColCount(4);
				reportWriterVb.setReportTitle("18.portfolQ");
			};break;
			case 20:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setCaptionLabelColCount(4);
				reportWriterVb.setReportTitle("18.a. CRD TREND ");
			};break;
			case 21:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
				reportWriterVb.setCaptionLabelColCount(4);
				reportWriterVb.setReportTitle("19.BenchMark Con");
			};break;
			case 22:{
				reportWriterVb.setLabelRowCount(1);
				reportWriterVb.setLabelColCount(8);
//				reportWriterVb.setCaptionLabelColCount(4);
				reportWriterVb.setReportTitle("20. BenchMark (LCY+FCY)");
			};break;
			default:sheetName="Sheet";
		}
		return sheetName;
	}
	
	@Override
	protected AbstractDao<CommonVb> getScreenDao() {
		return null;
	}

	@Override
	protected void setAtNtValues(CommonVb vObject) {
	}

	@Override
	protected void setVerifReqDeleteType(CommonVb vObject) {
	}

	public AlcoReportDao getAlcoReportDao() {
		return alcoReportDao;
	}

	public void setAlcoReportDao(AlcoReportDao alcoReportDao) {
		this.alcoReportDao = alcoReportDao;
	}
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.applicationContext = applicationContext;
	}
}
