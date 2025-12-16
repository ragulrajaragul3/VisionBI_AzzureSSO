package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.RelationshipOverviewDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.PDFExportUtil;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class RelationshipOverviewWb extends AbstractWorkerBean<CommonVb> {

	 
	private RelationshipOverviewDao relationshipOverviewDao;
	
	public RelationshipOverviewDao getRelationshipOverviewDao() {
		return relationshipOverviewDao;
	}

	public void setRelationshipOverviewDao(RelationshipOverviewDao relationshipOverviewDao) {
		this.relationshipOverviewDao = relationshipOverviewDao;
	}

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

	public List getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			
			collTemp = getRelationshipOverviewDao().getAllActiveAcountOfficers();
			arrListLocal.add(collTemp);
			String currentYear = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
			arrListLocal.add(currentYear);
			arrListLocal.add(""+getRelationshipOverviewDao().getCurrentQuter());
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(53);
			arrListLocal.add(collTemp);
			if(collTemp != null && !collTemp.isEmpty()){
				PromptTreeVb promptTreeVb = getRelationshipOverviewDao().callProcToPopulateData((AlphaSubTabVb)collTemp.get(0),null);
				if("0".equalsIgnoreCase(promptTreeVb.getStatus())){
					collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					collTemp = getRelationshipOverviewDao().getColumnHeaders(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					return arrListLocal;
				}
			}
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List getReportDataByAO(AlphaSubTabVb alphaSubTab, AccountOfficersVb accountOfficersVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		PromptTreeVb promptTreeVb = getRelationshipOverviewDao().callProcToPopulateData(alphaSubTab, accountOfficersVb);
		if("0".equalsIgnoreCase(promptTreeVb.getStatus())){
			collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
			arrListLocal.add(collTemp);
			
			promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
			collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
			arrListLocal.add(collTemp);
			collTemp = getRelationshipOverviewDao().getColumnHeaders(promptTreeVb);
			arrListLocal.add(collTemp);
			
			promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
			collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
			arrListLocal.add(collTemp);
			
			promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
			collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
			arrListLocal.add(collTemp);
			
			promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
			collTemp = getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
			arrListLocal.add(collTemp);
			
			return arrListLocal;
		}else{
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			return arrListLocal;
		}
	}
	public ReportStgVb getPersonalDetails(ReportStgVb param){
		List<ReportStgVb> result =  getRelationshipOverviewDao().getPersonalDetails(param);
		if(result == null || result.isEmpty()){
			return new ReportStgVb();
		}else{
			return result.get(0);
		}
	}
	public List<ReportStgVb> getCallMemoDetails(ReportStgVb param){
		List<ReportStgVb> result =  getRelationshipOverviewDao().getCallMemoDetails(param);
		if(result == null || result.isEmpty()){
			result.add(new ReportStgVb());
			result.add(new ReportStgVb());
			result.add(new ReportStgVb());
		}
		return result;
	}
	public List<ReportStgVb> getCreditAdminDetails(ReportStgVb param){
		List<ReportStgVb> result =  getRelationshipOverviewDao().getCreditAdminDetails(param);
		if(result == null || result.isEmpty()){
			result.add(new ReportStgVb());
			result.add(new ReportStgVb());
			result.add(new ReportStgVb());
			result.add(new ReportStgVb());
		}
		return result;
	}
	public List<ReportStgVb> getDIPDetails(ReportStgVb param){
		PromptTreeVb promptTreeVb = getRelationshipOverviewDao().callProcToPopulateDIPDetails(param);
		if("0".equalsIgnoreCase(promptTreeVb.getStatus())){
			return getRelationshipOverviewDao().getReportsStgData(promptTreeVb);
		}else{
			return new ArrayList(0);
		}
	}
	public ExceptionCode exportToPdf(String imageData, ReportsWriterVb reportWriterVb){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getRelationshipOverviewDao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4InteractiveDashboard(imageData, reportWriterVb);
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}

}
