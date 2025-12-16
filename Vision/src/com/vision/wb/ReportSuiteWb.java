package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.ReportSuiteDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.ReviewResultVb;

public class ReportSuiteWb extends AbstractWorkerBean<ReportsWriterVb>{
	private ReportSuiteDao reportSuiteDao;
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
		List tempList = new ArrayList<AlphaSubTabVb>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(451);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(453);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(713);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(714);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(715);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("REPORT_SUITE");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<ReportsWriterVb> approvedCollection, List<ReportsWriterVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lReportId = new ReviewResultVb(rsb.getString("reportId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReportId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReportId());
		lResult.add(lReportId);
		ReviewResultVb lReportDesc = new ReviewResultVb(rsb.getString("description"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReportDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReportDescription());
		lResult.add(lReportDesc);
		ReviewResultVb lReportTitle = new ReviewResultVb(rsb.getString("reportTitle"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReportTitle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReportTitle());
		lResult.add(lReportTitle);
		ReviewResultVb lReportCategory = new ReviewResultVb(rsb.getString("reportCategory"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),pendingCollection.get(0).getReportCategory()),
						(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),approvedCollection.get(0).getReportCategory()));
		lResult.add(lReportCategory);
		ReviewResultVb lReportSubCategory = new ReviewResultVb(rsb.getString("reportSubCategory"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getSubCategory()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getSubCategory()));
		lResult.add(lReportSubCategory);
		ReviewResultVb lLabelRowCount = new ReviewResultVb(rsb.getString("labelRowCount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Integer.toString(pendingCollection.get(0).getLabelRowCount()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":Integer.toString(approvedCollection.get(0).getLabelRowCount()));
		lResult.add(lLabelRowCount);
		ReviewResultVb lLabelColCount = new ReviewResultVb(rsb.getString("labelColumnCount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Integer.toString(pendingCollection.get(0).getLabelColCount()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":Integer.toString(approvedCollection.get(0).getLabelColCount()));
		lResult.add(lLabelColCount);
		ReviewResultVb lRepProcedure = new ReviewResultVb(rsb.getString("reportProcedure"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProcedure1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProcedure1());
		lResult.add(lRepProcedure);
		ReviewResultVb lFilterString = new ReviewResultVb(rsb.getString("filterString"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilterString(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilterString());
		lResult.add(lFilterString);
		ReviewResultVb lDisplayOrder = new ReviewResultVb(rsb.getString("displayOrder"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Integer.toString(pendingCollection.get(0).getDisplayOrder()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":Integer.toString(approvedCollection.get(0).getDisplayOrder()));
		lResult.add(lDisplayOrder);
		ReviewResultVb lScallingFactor = new ReviewResultVb(rsb.getString("scallingFactor"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getScallingFactor(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getScallingFactor());
		lResult.add(lScallingFactor);
		ReviewResultVb lddFlag = new ReviewResultVb(rsb.getString("ddFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getDdFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getDdFlag())?"Yes":"No"));
		lResult.add(lddFlag);
		ReviewResultVb lddReportId = new ReviewResultVb(rsb.getString("ddReportId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDdReportId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDdReportId());
		lResult.add(lddReportId);
		ReviewResultVb lTemplateName = new ReviewResultVb(rsb.getString("templateName"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateName());
		lResult.add(lTemplateName);
		ReviewResultVb lPromptId1 = new ReviewResultVb(rsb.getString("promptId1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptId1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptId1());
		lResult.add(lPromptId1);
		ReviewResultVb lPromptId2 = new ReviewResultVb(rsb.getString("promptId2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptId2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptId2());
		lResult.add(lPromptId2);
		ReviewResultVb lPromptId3 = new ReviewResultVb(rsb.getString("promptId3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptId3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptId3());
		lResult.add(lPromptId3);
		ReviewResultVb lPromptId4 = new ReviewResultVb(rsb.getString("promptId4"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptId4(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptId4());
		lResult.add(lPromptId4);
		ReviewResultVb lPromptId5 = new ReviewResultVb(rsb.getString("promptId5"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptId5(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptId5());
		lResult.add(lPromptId5);
		ReviewResultVb lPromptId6 = new ReviewResultVb(rsb.getString("promptId6"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptId6(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptId6());
		lResult.add(lPromptId6);
		ReviewResultVb lpromptPosition1 = new ReviewResultVb(rsb.getString("promptPosition")+"1",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptPosition1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptPosition1());
		lResult.add(lpromptPosition1);
		ReviewResultVb lpromptPosition2 = new ReviewResultVb(rsb.getString("promptPosition")+"2",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptPosition2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptPosition2());
		lResult.add(lpromptPosition2);
		ReviewResultVb lpromptPosition3 = new ReviewResultVb(rsb.getString("promptPosition")+"3",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptPosition3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptPosition3());
		lResult.add(lpromptPosition3);
		ReviewResultVb lpromptPosition4 = new ReviewResultVb(rsb.getString("promptPosition")+"4",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptPosition4(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptPosition4());
		lResult.add(lpromptPosition4);
		ReviewResultVb lpromptPosition5 = new ReviewResultVb(rsb.getString("promptPosition")+"5",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptPosition5(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptPosition5());
		lResult.add(lpromptPosition5);
		ReviewResultVb lpromptPosition6 = new ReviewResultVb(rsb.getString("promptPosition")+"6",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptPosition6(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptPosition6());
		lResult.add(lpromptPosition6);
		ReviewResultVb lpromptMacroMappings1 = new ReviewResultVb(rsb.getString("promptMacroMappings")+"1",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptMacroMappings1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptMacroMappings1());
		lResult.add(lpromptMacroMappings1);
		ReviewResultVb lpromptMacroMappings2 = new ReviewResultVb(rsb.getString("promptMacroMappings")+"2",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptMacroMappings2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptMacroMappings2());
		lResult.add(lpromptMacroMappings2);
		ReviewResultVb lpromptMacroMappings3 = new ReviewResultVb(rsb.getString("promptMacroMappings")+"3",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptMacroMappings3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptMacroMappings3());
		lResult.add(lpromptMacroMappings3);
		ReviewResultVb lpromptMacroMappings4 = new ReviewResultVb(rsb.getString("promptMacroMappings")+"4",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptMacroMappings4(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptMacroMappings4());
		lResult.add(lpromptMacroMappings4);
		ReviewResultVb lpromptMacroMappings5 = new ReviewResultVb(rsb.getString("promptMacroMappings")+"5",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptMacroMappings5(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptMacroMappings5());
		lResult.add(lpromptMacroMappings5);
		ReviewResultVb lpromptMacroMappings6 = new ReviewResultVb(rsb.getString("promptMacroMappings")+"6",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPromptMacroMappings6(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPromptMacroMappings6());
		lResult.add(lpromptMacroMappings6);
		ReviewResultVb lCountryFlag = new ReviewResultVb(rsb.getString("CountryFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getCountryFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getCountryFlag())?"Yes":"No"));
		lResult.add(lCountryFlag);
		ReviewResultVb lLeBookFlag = new ReviewResultVb(rsb.getString("LEBookFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getLeBookFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getLeBookFlag())?"Yes":"No"));
		lResult.add(lLeBookFlag);
		ReviewResultVb lLegalVehiclesFlag = new ReviewResultVb(rsb.getString("LegalVehiclesFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getLegalVehiclesFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getLegalVehiclesFlag())?"Yes":"No"));
		lResult.add(lLegalVehiclesFlag);
		ReviewResultVb lRegionProvinceFlag = new ReviewResultVb(rsb.getString("RegionProvinceFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getRegionProvinceFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getRegionProvinceFlag())?"Yes":"No"));
		lResult.add(lRegionProvinceFlag);
		ReviewResultVb lBusinessGroupFlag = new ReviewResultVb(rsb.getString("BusinessGroupFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getBusinessGroupFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getBusinessGroupFlag())?"Yes":"No"));
		lResult.add(lBusinessGroupFlag);
		ReviewResultVb lProductSuperGroupFlag = new ReviewResultVb(rsb.getString("ProductSuperGroupFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getProductSuperGroupFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getProductSuperGroupFlag())?"Yes":"No"));
		lResult.add(lProductSuperGroupFlag);
		ReviewResultVb lOucAttributeFlag = new ReviewResultVb(rsb.getString("OUCAttributeFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getOucAttributeFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getOucAttributeFlag())?"Yes":"No"));
		lResult.add(lOucAttributeFlag);
		ReviewResultVb lSbuCodeFlag = new ReviewResultVb(rsb.getString("SBUCodeFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getSbuCodeFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getSubCategory())?"Yes":"No"));
		lResult.add(lSbuCodeFlag);
		ReviewResultVb lProductAttributeFlag = new ReviewResultVb(rsb.getString("ProductAttributeFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getProductAttributeFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getProductAttributeFlag())?"Yes":"No"));
		lResult.add(lProductAttributeFlag);
		ReviewResultVb lAccountOfficerFlag = new ReviewResultVb(rsb.getString("AccountOfficerFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getAccountOfficerFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getAccountOfficerFlag())?"Yes":"No"));
		lResult.add(lAccountOfficerFlag);
		ReviewResultVb lSuppressZerosFlag = new ReviewResultVb(rsb.getString("SuppressZerosFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getSupressZeroFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getSupressZeroFlag())?"Yes":"No"));
		lResult.add(lSuppressZerosFlag);
		ReviewResultVb lCaptionCol1Label = new ReviewResultVb(rsb.getString("captionLabel1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCaption1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCaption1());
		lResult.add(lCaptionCol1Label);
		ReviewResultVb lCaptionCol2Label = new ReviewResultVb(rsb.getString("captionLabel2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCaption2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCaption2());
		lResult.add(lCaptionCol2Label);
		ReviewResultVb lCaptionCol3Label = new ReviewResultVb(rsb.getString("captionLabel3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCaption3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCaption3());
		lResult.add(lCaptionCol3Label);
		ReviewResultVb lParameter1 = new ReviewResultVb(rsb.getString("parameter1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getParameter1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getParameter1());
		lResult.add(lParameter1);
		ReviewResultVb lParameter2 = new ReviewResultVb(rsb.getString("parameter2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getParameter2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getParameter2());
		lResult.add(lParameter2);
		ReviewResultVb lParameter3 = new ReviewResultVb(rsb.getString("parameter3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getParameter3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getParameter3());
		lResult.add(lParameter3);
		ReviewResultVb lParameter4 = new ReviewResultVb(rsb.getString("parameter4"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getParameter4(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getParameter4());
		lResult.add(lParameter4);
		ReviewResultVb lParameter5 = new ReviewResultVb(rsb.getString("parameter5"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getParameter5(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getParameter5());
		lResult.add(lParameter5);
		ReviewResultVb lOrientation = new ReviewResultVb(rsb.getString("orientation"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),pendingCollection.get(0).getOrientation()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),approvedCollection.get(0).getOrientation()));
		lResult.add(lOrientation);
		ReviewResultVb lReportType = new ReviewResultVb(rsb.getString("reportType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getReportType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getReportType()));
		lResult.add(lReportType);
		ReviewResultVb lDisplayType = new ReviewResultVb(rsb.getString("displayType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),pendingCollection.get(0).getDisplayType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),approvedCollection.get(0).getDisplayType()));
		lResult.add(lDisplayType);
		
		ReviewResultVb lBurstFlag = new ReviewResultVb(rsb.getString("burstOption"),
				(pendingCollection == null || pendingCollection.isEmpty())?"": ("Y".equalsIgnoreCase(pendingCollection.get(0).getBurstFlag()) ? rsb.getString("yes") : rsb.getString("no")),
				(approvedCollection == null || approvedCollection.isEmpty())?"":("Y".equalsIgnoreCase(approvedCollection.get(0).getBurstFlag()) ? rsb.getString("yes") : rsb.getString("no")) );
		lResult.add(lBurstFlag);		
		
		ReviewResultVb lPdfWidth = new ReviewResultVb(rsb.getString("pdfWidth"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getPdfWidth(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getPdfWidth());
		lResult.add(lPdfWidth);		
		
		ReviewResultVb lPdfHeight = new ReviewResultVb(rsb.getString("pdfHeight"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getPdfHeight(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getPdfHeight());
		lResult.add(lPdfHeight);
		
		ReviewResultVb lErrorCodeStatus = new ReviewResultVb(rsb.getString("status"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getRwStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getRwStatus()));
		lResult.add(lErrorCodeStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}	
	@Override
	protected AbstractDao<ReportsWriterVb> getScreenDao() {
		return reportSuiteDao;
	}

	@Override
	protected void setAtNtValues(ReportsWriterVb object) {
		object.setReportCategoryAt("451");
		object.setSubCategoryAt("453");
		object.setRecordIndicatorNt(7);
		object.setRwStatusNt(1);
	}

	@Override
	protected void setVerifReqDeleteType(ReportsWriterVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("REPORT_SUITE");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	public ReportSuiteDao getReportSuiteDao() {
		return reportSuiteDao;
	}

	public void setReportSuiteDao(ReportSuiteDao reportSuiteDao) {
		this.reportSuiteDao = reportSuiteDao;
	}
	@Override
	protected void doFormateData(ReportsWriterVb vObject){
		if("-1".equalsIgnoreCase(vObject.getDisplayType())){
			vObject.setDisplayType("");
		}
	}	
}
