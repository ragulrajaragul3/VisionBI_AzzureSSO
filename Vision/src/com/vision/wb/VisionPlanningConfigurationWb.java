package com.vision.wb;


import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.StringTokenizer;
import java.util.concurrent.CopyOnWriteArrayList;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.BudgetForecastDao;
import com.vision.dao.PlanningLinesDao;
import com.vision.dao.PlanningOucDao;
import com.vision.dao.PlanningTabsDao;
import com.vision.dao.VisionPlanningConfigurationDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.BudgetForecastVb;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.PlanningLinesVb;
import com.vision.vb.PlanningOucVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionPlanningConfigurationVb;

public class VisionPlanningConfigurationWb extends AbstractDynaWorkerBean<VisionPlanningConfigurationVb>{
	private VisionPlanningConfigurationDao visionPlanningConfigurationDao;
	private PlanningLinesDao planningLinesDao;
	private PlanningOucDao planningOucDao;
	private PlanningTabsDao planningTabsDao;
	private BudgetForecastDao budgetForecastDao; 
	public String ServiceName = "Planning Configuration";
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String orderBy = "";
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(173);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(174);
			arrListLocal.add(collTemp);
//			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaSubTabs(10,"A");
		
			List tempList2 = new ArrayList<AlphaSubTabVb>();

			AlphaSubTabVb  alphaSubTabVb = new AlphaSubTabVb(); 
			alphaSubTabVb.setAlphaSubTab("NA");
			alphaSubTabVb.setDescription("Interest Rate");
			tempList2.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setAlphaSubTab("NA");
			alphaSubTabVb.setDescription("Pool Rate");
			tempList2.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setAlphaSubTab("NA");
			alphaSubTabVb.setDescription("Spread");
			tempList2.add(alphaSubTabVb);
			
			arrListLocal.add(collTemp);

