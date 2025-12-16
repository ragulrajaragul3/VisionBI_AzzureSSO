package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.RelationshipPortfolioDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.PDFExportUtil;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RelationshipPortfolioVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class RelationshipPortfolioWb extends AbstractWorkerBean<CommonVb> {
	private RelationshipPortfolioDao relationshipPortfolioDao; 
	public List getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			
			collTemp = getRelationshipPortfolioDao().getAllActiveAcountOfficers();
			arrListLocal.add(collTemp);
			String currentYear = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
			arrListLocal.add(currentYear);
			String currentMonth = getCommonDao().findVisionVariableValue("CURRENT_MONTH");
			arrListLocal.add(currentMonth);
			String defultCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
			String defultLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(53);
			// Divisional Head
			arrListLocal.add(collTemp);
			String divisionalHead = ((AlphaSubTabVb)collTemp.get(0)).getAlphaSubTab();
			collTemp = getRelationshipPortfolioDao().getDistinctOfCustomesProducts(defultCountry, defultLeBook, divisionalHead, currentYear+currentMonth, null);
			if(collTemp != null && !collTemp.isEmpty()){
				String customerId = ((RelationshipPortfolioVb)collTemp.get(0)).getCutomerId();
				String customerName = ((RelationshipPortfolioVb)collTemp.get(0)).getCustomerName();			
				arrListLocal.add(collTemp);				
				PromptTreeVb promptTreeVb = getRelationshipPortfolioDao().callProcToPopulateData(defultCountry, defultLeBook, currentYear+currentMonth, customerId);
				if("0".equalsIgnoreCase(promptTreeVb.getStatus())){
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					// StackColumn 3D Data
					arrListLocal.add(collTemp);
					collTemp = getRelationshipPortfolioDao().getColumnHeaders(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					String productLevel3 = ((ArrayList<ReportStgVb>)arrListLocal.get(6)).get(0).getCaptionColumn1();//6;
					PromptTreeVb promptTreeVb1 = getRelationshipPortfolioDao().callProcToPopulateProductsData(defultCountry, defultLeBook, currentYear+currentMonth, customerId, productLevel3);
					if("0".equalsIgnoreCase(promptTreeVb1.getStatus())){
						collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb1);
						arrListLocal.add(collTemp);						
					}
					
/*					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);*/
				}
				collTemp = getRelationshipPortfolioDao().getOpportunityDetails(defultCountry, defultLeBook, currentYear+currentMonth, customerName, null);
				arrListLocal.add(collTemp);
/*				collTemp = getRelationshipPortfolioDao().getLatestTransactionActivityData(customerId);
				arrListLocal.add(collTemp);*/				
			}
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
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
	public List getReportDataByAO(AlphaSubTabVb alphaSubTab, AccountOfficersVb accountOfficersVb, String selectYear, String selectMonth){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			String accountOfficer = null;
			if(accountOfficersVb!=null){
				accountOfficer = accountOfficersVb.getAccountOfficer();
			}			
			String defultCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
			String defultLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
			if(selectMonth.length()<2)
				selectMonth = "0"+selectMonth;
			collTemp = getRelationshipPortfolioDao().getDistinctOfCustomesProducts(defultCountry, defultLeBook, alphaSubTab.getAlphaSubTab(), selectYear+selectMonth, accountOfficer);
			if(collTemp != null && !collTemp.isEmpty()){
				String customerId = ((RelationshipPortfolioVb)collTemp.get(0)).getCutomerId();
				String customerName = ((RelationshipPortfolioVb)collTemp.get(0)).getCustomerName();			
				arrListLocal.add(collTemp);				
				PromptTreeVb promptTreeVb = getRelationshipPortfolioDao().callProcToPopulateData(defultCountry, defultLeBook, selectYear+selectMonth, customerId);
				if("0".equalsIgnoreCase(promptTreeVb.getStatus())){
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					collTemp = getRelationshipPortfolioDao().getColumnHeaders(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);

					String productLevel3 = ((ArrayList<ReportStgVb>)arrListLocal.get(2)).get(0).getCaptionColumn1();//6;
					PromptTreeVb promptTreeVb1 = getRelationshipPortfolioDao().callProcToPopulateProductsData(defultCountry, defultLeBook, selectYear+selectMonth, customerId, productLevel3);
					if("0".equalsIgnoreCase(promptTreeVb1.getStatus())){
						collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb1);
						arrListLocal.add(collTemp);						
					}
/*					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);*/
				}
				collTemp = getRelationshipPortfolioDao().getOpportunityDetails(defultCountry, defultLeBook, selectYear+selectMonth, customerName, null);
				arrListLocal.add(collTemp);
/*				collTemp = getRelationshipPortfolioDao().getLatestTransactionActivityData(customerId);
				arrListLocal.add(collTemp);*/
			}
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
		return arrListLocal;
	}
	public List getReportDataByCustomerId(RelationshipPortfolioVb portFolioVb, String selectYear, String selectMonth){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			String defultCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
			String defultLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
			if(selectMonth.length()<2)
				selectMonth = "0"+selectMonth;
			PromptTreeVb promptTreeVb = getRelationshipPortfolioDao().callProcToPopulateData(defultCountry, defultLeBook, selectYear+selectMonth, portFolioVb.getCutomerId());
			if("0".equalsIgnoreCase(promptTreeVb.getStatus())){
				collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
				arrListLocal.add(collTemp);
				
				promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
				collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
				arrListLocal.add(collTemp);
				collTemp = getRelationshipPortfolioDao().getColumnHeaders(promptTreeVb);
				arrListLocal.add(collTemp);
				
				promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
				collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
				arrListLocal.add(collTemp);
				String productLevel3 = ((ArrayList<ReportStgVb>)arrListLocal.get(1)).get(0).getCaptionColumn1();//6;
				PromptTreeVb promptTreeVb1 = getRelationshipPortfolioDao().callProcToPopulateProductsData(defultCountry, defultLeBook, selectYear+selectMonth, portFolioVb.getCutomerId(), productLevel3);
				if("0".equalsIgnoreCase(promptTreeVb1.getStatus())){
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb1);
					arrListLocal.add(collTemp);						
				}					
/*					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);
					
					promptTreeVb.setReportId((Integer.parseInt(promptTreeVb.getReportId())+1)+"");
					collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb);
					arrListLocal.add(collTemp);*/
			}
			collTemp = getRelationshipPortfolioDao().getOpportunityDetails(defultCountry, defultLeBook, selectYear+selectMonth, portFolioVb.getCustomerName(), null);
			arrListLocal.add(collTemp);
