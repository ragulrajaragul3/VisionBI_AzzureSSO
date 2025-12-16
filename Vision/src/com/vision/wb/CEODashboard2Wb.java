package com.vision.wb;

import java.util.ArrayList;
import java.util.List;


import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.CEODashboard2Dao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.PDFExportUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class CEODashboard2Wb extends AbstractWorkerBean<CommonVb> {

	private CEODashboard2Dao ceoDashboard2Dao;
	
	public CEODashboard2Dao getCeoDashboard2Dao() {
		return ceoDashboard2Dao;
	}

	public void setCeoDashboard2Dao(CEODashboard2Dao ceoDashboard2Dao) {
		this.ceoDashboard2Dao = ceoDashboard2Dao;
	}
	private final String METHOD_ONE = "1";
	private final String METHOD_TWO = "2";
	private final String METHOD_THREE = "3";
	private final String METHOD_FOUR = "4";
	

	@Override
	protected AbstractDao<CommonVb> getScreenDao() {
		return null;
	}

	@Override
	protected void setAtNtValues(CommonVb object) {

	}

	@Override
	protected void setVerifReqDeleteType(CommonVb object) {

	}
	public ArrayList getPageLoadValues(){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List collTemp = null;
		try{
			PromptIdsVb prompVb = new PromptIdsVb();
			prompVb.setPromptScript("PR_RS_PROMPT_PR_L30D(?,?,?,?,?)");
			prompVb.setPromptId("PR002");
			List<PromptTreeVb> result = getCeoDashboard2Dao().getComboPromptData(prompVb, null);
			arrListLocal.add(result);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaSubTabs(10,"A");
			AlphaSubTabVb alphaSubTabVb =(AlphaSubTabVb)collTemp.get(0); 
			String dataSource = alphaSubTabVb.getAlphaSubTab();
			String businessDay = result.get(0).getField1();
			List<DataFetcher> threads = new ArrayList<DataFetcher>(3);
			
			//Get each sub report data in different threads.
			for(int loopCount=1;loopCount<= 4; loopCount++){
				DataFetcher fetcher = new DataFetcher(businessDay, String.valueOf(loopCount), dataSource);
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
			arrListLocal.add(collTemp);			
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getReportData(ReportsWriterVb vObject){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<DataFetcher> threads = new ArrayList<DataFetcher>(3);
			//Get each sub report data in different threads.
			for(int loopCount=1;loopCount<= 4; loopCount++){
				DataFetcher fetcher = new DataFetcher( vObject.getPromptId1(), String.valueOf(loopCount), vObject.getPromptId2());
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
			arrListLocal.add(vObject);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	public ExceptionCode exportToPdf(String imageData, ReportsWriterVb reportWriterVb){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getCeoDashboard2Dao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4InteractiveDashboard(imageData, reportWriterVb);
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	class DataFetcher extends Thread {
		boolean dataFetched = false;
		boolean errorOccured = false;
		ArrayList<Object> arrListLocal = new ArrayList<Object>(0);
		String yearMonth;
		String method;
		String dataSource;
		String errorMsg = "";
		public DataFetcher(String yearMonth, String method, String dataSource){
			this.yearMonth = yearMonth;
			this.method = method;
			this.dataSource = dataSource;
		}
		@Override
		public String toString(){
			StringBuilder sb = new StringBuilder();
			sb.append("yearMonth: ").append(yearMonth);
			sb.append(", dataSource: ").append(dataSource);
			sb.append(", method: ").append(method);
			sb.append(" , dataFetched: ").append(dataFetched).append(" , errorOccured :").append(errorOccured);
			return sb.toString();
		}
		public void run() {
			try{
				if(METHOD_ONE.equalsIgnoreCase(method)){
					List<ReportStgVb> result= getCeoDashboard2Dao().getTableOneData(yearMonth, dataSource);
					arrListLocal.add(result);
				}else if(METHOD_TWO.equalsIgnoreCase(method)){
					List<ReportStgVb> result1= getCeoDashboard2Dao().getTableTwoData(yearMonth, dataSource);
					arrListLocal.add(result1);
				}else if(METHOD_THREE.equalsIgnoreCase(method)){
					List<ReportStgVb> result3 = getCeoDashboard2Dao().getTableThreeData(yearMonth, dataSource);
					arrListLocal.add(result3);
				}else if(METHOD_FOUR.equalsIgnoreCase(method)){
					List<ReportStgVb> result3 = getCeoDashboard2Dao().getTableFourData(yearMonth, dataSource);
					arrListLocal.add(result3);
				}
				dataFetched = true;
				errorOccured = false;
			}catch(Exception e){
				dataFetched = true;
				errorOccured = true;
				errorMsg = e.getMessage();
				arrListLocal.add(new ArrayList<ReportStgVb>(0));
			}
		}
	}	
}