			List tempList = new ArrayList<AlphaSubTabVb>();
			tempList = new ArrayList<AlphaSubTabVb>();
			for(int i=1; i<=12; i++){
				alphaSubTabVb = new AlphaSubTabVb();
				if(i == 1 ){alphaSubTabVb.setAlphaSubTab("1");alphaSubTabVb.setDescription("January");}
				if(i == 2 ){alphaSubTabVb.setAlphaSubTab("2");alphaSubTabVb.setDescription("February");}
				if(i == 3 ){alphaSubTabVb.setAlphaSubTab("3");alphaSubTabVb.setDescription("March");}
				if(i == 4 ){alphaSubTabVb.setAlphaSubTab("4");alphaSubTabVb.setDescription("April");}
				if(i == 5 ){alphaSubTabVb.setAlphaSubTab("5");alphaSubTabVb.setDescription("May");}
				if(i == 6 ){alphaSubTabVb.setAlphaSubTab("6");alphaSubTabVb.setDescription("June");}
				if(i == 7 ){alphaSubTabVb.setAlphaSubTab("7");alphaSubTabVb.setDescription("July");}
				if(i == 8 ){alphaSubTabVb.setAlphaSubTab("8");alphaSubTabVb.setDescription("August");}
				if(i == 9 ){alphaSubTabVb.setAlphaSubTab("9");alphaSubTabVb.setDescription("September");}
				if(i == 10){alphaSubTabVb.setAlphaSubTab("10");alphaSubTabVb.setDescription("October");}
				if(i == 11){alphaSubTabVb.setAlphaSubTab("11");alphaSubTabVb.setDescription("November");}
				if(i == 12){alphaSubTabVb.setAlphaSubTab("12");alphaSubTabVb.setDescription("December");}
				tempList.add(alphaSubTabVb);
			}
			arrListLocal.add(tempList);
			String value = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
			arrListLocal.add(value);
			List tempList1 = new ArrayList<AlphaSubTabVb>();
			List<MrlAttributeLevelsVb> list = getVisionPlanningConfigurationDao().getMrlAttrLevel();
			for(MrlAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getMrlAttributeLevel());
				vObject.setDescription(lObject.getMrlAttributeLevel()+" - "+lObject.getMrlAttributeLevelDesc());
				tempList1.add(vObject);
			}
			arrListLocal.add(tempList1);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(201);
			arrListLocal.add(collTemp);			
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(203);
			arrListLocal.add(collTemp);			
			collTemp = getNumSubTabDao().findNumSubTabsByNumSubTabs(36,100);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("VISION_PLANNING");
			arrListLocal.add(collTemp);
			List<PromptIdsVb> list1 = getBudgetForecastDao().getOucOrder();
			if(!list1.isEmpty())
				orderBy = list1.get(0).getSortStr();
			BudgetForecastVb budgetForecastVb = getVisionPlanningConfigurationDao().callProcTopopulateOUCData();
			if(budgetForecastVb == null || "1".equalsIgnoreCase(budgetForecastVb.getOucStatus())){
				//return error.
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				throw new RuntimeCustomException(exceptionCode);
			}
			List<BudgetForecastVb> lResult = getBudgetForecastDao().getDataForTree(budgetForecastVb, orderBy);
			if(lResult != null && !lResult.isEmpty()){
				for(BudgetForecastVb budgetF:lResult){
					getBudgetForecastDao().fetchMakerVerifierNames(budgetF);
				}
			}
			collTemp = createParentChildRelations(lResult, budgetForecastVb);
			//Get the sub tree from the filter string if filter string is not null.
			if(ValidationUtil.isValid(budgetForecastVb.getOucAttr())){
				collTemp = getSubTreeFrom(budgetForecastVb.getOucAttr(), lResult);
			}
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumSubTabs(203,4);
			arrListLocal.add(collTemp);	
			arrListLocal.add(tempList2);
			getVisionPlanningConfigurationDao().deletePromptStgData(budgetForecastVb.getVisionId());
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	public ArrayList getErrorPageLoadValues(VisionPlanningConfigurationVb dObj){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			ExceptionCode eCode = getQueryResultsForErrors(dObj); 
			arrListLocal.add(eCode);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResultsForErrors(VisionPlanningConfigurationVb dobj){
		setVerifReqDeleteType(dobj);
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		dobj.setSessionId("SC"+currentUserId);
		List<VisionPlanningConfigurationVb> collTemp = getVisionPlanningConfigurationDao().getQueryResultsForPlanConfigErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Planning Configuration", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Planning Configuration", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected void setVerifReqDeleteType(VisionPlanningConfigurationVb vObject){
		vObject.setStaticDelete(true);
		vObject.setVerificationRequired(true);
/*		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("VISION_PLANNING");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());*/
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<VisionPlanningConfigurationVb> approvedCollection, List<VisionPlanningConfigurationVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lDataSource = new ReviewResultVb(rsb.getString("dataSource"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getDataSource()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getDataSource()));
		lResult.add(lDataSource);
		ReviewResultVb lStartYear = new ReviewResultVb(rsb.getString("startYear"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getStartYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getStartYear()));
		lResult.add(lStartYear);
		ReviewResultVb lStartMonth = new ReviewResultVb(rsb.getString("startMonth"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getStartMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getStartMonth()));
		lResult.add(lStartMonth);
		ReviewResultVb lEndYear = new ReviewResultVb(rsb.getString("endYear"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getEndYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getEndYear()));
		lResult.add(lEndYear);
		ReviewResultVb lEndMonth = new ReviewResultVb(rsb.getString("endMonth"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getEndMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getEndMonth()));
		lResult.add(lEndMonth);
		ReviewResultVb lPlanningConfigStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getVpStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getVpStatus()));
		lResult.add(lPlanningConfigStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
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
	public List<ReviewResultVb> transformToPlanTabsReviewResults(List<PlanningTabsVb> approvedCollection, List<PlanningTabsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null && !pendingCollection.isEmpty())
			getPlanningTabsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null && !approvedCollection.isEmpty())
			getPlanningTabsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lDataSource = new ReviewResultVb(rsb.getString("dataSource"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getDataSource()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getDataSource()));
		lResult.add(lDataSource);
		ReviewResultVb lTabSeq = new ReviewResultVb(rsb.getString("tabSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getTabSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getTabSequence()));
		lResult.add(lTabSeq);		
		ReviewResultVb lCaption = new ReviewResultVb(rsb.getString("caption"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getCaption()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getCaption()));
		lResult.add(lCaption);		
		ReviewResultVb lTemplate = new ReviewResultVb(rsb.getString("template"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),pendingCollection.get(0).getTemplate()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),approvedCollection.get(0).getTemplate()));
		lResult.add(lTemplate);
		ReviewResultVb lIntRate = new ReviewResultVb(rsb.getString("interestRate"),"Y".equalsIgnoreCase(pendingCollection.get(0).getInterestRateFlag())?"Yes":"No",
				"Y".equalsIgnoreCase(approvedCollection.get(0).getInterestRateFlag())?"Yes":"No");
		lResult.add(lIntRate);
		ReviewResultVb lPoolRate = new ReviewResultVb(rsb.getString("poolRate"),"Y".equalsIgnoreCase(pendingCollection.get(0).getPoolRateFlag())?"Yes":"No",
				"Y".equalsIgnoreCase(approvedCollection.get(0).getPoolRateFlag())?"Yes":"No");
		lResult.add(lPoolRate);
		ReviewResultVb lSpread = new ReviewResultVb(rsb.getString("spread"),"Y".equalsIgnoreCase(pendingCollection.get(0).getSpreadFlag())?"Yes":"No",
				"Y".equalsIgnoreCase(approvedCollection.get(0).getSpreadFlag())?"Yes":"No");
		lResult.add(lSpread);
		ReviewResultVb lMrlBalStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(9),pendingCollection.get(0).getPtStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(9),approvedCollection.get(0).getPtStatus()));
		lResult.add(lMrlBalStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(10),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(10),approvedCollection.get(0).getRecordIndicator()));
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
	protected void setAtNtValues(VisionPlanningConfigurationVb vObject){
		vObject.setRecordIndicatorNt(174);
		vObject.setVpStatusNt(173);
		vObject.setDataSourceAt(10);
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		vObject.setSessionId("SC"+currentUserId);
		for(PlanningTabsVb planTabVb: vObject.getPlanningTabsList()){
			if("".equalsIgnoreCase(planTabVb.getTabSequence())) continue;
			if("".equalsIgnoreCase(planTabVb.getInterestRateFlag())) planTabVb.setInterestRateFlag("N");
			if("".equalsIgnoreCase(planTabVb.getPoolRateFlag())) planTabVb.setPoolRateFlag("N");
			if("".equalsIgnoreCase(planTabVb.getSpreadFlag())) planTabVb.setSpreadFlag("N");
			planTabVb.setPtStatusNt(1);
			planTabVb.setDataSourceAt(10);
			planTabVb.setRecordIndicatorNt(7);
			planTabVb.setPlanningBalTypeNt(203);
			planTabVb.setTemplateNt(203);
			for(PlanningLinesVb planLineVb: planTabVb.getMrlLinesAC()){
				planLineVb.setPlStatusNt(1);
				planLineVb.setRecordIndicatorNt(7);
				planLineVb.setDataSourceAt(10);
			}			
		}
		for(PlanningOucVb planOucVb:vObject.getPlanningOucList()){
			planOucVb.setPoStatusNt(1);
			planOucVb.setDataSourceAt(10);
			planOucVb.setRecordIndicatorNt(7);
			planOucVb.setPlanningStatusNt(202);
//			if(planOucVb.getPlanningStatus()==0)
//				planOucVb.setPlanningStatus(10);
		}
	}
	public VisionPlanningConfigurationDao getVisionPlanningConfigurationDao() {
		return visionPlanningConfigurationDao;
	}
	public void setVisionPlanningConfigurationDao(VisionPlanningConfigurationDao visionPlanningConfigurationDao) {
		this.visionPlanningConfigurationDao = visionPlanningConfigurationDao;
	}
	@Override
	protected AbstractDao<VisionPlanningConfigurationVb> getScreenDao() {
		return visionPlanningConfigurationDao;
	}
	private List<BudgetForecastVb> createParentChildRelations(List<BudgetForecastVb> budgetForecasts, BudgetForecastVb budgetForecastVb) {
        DeepCopy<BudgetForecastVb> deepCopy = new DeepCopy<BudgetForecastVb>();
        List<BudgetForecastVb> lResult = new ArrayList<BudgetForecastVb>(0);
        List<BudgetForecastVb> legalTreeListCopy = new CopyOnWriteArrayList<BudgetForecastVb>(deepCopy.copyCollection(budgetForecasts));
        //Top Roots are added.
        for(BudgetForecastVb legalVb:legalTreeListCopy){
              if(legalVb.getField1().equalsIgnoreCase(legalVb.getField3())){
                    lResult.add(legalVb);
                    legalTreeListCopy.remove(legalVb);
              }
        }
        //For each top node add all child's and to that child's add sub child's recursively.
        for(BudgetForecastVb legalVb:lResult){
              addChilds(legalVb,legalTreeListCopy);
        }
        if(ValidationUtil.isValid(budgetForecastVb.getOucAttr())){
			lResult = getSubTreeFrom(budgetForecastVb.getOucAttr(), lResult);
		}
        //set the empty lists to null. this is required for UI to display the leaf nodes properly.
        nullifyEmptyList(lResult);
        return lResult;
    }
	private List<BudgetForecastVb> getSubTreeFrom(String filterString, List<BudgetForecastVb> result) {
		List<BudgetForecastVb> lResult = new ArrayList<BudgetForecastVb>(0);
		for(BudgetForecastVb promptTreeVb:result){
			if(promptTreeVb.getField1().equalsIgnoreCase(filterString)){
				lResult.add(promptTreeVb);
				return lResult;
			}else if(promptTreeVb.getChildren() != null){
				lResult = getSubTreeFrom(filterString, promptTreeVb.getChildren());
				if(lResult != null && !lResult.isEmpty()) return lResult;
			}
		}
		return lResult;
	}
    private void addChilds(BudgetForecastVb vObject, List<BudgetForecastVb> legalTreeListCopy) {
        for(BudgetForecastVb legalTreeVb:legalTreeListCopy){
              if(vObject.getField1().equalsIgnoreCase(legalTreeVb.getField3())){
                    if(vObject.getChildren() == null){
                          vObject.setChildren(new ArrayList<BudgetForecastVb>(0));
                    }
                    vObject.getChildren().add(legalTreeVb);
                    addChilds(legalTreeVb, legalTreeListCopy);
              }
        }
    }
  
    private void nullifyEmptyList(List<BudgetForecastVb> lResult){
        for(BudgetForecastVb legalTreeVb:lResult){
              if(legalTreeVb.getChildren() != null){
                    nullifyEmptyList(legalTreeVb.getChildren());
              }
              if(legalTreeVb.getChildren() != null && legalTreeVb.getChildren().isEmpty()){
                  legalTreeVb.setChildren(null);
              }
        }
    }

    public BudgetForecastDao getBudgetForecastDao() {
		return budgetForecastDao;
	}

	public void setBudgetForecastDao(BudgetForecastDao budgetForecastDao) {
		this.budgetForecastDao = budgetForecastDao;
	}

	@Override
	public ExceptionCode getQueryResults(VisionPlanningConfigurationVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<VisionPlanningConfigurationVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,0);
		if (collTemp.size() == 0){
			vObject.setReviewEnable(false);
		}
		collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			VisionPlanningConfigurationVb vObjectTemp = collTemp.get(0);
			vObject.setMaker(SessionContextHolder.getContext().getVisionId());
			vObjectTemp.setCountOfUnauthorizedTabs(getPlanningTabsDao().selectPendingRecordByPatent(vObject));
			vObjectTemp.setCountOfUnauthorizedLine(getPlanningLinesDao().selectPendingRecordByPatent(vObject));
			vObjectTemp.setCountOfUnauthorizedOuc(getPlanningOucDao().selectPendingRecordByPatent(vObject));
			vObjectTemp.setReviewEnable(vObject.isReviewEnable());
			PlanningTabsVb planningTabVb = new PlanningTabsVb();
			planningTabVb.setYear(vObject.getYear());
			planningTabVb.setDataSource(vObject.getDataSource());
			planningTabVb.setVerificationRequired(vObject.isVerificationRequired());
			List<PlanningTabsVb> planningTabs = getPlanningTabsDao().getQueryResults(planningTabVb,1);
			if(planningTabs !=null && planningTabs.size()>0){
				for(PlanningTabsVb tempTabVb: planningTabs){
					PlanningLinesVb planningLineVb = new PlanningLinesVb();
					planningLineVb.setYear(tempTabVb.getYear());
					planningLineVb.setDataSource(tempTabVb.getDataSource());
					planningLineVb.setTabSequence(tempTabVb.getTabSequence());
					planningLineVb.setVerificationRequired(vObject.isVerificationRequired());
					List<PlanningLinesVb> planningLinesList = getPlanningLinesDao().getQueryResultsByParent(planningLineVb, 1);
					if(planningLinesList.size()==0)
						planningLinesList = getPlanningLinesDao().getQueryResultsByParent(planningLineVb, 0);
					if(planningLinesList!=null && planningLinesList.size()>0){
						tempTabVb.setMrlLineSelected(true);
						tempTabVb.setMrlLinesAC(planningLinesList);
					}
					// setting the Bal Type
					StringTokenizer tokSequenceBalType = new StringTokenizer(tempTabVb.getPlanningBalType(), ",");
					int currentTokenIdx = 1;
					ArrayList<NumSubTabVb> balTypeAc = new ArrayList<NumSubTabVb>();
					while (tokSequenceBalType.hasMoreTokens()){
						NumSubTabVb numSubTabVb = new NumSubTabVb();
						String strToken = tokSequenceBalType.nextToken();
						numSubTabVb.setNumSubTab(Integer.parseInt(strToken));
						currentTokenIdx++;
						balTypeAc.add(numSubTabVb);
					}
					tempTabVb.setBalTypeSelected(true);
					tempTabVb.setBalTypesAC(balTypeAc);
					
					// setting the Ouc Types
					StringTokenizer tokSequenceOucType = new StringTokenizer(tempTabVb.getOucType(), ",");
					int currentTokenIdx1 = 1;
					ArrayList<NumSubTabVb> oucTypeAc = new ArrayList<NumSubTabVb>();
					while (tokSequenceOucType.hasMoreTokens()){
						NumSubTabVb numSubTabVb = new NumSubTabVb();
						String strToken = tokSequenceOucType.nextToken();
						numSubTabVb.setNumSubTab(Integer.parseInt(strToken));
						currentTokenIdx1++;
						oucTypeAc.add(numSubTabVb);
					}
					tempTabVb.setOucTypeSelected(true);
					tempTabVb.setOucTypesAC(oucTypeAc);					
				}
			}
			PlanningOucVb planningOucVb = new PlanningOucVb();
			planningOucVb.setYear(vObject.getYear()); 
			planningOucVb.setDataSource(vObject.getDataSource());
			planningOucVb.setVerificationRequired(vObject.isVerificationRequired());
			List<PlanningOucVb> planningOucList = null;
			planningOucList = getPlanningOucDao().getQueryResult(planningOucVb,1);
			if(planningOucList!=null && planningOucList.size()==0)
				planningOucList = getPlanningOucDao().getQueryResult(planningOucVb,0);
			for(PlanningOucVb vObj: planningOucList)vObj.setChecked(true);
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			vObjectTemp.setPlanningTabsList(planningTabs);
			vObjectTemp.setPlanningOucList(planningOucList);
			doSetDesctiptionsAfterQuery(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			return exceptionCode;
		}
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode insertRecord(VisionPlanningConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<VisionPlanningConfigurationVb> deepCopy = new DeepCopy<VisionPlanningConfigurationVb>();
		VisionPlanningConfigurationVb clonedObject = null;
		try
		{
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vObject.setSessionId("SC"+currentUserId);
			vObject.setVisionId(""+currentUserId);
			vObject.setCurrentOps("Add");
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			vObject = getVisionPlanningConfigurationDao().callProcedureValidation(vObject);
			if(vObject.getProStatus().equalsIgnoreCase("1"))
            {
				getErrorPageLoadValues(vObject);
				vObject.setRecordIndicator(1);
				vObject.setVpStatus(20);
            }else if(vObject.getProStatus().equalsIgnoreCase("0")){
            	vObject.setRecordIndicator(1);
            	vObject.setVpStatus(30);
            }else{
            	vObject.setRecordIndicator(1);
            	vObject.setVpStatus(10);
            }
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doInsertApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObject);
			}
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(vObject.getPlanningTabsList());
			arrListLocal.add(vObject.getPlanningOucList());
			getVisionPlanningConfigurationDao().doDeleteUplRecords(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(clonedObject.getPlanningTabsList());
			arrListLocal.add(clonedObject.getPlanningOucList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}
	}	
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(VisionPlanningConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<VisionPlanningConfigurationVb> deepCopy = new DeepCopy<VisionPlanningConfigurationVb>();
		VisionPlanningConfigurationVb clonedObject = null;
		try{
			
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vObject.setSessionId("SC"+currentUserId);
			vObject.setVisionId(""+currentUserId);
			vObject.setCurrentOps("Modify");
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			vObject = getVisionPlanningConfigurationDao().callProcedureValidation(vObject);
			if(vObject.getProStatus().equalsIgnoreCase("1"))
            {
				getErrorPageLoadValues(vObject);
				vObject.setRecordIndicator(1);
				vObject.setVpStatus(20);
            }else if(vObject.getProStatus().equalsIgnoreCase("0")){
            	vObject.setRecordIndicator(1);
            	vObject.setVpStatus(30);
            }else{
            	vObject.setRecordIndicator(1);
            	vObject.setVpStatus(10);
            }
			exceptionCode = getScreenDao().doUpdateRecord(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(vObject.getPlanningTabsList());
			arrListLocal.add(vObject.getPlanningOucList());
			getVisionPlanningConfigurationDao().doDeleteUplRecords(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(clonedObject.getPlanningTabsList());
			arrListLocal.add(clonedObject.getPlanningOucList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(VisionPlanningConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<VisionPlanningConfigurationVb> deepCopy = new DeepCopy<VisionPlanningConfigurationVb>();
		VisionPlanningConfigurationVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(vObject.getPlanningTabsList());
			arrListLocal.add(vObject.getPlanningOucList());
			exceptionCode.setRequest(arrListLocal);
			getScreenDao().fetchMakerVerifierNames(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(clonedObject.getPlanningTabsList());
			arrListLocal.add(clonedObject.getPlanningOucList());
			exceptionCode.setRequest(arrListLocal);			
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(VisionPlanningConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<VisionPlanningConfigurationVb> deepCopy = new DeepCopy<VisionPlanningConfigurationVb>();
		VisionPlanningConfigurationVb clonedObject = null;
		try{
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vObject.setSessionId("SC"+currentUserId);
			vObject.setVisionId(""+currentUserId);
			vObject.setVerifier(currentUserId);
			vObject.setCurrentOps("Approve");
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = doValidate(vObject);
			vObject = getVisionPlanningConfigurationDao().callProcedureValidation(vObject);
			if(!vObject.getProStatus().equalsIgnoreCase("0") )
            {
				vObject.setVpStatus(20); 
				exceptionCode = CommonUtils.getResultObject(ServiceName, Constants.VALIDATION_ERRORS_FOUND, "Approve", "");
				 exceptionCode.setOtherInfo(vObject); 
				return exceptionCode;
            }
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(vObject.getPlanningTabsList());
			arrListLocal.add(vObject.getPlanningOucList());
			getVisionPlanningConfigurationDao().doDeleteUplRecords(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(clonedObject.getPlanningTabsList());
			arrListLocal.add(clonedObject.getPlanningOucList());
			exceptionCode.setRequest(arrListLocal);			
			return exceptionCode;
		}
	}
	public ExceptionCode validate(VisionPlanningConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<VisionPlanningConfigurationVb> deepCopy = new DeepCopy<VisionPlanningConfigurationVb>();
		VisionPlanningConfigurationVb clonedObject = null;
		try{
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vObject.setSessionId("SC"+currentUserId);
			vObject.setVisionId(""+currentUserId);
			vObject.setCurrentOps("Validate");
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			vObject = getVisionPlanningConfigurationDao().callProcedureValidation(vObject);
			if(vObject.getProStatus().equalsIgnoreCase("1"))
           {
				vObject.setRecordIndicator(1);
				vObject.setVpStatus(20);
				exceptionCode = getVisionPlanningConfigurationDao().doUpdateStatus(vObject);
				exceptionCode = CommonUtils.getResultObject(ServiceName, Constants.VALIDATION_ERRORS_FOUND, "Validate", "");
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else if(vObject.getProStatus().equalsIgnoreCase("0")){
            	vObject.setRecordIndicator(1);
            	vObject.setVpStatus(30);
            }else{
            	vObject.setRecordIndicator(1);
            	vObject.setVpStatus(10);
            }
			getVisionPlanningConfigurationDao().doDeleteUplRecords(vObject);
			exceptionCode = getVisionPlanningConfigurationDao().doUpdateStatus(vObject);
			exceptionCode.setOtherInfo(vObject);
			if(ValidationUtil.isValid(exceptionCode.getErrorMsg()) && exceptionCode.getErrorMsg().contains("Modify"))
				exceptionCode.setErrorMsg(exceptionCode.getErrorMsg().replaceAll("Modify", "Validate"));
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}

	/**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode deleteRecord(VisionPlanningConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<VisionPlanningConfigurationVb> deepCopy = new DeepCopy<VisionPlanningConfigurationVb>();
		VisionPlanningConfigurationVb clonedObject = null;
		try{
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vObject.setSessionId("SC"+currentUserId);
			vObject.setCurrentOps("Delete");
			vObject.setMaker(currentUserId);
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(vObject.getPlanningTabsList());
			arrListLocal.add(vObject.getPlanningOucList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(clonedObject.getPlanningTabsList());
			arrListLocal.add(clonedObject.getPlanningOucList());
			exceptionCode.setRequest(arrListLocal);			
			return exceptionCode;
		}
	}
	@Override
	protected ExceptionCode doValidate(VisionPlanningConfigurationVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getVisionPlanningConfigurationDao().doDeleteUplRecords(vObject);
			exceptionCode = getVisionPlanningConfigurationDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getVisionPlanningConfigurationDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getVisionPlanningConfigurationDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}
	public ArrayList reviewRecord(VisionPlanningConfigurationVb vObject){
		try{
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			List<VisionPlanningConfigurationVb> approvedCollection = getScreenDao().getQueryResultsForReview(vObject,0);
			List<VisionPlanningConfigurationVb> pendingCollection = getScreenDao().getQueryResultsForReview(vObject,1);
			arrListLocal.add(transformToReviewResults(approvedCollection,pendingCollection));
			List<PlanningOucVb> pendingList = getPlanningOucDao().getReviewResultsFor(vObject, 1);
			arrListLocal.add(pendingList);
			List<PlanningOucVb> approveList = getPlanningOucDao().getReviewResultsFor(vObject, 0);
			arrListLocal.add(approveList);
			return arrListLocal;
		}catch(Exception ex){
			return null;
		}
	}
	public ArrayList reviewRecordPlanTabs(PlanningTabsVb vObject){
		try{
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			List<PlanningTabsVb> approvedCollection = getPlanningTabsDao().getQueryResultsForReview(vObject,0);
			List<PlanningTabsVb> pendingCollection = getPlanningTabsDao().getQueryResultsForReview(vObject,1);
			arrListLocal.add(transformToPlanTabsReviewResults(approvedCollection,pendingCollection));

			List<PlanningLinesVb> approvedCollection1 = getPlanningLinesDao().getReviewResults(vObject,0);
			List<PlanningLinesVb> pendingCollection1 = getPlanningLinesDao().getReviewResults(vObject,1);
			List<List<PlanningLinesVb>> tempCList = new ArrayList<List<PlanningLinesVb>>();
			tempCList.add(approvedCollection1);
			tempCList.add(pendingCollection1);
			arrListLocal.add(tempCList);
			
			List<NumSubTabVb> approvedCollection2 = getPlanningTabsDao().getReviewResultsOucTypesBalTypes(approvedCollection.get(0).getOucType(),36);
			List<NumSubTabVb> pendingCollection2 = getPlanningTabsDao().getReviewResultsOucTypesBalTypes(pendingCollection.get(0).getOucType(),36);
			List<List<NumSubTabVb>> tempCList1 = new ArrayList<List<NumSubTabVb>>();
			tempCList1.add(approvedCollection2);
			tempCList1.add(pendingCollection2);
			arrListLocal.add(tempCList1);
			
			List<NumSubTabVb> approvedCollection3 = getPlanningTabsDao().getReviewResultsOucTypesBalTypes(approvedCollection.get(0).getPlanningBalType(),203);
			List<NumSubTabVb> pendingCollection3 = getPlanningTabsDao().getReviewResultsOucTypesBalTypes(pendingCollection.get(0).getPlanningBalType(),203);
			List<List<NumSubTabVb>> tempCList3 = new ArrayList<List<NumSubTabVb>>();
			tempCList3.add(approvedCollection3);
			tempCList3.add(pendingCollection3);
			arrListLocal.add(tempCList3);
			
			return arrListLocal;			
		}catch(Exception ex){
			return null;
		}
	}
	public PlanningLinesDao getPlanningLinesDao() {
		return planningLinesDao;
	}

	public void setPlanningLinesDao(PlanningLinesDao planningLinesDao) {
		this.planningLinesDao = planningLinesDao;
	}

	public PlanningOucDao getPlanningOucDao() {
		return planningOucDao;
	}

	public void setPlanningOucDao(PlanningOucDao planningOucDao) {
		this.planningOucDao = planningOucDao;
	}

	public PlanningTabsDao getPlanningTabsDao() {
		return planningTabsDao;
	}

	public void setPlanningTabsDao(PlanningTabsDao planningTabsDao) {
		this.planningTabsDao = planningTabsDao;
	}
}