/*			collTemp = getRelationshipPortfolioDao().getLatestTransactionActivityData(portFolioVb.getCutomerId());
			arrListLocal.add(collTemp);*/			
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
		return arrListLocal;
	}	
	public List getReportDataByProduct(RelationshipPortfolioVb portFolioVb, String selectYear, String selectMonth, String productLevel3){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ArrayList<RelationshipPortfolioVb> arrListCustomers = new ArrayList<RelationshipPortfolioVb>();
		try{
			String defultCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
			String defultLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
			PromptTreeVb promptTreeVb1 = getRelationshipPortfolioDao().callProcToPopulateProductsData(defultCountry, defultLeBook, selectYear+selectMonth, portFolioVb.getCutomerId(), productLevel3);
			if("0".equalsIgnoreCase(promptTreeVb1.getStatus())){
				collTemp = getRelationshipPortfolioDao().getReportsStgData(promptTreeVb1);
				arrListLocal.add(collTemp);						
			}
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			arrListLocal.add(new ArrayList(0));
			
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
		return arrListLocal;
	}
	public ExceptionCode exportToPdf(String imageData, ReportsWriterVb reportWriterVb){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getRelationshipPortfolioDao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4InteractiveDashboard(imageData, reportWriterVb);
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	
	public RelationshipPortfolioDao getRelationshipPortfolioDao() {
		return relationshipPortfolioDao;
	}
	public void setRelationshipPortfolioDao(
			RelationshipPortfolioDao relationshipPortfolioDao) {
		this.relationshipPortfolioDao = relationshipPortfolioDao;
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
}
