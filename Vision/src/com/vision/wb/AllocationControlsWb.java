package com.vision.wb;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationControlsDao;
import com.vision.dao.AllocationDataSetsDao;
import com.vision.dao.AllocationLinesDao;
import com.vision.dao.AllocationOucsDao;
import com.vision.dao.AllocationProductsDao;
import com.vision.dao.AllocationSbusDao;
import com.vision.dao.MrlAttributeLevelsDao;
import com.vision.dao.OucAttributeLevelsDao;
import com.vision.dao.ProductAttributeLevelsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationDataSetsVb;
import com.vision.vb.AllocationLinesVb;
import com.vision.vb.AllocationOucsVb;
import com.vision.vb.AllocationProdcutsVb;
import com.vision.vb.AllocationSbusVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ReviewResultVb;

public class AllocationControlsWb extends AbstractWorkerBean<AllocationControlsVb>{
	private AllocationControlsDao allocationControlsDao;
	private AllocationOucsDao allocationOucsDao;
	private AllocationProductsDao allocationProductsDao;
	private AllocationLinesDao allocationLinesDao;
	private AllocationDataSetsDao allocationDataSetsDao;
	private ProductAttributeLevelsDao productAttributeLevelsDao; 
	private OucAttributeLevelsDao oucAttributeLevelsDao;
	private MrlAttributeLevelsDao mrlAttributeLevelsDao;
	private AllocationSbusDao allocationSbusDao;
	public static Logger logger = Logger.getLogger(AllocationControlsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(151);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(351);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(352);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(24, new int[]{1,2,3,4,11,12,14});
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<ProductAttributeLevelsVb> listProduct = getProductAttributeLevelsDao().getProductAttributeLevels();
			for(ProductAttributeLevelsVb lObject : listProduct){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getProductAttributeLevel());
				vObject.setDescription(lObject.getProductAttributeLevel()+" - "+lObject.getProductAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			tempList = new ArrayList<AlphaSubTabVb>();
			List<OucAttributeLevelsVb> listOuc = getOucAttributeLevelsDao().getOucAttributeLevels();
			for(OucAttributeLevelsVb lObject : listOuc){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getOucAttributeLevel());
				vObject.setDescription(lObject.getOucAttributeLevel()+" - "+lObject.getOucAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			tempList = new ArrayList<AlphaSubTabVb>();
			List<MrlAttributeLevelsVb> listMrlLevel = getMrlAttributeLevelsDao().getMrlAttributeLevels();
			for(MrlAttributeLevelsVb lObject : listMrlLevel){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getMrlAttributeLevel());
				vObject.setDescription(lObject.getMrlAttributeLevel()+" - "+lObject.getMrlAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			tempList = new ArrayList<AlphaSubTabVb>();
			for(int j =1;j<=12; j++){
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				if(j == 1){alphaSubTabVb.setAlphaSubTab("1");alphaSubTabVb.setDescription("January");}
				if(j == 2 ){alphaSubTabVb.setAlphaSubTab("2");alphaSubTabVb.setDescription("February");}
				if(j == 3 ){alphaSubTabVb.setAlphaSubTab("3");alphaSubTabVb.setDescription("March");}
				if(j == 4 ){alphaSubTabVb.setAlphaSubTab("4");alphaSubTabVb.setDescription("April");}
				if(j == 5 ){alphaSubTabVb.setAlphaSubTab("5");alphaSubTabVb.setDescription("May");}
				if(j == 6 ){alphaSubTabVb.setAlphaSubTab("6");alphaSubTabVb.setDescription("June");}
				if(j == 7 ){alphaSubTabVb.setAlphaSubTab("7");alphaSubTabVb.setDescription("July");}
				if(j == 8 ){alphaSubTabVb.setAlphaSubTab("8");alphaSubTabVb.setDescription("August");}
				if(j == 9 ){alphaSubTabVb.setAlphaSubTab("9");alphaSubTabVb.setDescription("September");}
				if(j == 10){alphaSubTabVb.setAlphaSubTab("10");alphaSubTabVb.setDescription("October");}
				if(j == 11){alphaSubTabVb.setAlphaSubTab("11");alphaSubTabVb.setDescription("November");}
				if(j == 12){alphaSubTabVb.setAlphaSubTab("12");alphaSubTabVb.setDescription("December");}
				tempList.add(alphaSubTabVb);
			}
			arrListLocal.add(tempList);
			tempList = new ArrayList<AlphaSubTabVb>();
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(24, new int[]{1,2,3,4,11,12,14,15,16});
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_CONTROLS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public AllocationControlsDao getAllocationControlsDao() {
		return allocationControlsDao;
	}

	public void setAllocationControlsDao(AllocationControlsDao allocationControlsDao) {
		this.allocationControlsDao = allocationControlsDao;
	}

	@Override
	protected AbstractDao<AllocationControlsVb> getScreenDao() {
		return allocationControlsDao;
	}

	@Override
	protected void setAtNtValues(AllocationControlsVb object) {
		object.setAllocationControlStatusNt(1);
		object.setRecordIndicatorNt(7);
		object.setAllocationTypeNt(151);
		object.setAllocationFrequencyAt(351);
		object.setBalTypeNt(24);
		object.setRecoveryVisionSbuAt(3);
		object.setAllocationMethodAt(352);
		if("-1".equalsIgnoreCase(object.getRecoveryVisionSbu())) object.setRecoveryVisionSbu("NA");
		for(AllocationOucsVb oucsVb:object.getAllocationOucList()){
			oucsVb.setAllocationOucStatusNt(1);
			oucsVb.setRecordIndicatorNt(7);
		}
		for(AllocationSbusVb sbusVb:object.getAllocationSbuList()){
			if("-1".equalsIgnoreCase(sbusVb.getVisionSbu())) sbusVb.setVisionSbu("NA");
			sbusVb.setVisionSbuAt(3);
			sbusVb.setAllocationSbuStatusNt(1);
			sbusVb.setRecordIndicatorNt(7);
		}
		for(AllocationProdcutsVb prodcutsVb : object.getAllocationProdList()){
			prodcutsVb.setAllocationProductStatusNt(1);
			prodcutsVb.setRecordIndicatorNt(7);
		}
		for(AllocationLinesVb linesVb:object.getAllocationLineList()){
			linesVb.setAllocationMrlStatusNt(1);
			linesVb.setRecordIndicatorNt(7);
			linesVb.setBalTypeNt(24);
		}
		for(AllocationDataSetsVb dataSetsVb:object.getAllocationDatSetList()){
			dataSetsVb.setDataSourceAt(10);
			dataSetsVb.setDataSetsStatusNt(1);
			dataSetsVb.setRecordIndicatorNt(7);
		}
		
	}
	public void clearSessionValues(){
		clearDataFromPgnForUser();
	}
	@Override
	protected void setVerifReqDeleteType(AllocationControlsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_CONTROLS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AllocationControlsVb> approvedCollection, List<AllocationControlsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb(rsb.getString("allocationSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);
		ReviewResultVb lAllocationDescription = new ReviewResultVb(rsb.getString("allocationDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAllocationDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAllocationDescription());
		lResult.add(lAllocationDescription);
		ReviewResultVb lAllocationType = new ReviewResultVb(rsb.getString("allocationType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getAllocationType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getAllocationType()));
		lResult.add(lAllocationType);
		ReviewResultVb lStartMonth = new ReviewResultVb(rsb.getString("startMonth"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(10),pendingCollection.get(0).getStartMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(10),approvedCollection.get(0).getStartMonth()));
		lResult.add(lStartMonth);
		ReviewResultVb lEndMonth = new ReviewResultVb(rsb.getString("endMonth"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(10),pendingCollection.get(0).getEndMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(10),approvedCollection.get(0).getEndMonth()));
		lResult.add(lEndMonth);		
		ReviewResultVb lAllocationFreq = new ReviewResultVb(rsb.getString("allocationFrequency"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getAllocationFrequency()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getAllocationFrequency()));
		lResult.add(lAllocationFreq);
		ReviewResultVb lAllocationPercentage = new ReviewResultVb(rsb.getString("allocationPercentage"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAllocationPercentage(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAllocationPercentage());
		lResult.add(lAllocationPercentage);
		ReviewResultVb lRecoveryOuc = new ReviewResultVb(rsb.getString("recoveryOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRecoveryOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRecoveryOuc());
		lResult.add(lRecoveryOuc);
		ReviewResultVb lRecoverySbu = new ReviewResultVb(rsb.getString("recoverySBU"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(11),pendingCollection.get(0).getRecoveryVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(11),approvedCollection.get(0).getRecoveryVisionSbu()));
		lResult.add(lRecoverySbu);
		ReviewResultVb lRecoveryMrlLine = new ReviewResultVb(rsb.getString("recoveryMRLLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRecoveryMrlLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRecoveryMrlLine());
		lResult.add(lRecoveryMrlLine);
		ReviewResultVb lRecoveryProduct = new ReviewResultVb(rsb.getString("recoveryProduct"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRecoveryProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRecoveryProduct());
		lResult.add(lRecoveryProduct);
		ReviewResultVb lReceiverMrlLine = new ReviewResultVb(rsb.getString("receiverMRLLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiverMrlLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiverMrlLine());
		lResult.add(lReceiverMrlLine);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lLegalVehicle = new ReviewResultVb(rsb.getString("legalVehicle"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
		lResult.add(lLegalVehicle);
		ReviewResultVb lMgtReference = new ReviewResultVb(rsb.getString("mgtReference"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtReference()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtReference()));
		lResult.add(lMgtReference);
		ReviewResultVb lAllocationMethod = new ReviewResultVb(rsb.getString("allocationMethod"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getAllocationMethod()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getAllocationMethod()));
		lResult.add(lAllocationMethod);
		ReviewResultVb lkeyId = new ReviewResultVb(rsb.getString("keyId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKeyId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKeyId());
		lResult.add(lkeyId);
		ReviewResultVb lAllocationReference = new ReviewResultVb(rsb.getString("allocationReference"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAllocationReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAllocationReference());
		lResult.add(lAllocationReference);
		ReviewResultVb lAllocationStatus = new ReviewResultVb(rsb.getString("allocationStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocationControlStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocationControlStatus()));
		lResult.add(lAllocationStatus);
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
	public List<ReviewResultVb> transformToReviewResultsOucs(List<AllocationOucsVb> approvedCollection, List<AllocationOucsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getAllocationOucsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationOucsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb(rsb.getString("allocationSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lOucSequence = new ReviewResultVb(rsb.getString("oucSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getOucSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getOucSequence()));
		lResult.add(lOucSequence);
		ReviewResultVb lOucAttributeLevel = new ReviewResultVb(rsb.getString("oucAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(8),pendingCollection.get(0).getOucAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(8),approvedCollection.get(0).getOucAttributeLevel()));
		lResult.add(lOucAttributeLevel);
		ReviewResultVb lStartOuc = new ReviewResultVb(rsb.getString("startOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartOuc());
		lResult.add(lStartOuc);
		ReviewResultVb lEndOuc = new ReviewResultVb(rsb.getString("endOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEndOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEndOuc());
		lResult.add(lEndOuc);
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb(rsb.getString("allocationStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocationOucStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocationOucStatus()));
		lResult.add(lAllocaitnOucStatus);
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
	public List<ReviewResultVb> transformToReviewResultsSbus(List<AllocationSbusVb> approvedCollection, List<AllocationSbusVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getAllocationSbusDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationSbusDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb(rsb.getString("allocationSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lOucSequence = new ReviewResultVb(rsb.getString("sbuSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getSbuSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getSbuSequence()));
		lResult.add(lOucSequence);
		ReviewResultVb lOucAttributeLevel = new ReviewResultVb(rsb.getString("visionSBU"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(11),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(11),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lOucAttributeLevel);
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb(rsb.getString("allocationStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocationSbuStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocationSbuStatus()));
		lResult.add(lAllocaitnOucStatus);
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
	public List<ReviewResultVb> transformToReviewResultsProd(List<AllocationProdcutsVb> approvedCollection, List<AllocationProdcutsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getAllocationProductsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationProductsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb(rsb.getString("allocationSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lProductSeq = new ReviewResultVb(rsb.getString("productSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getProductSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getProductSequence()));
		lResult.add(lProductSeq);
		ReviewResultVb lProductAttributeLevel = new ReviewResultVb(rsb.getString("productAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(7),pendingCollection.get(0).getProductAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(7),approvedCollection.get(0).getProductAttributeLevel()));
		lResult.add(lProductAttributeLevel);
		ReviewResultVb lStarProduct = new ReviewResultVb(rsb.getString("startProduct"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartProduct());
		lResult.add(lStarProduct);
		ReviewResultVb lEndProduct = new ReviewResultVb(rsb.getString("endProduct"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEndProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEndProduct());
		lResult.add(lEndProduct);
		ReviewResultVb lAllocationProdStatus = new ReviewResultVb(rsb.getString("allocationStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocationProductStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocationProductStatus()));
		lResult.add(lAllocationProdStatus);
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
	public List<ReviewResultVb> transformToReviewResultsLines(List<AllocationLinesVb> approvedCollection, List<AllocationLinesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getAllocationLinesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationLinesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb(rsb.getString("allocationSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);	
		ReviewResultVb lLineSequence = new ReviewResultVb(rsb.getString("lineSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getLineSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getLineSequence()));
		lResult.add(lLineSequence);
		ReviewResultVb lMrlAttributeLevel = new ReviewResultVb(rsb.getString("mrlAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(9),pendingCollection.get(0).getMrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(9),approvedCollection.get(0).getMrlAttributeLevel()));
		lResult.add(lMrlAttributeLevel);
		ReviewResultVb lMrlAttribute = new ReviewResultVb(rsb.getString("mrlAttribute"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttribute());
		lResult.add(lMrlAttribute);
		ReviewResultVb lOperand = new ReviewResultVb(rsb.getString("operand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOperand() == ""?"":String.valueOf(pendingCollection.get(0).getOperand()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOperand() == ""?"":String.valueOf(approvedCollection.get(0).getOperand()));
		lResult.add(lOperand);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lVariableStatus = new ReviewResultVb(rsb.getString("allocationStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocationMrlStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocationMrlStatus()));
		lResult.add(lVariableStatus);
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
	
	@Override
	public List<AllocationControlsVb> getQueryPopupResults(AllocationControlsVb queryPopupObj){
		List<AllocationControlsVb> arrListLocal = new ArrayList<AllocationControlsVb>();
		try{
			setVerifReqDeleteType(queryPopupObj);
			List<AllocationControlsVb> arrListResult = getScreenDao().getQueryPopupResults(queryPopupObj);
			if(arrListResult == null){
				arrListLocal.add(queryPopupObj);
			}else{
				arrListLocal.add(queryPopupObj);
				arrListLocal.addAll(arrListResult);
			}
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the QueryPopup results.", ex);
			return null;
		}
	}

	public AllocationOucsDao getAllocationOucsDao() {
		return allocationOucsDao;
	}

	public void setAllocationOucsDao(AllocationOucsDao allocationOucsDao) {
		this.allocationOucsDao = allocationOucsDao;
	}

	public AllocationProductsDao getAllocationProductsDao() {
		return allocationProductsDao;
	}

	public void setAllocationProductsDao(AllocationProductsDao allocationProductsDao) {
		this.allocationProductsDao = allocationProductsDao;
	}

	public AllocationLinesDao getAllocationLinesDao() {
		return allocationLinesDao;
	}

	public void setAllocationLinesDao(AllocationLinesDao allocationLinesDao) {
		this.allocationLinesDao = allocationLinesDao;
	}
	public ExceptionCode getQueryResults(AllocationControlsVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb vObjTemp = null;
		List<AllocationControlsVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		if (collTemp.size() == 0 && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			ArrayList lResult = new ArrayList();
			vObjTemp = collTemp.get(0);
			vObjTemp.setCountOfUnauthorizedOuc(getAllocationOucsDao().selectPendingRecordByPatent(vObject));
			vObjTemp.setCountOfUnauthorizedProd(getAllocationProductsDao().selectPendingRecordByPatent(vObject));
			vObjTemp.setCountOfUnauthorizedLine(getAllocationLinesDao().selectPendingRecordByPatent(vObject));
			vObjTemp.setCountOfUnauthorizedSbu(getAllocationSbusDao().selectPendingRecordByPatent(vObject));
			AllocationOucsVb oucTempVb = vObject.getAllocationOucList().get(0);
			oucTempVb.setMaxRecords(50);
			oucTempVb.setYear(vObject.getYear());
			oucTempVb.setAllocationSequence(vObject.getAllocationSequence());
			oucTempVb.setVerificationRequired(vObject.isVerificationRequired());
			oucTempVb.setActionId("SC"+currentUserId);
			List<AllocationOucsVb> collTempOucs = getAllocationOucsDao().getQueryResults(oucTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation OUCs", Constants.SUCCESSFUL_OPERATION, "Query", "");

			lResult.add(collTempOucs);
			
			AllocationLinesVb lineTempVb = vObject.getAllocationLineList().get(0);
			lineTempVb.setMaxRecords(50);
			lineTempVb.setYear(vObject.getYear());
			lineTempVb.setAllocationSequence(vObject.getAllocationSequence());
			lineTempVb.setVerificationRequired(vObject.isVerificationRequired());
			lineTempVb.setActionId("SC"+currentUserId);
			List<AllocationLinesVb> collTempLines = getAllocationLinesDao().getQueryResults(lineTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation Lines", Constants.SUCCESSFUL_OPERATION, "Query", "");

			lResult.add(collTempLines);
			AllocationProdcutsVb prodTempVb = vObject.getAllocationProdList().get(0);
			prodTempVb.setMaxRecords(50);
			prodTempVb.setYear(vObject.getYear());
			prodTempVb.setAllocationSequence(vObject.getAllocationSequence());
			prodTempVb.setVerificationRequired(vObject.isVerificationRequired());
			prodTempVb.setActionId("SC"+currentUserId);	
			List<AllocationProdcutsVb> collTempProd = getAllocationProductsDao().getQueryResults(prodTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation Products", Constants.SUCCESSFUL_OPERATION, "Query", "");

			lResult.add(collTempProd);
			AllocationSbusVb sbuTempVb = vObject.getAllocationSbuList().get(0);
			sbuTempVb.setMaxRecords(50);
			sbuTempVb.setYear(vObject.getYear());
			sbuTempVb.setAllocationSequence(vObject.getAllocationSequence());
			sbuTempVb.setVerificationRequired(vObject.isVerificationRequired());
			sbuTempVb.setActionId("SC"+currentUserId);
			List<AllocationSbusVb> collTempSbus = getAllocationSbusDao().getQueryResults(sbuTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation SBUs", Constants.SUCCESSFUL_OPERATION, "Query", "");

			lResult.add(collTempSbus);			
			AllocationDataSetsVb dataSetTempVb = vObject.getAllocationDatSetList().get(0);
			dataSetTempVb.setYear(vObject.getYear());
			dataSetTempVb.setAllocationSequence(vObject.getAllocationSequence());
			dataSetTempVb.setVerificationRequired(vObject.isVerificationRequired());
			List<AllocationDataSetsVb> collTempDataSet = getAllocationDataSetsDao().getQueryResults(dataSetTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation Data Sets", Constants.SUCCESSFUL_OPERATION, "Query", "");

			vObjTemp.setAllocationDatSetList(collTempDataSet);
			
			vObjTemp.setAllocationOucList(vObject.getAllocationOucList());
			vObjTemp.setAllocationSbuList(vObject.getAllocationSbuList());
			vObjTemp.setAllocationProdList(vObject.getAllocationProdList());
			vObjTemp.setAllocationLineList(vObject.getAllocationLineList());
			
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjTemp.setStaticDelete(vObject.isStaticDelete());
			exceptionCode.setOtherInfo(vObjTemp);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	public ExceptionCode getOucPaginationQueryResults(ExceptionCode vObject){
		int intStatus = 1;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		AllocationControlsVb vObjTemp = null;
		List<AllocationControlsVb> collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		if (collTemp.size() == 0 && lAllocationControlsVb.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		}
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(lAllocationControlsVb);
			return exceptionCode;
		}else{
			ArrayList lResult = (ArrayList) vObject.getResponse();
			vObjTemp = collTemp.get(0);
			vObjTemp.setCountOfUnauthorizedOuc(getAllocationOucsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedProd(getAllocationProductsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedLine(getAllocationLinesDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedSbu(getAllocationSbusDao().selectPendingRecordByPatent(lAllocationControlsVb));
			boolean isUpdaterequired = updateRecordModifierOuc(vObject);
			String actionId = "SC"+currentUserId;
			if(isUpdaterequired)
				getAllocationOucsDao().insertPgnRecordsForUser((List<AllocationOucsVb>) vObject.getRequest(),actionId);
			AllocationOucsVb oucTempVb = lAllocationControlsVb.getAllocationOucList().get(0);
			oucTempVb.setMaxRecords(50);
			oucTempVb.setYear(lAllocationControlsVb.getYear());
			oucTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
			oucTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			oucTempVb.setActionId("SC"+currentUserId);
			List<AllocationOucsVb> collTempOucs = getAllocationOucsDao().getQueryResults(oucTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation OUCs", Constants.SUCCESSFUL_OPERATION, "Query", "");
			lResult.remove(0);
			lResult.add(0, collTempOucs);
			vObjTemp.setAllocationOucList(lAllocationControlsVb.getAllocationOucList());
			vObjTemp.setAllocationProdList(lAllocationControlsVb.getAllocationProdList());
			vObjTemp.setAllocationLineList(lAllocationControlsVb.getAllocationLineList());
			vObjTemp.setAllocationSbuList(lAllocationControlsVb.getAllocationSbuList());
			vObjTemp.setAllocationDatSetList(lAllocationControlsVb.getAllocationDatSetList());
			
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			vObjTemp.setStaticDelete(lAllocationControlsVb.isStaticDelete());
			exceptionCode.setOtherInfo(vObjTemp);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	public ExceptionCode getSbuPaginationQueryResults(ExceptionCode vObject){
		int intStatus = 1;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		AllocationControlsVb vObjTemp = null;
		List<AllocationControlsVb> collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		if (collTemp.size() == 0 && lAllocationControlsVb.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		}
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(lAllocationControlsVb);
			return exceptionCode;
		}else{
			ArrayList lResult = (ArrayList) vObject.getResponse();
			vObjTemp = collTemp.get(0);
			vObjTemp.setCountOfUnauthorizedOuc(getAllocationOucsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedProd(getAllocationProductsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedLine(getAllocationLinesDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedSbu(getAllocationSbusDao().selectPendingRecordByPatent(lAllocationControlsVb));
			boolean isUpdaterequired = updateRecordModifierSbu(vObject);
			String actionId = "SC"+currentUserId;
			if(isUpdaterequired)
				getAllocationSbusDao().insertPgnRecordsForUser((List<AllocationSbusVb>) vObject.getRequest(),actionId);
			AllocationSbusVb oucTempVb = lAllocationControlsVb.getAllocationSbuList().get(0);
			oucTempVb.setMaxRecords(50);
			oucTempVb.setYear(lAllocationControlsVb.getYear());
			oucTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
			oucTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			oucTempVb.setActionId("SC"+currentUserId);
			List<AllocationSbusVb> collTempSbus = getAllocationSbusDao().getQueryResults(oucTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation SBUs", Constants.SUCCESSFUL_OPERATION, "Query", "");
			lResult.remove(3);
			lResult.add(3, collTempSbus);
			vObjTemp.setAllocationSbuList(lAllocationControlsVb.getAllocationSbuList());
			vObjTemp.setAllocationProdList(lAllocationControlsVb.getAllocationProdList());
			vObjTemp.setAllocationLineList(lAllocationControlsVb.getAllocationLineList());
			vObjTemp.setAllocationOucList(lAllocationControlsVb.getAllocationOucList());
			vObjTemp.setAllocationDatSetList(lAllocationControlsVb.getAllocationDatSetList());
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			vObjTemp.setStaticDelete(lAllocationControlsVb.isStaticDelete());
			exceptionCode.setOtherInfo(vObjTemp);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}	
	public ExceptionCode getLinePaginationQueryResults(ExceptionCode vObject){
		int intStatus = 1;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		AllocationControlsVb vObjTemp = null;
		List<AllocationControlsVb> collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		if (collTemp.size() == 0 && lAllocationControlsVb.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		}
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(lAllocationControlsVb);
			return exceptionCode;
		}else{
			ArrayList lResult = (ArrayList) vObject.getResponse();
			vObjTemp = collTemp.get(0);
			vObjTemp.setCountOfUnauthorizedOuc(getAllocationOucsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedProd(getAllocationProductsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedLine(getAllocationLinesDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedSbu(getAllocationSbusDao().selectPendingRecordByPatent(lAllocationControlsVb));
			boolean isUpdaterequired =updateRecordModifierLine(vObject);
			String actionId = "SC"+currentUserId;
			if(isUpdaterequired)
				getAllocationLinesDao().insertPgnRecordsForUser((List<AllocationLinesVb>) vObject.getRequest(),actionId);			
			AllocationLinesVb lineTempVb = lAllocationControlsVb.getAllocationLineList().get(0);
			lineTempVb.setMaxRecords(50);
			lineTempVb.setYear(lAllocationControlsVb.getYear());
			lineTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
			lineTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			lineTempVb.setActionId("SC"+currentUserId);
			List<AllocationLinesVb> collTempLines = getAllocationLinesDao().getQueryResults(lineTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation Lines", Constants.SUCCESSFUL_OPERATION, "Query", "");

			lResult.remove(1);
			lResult.add(1, collTempLines);
			vObjTemp.setAllocationOucList(lAllocationControlsVb.getAllocationOucList());
			vObjTemp.setAllocationProdList(lAllocationControlsVb.getAllocationProdList());
			vObjTemp.setAllocationLineList(lAllocationControlsVb.getAllocationLineList());
			vObjTemp.setAllocationSbuList(lAllocationControlsVb.getAllocationSbuList());
			vObjTemp.setAllocationDatSetList(lAllocationControlsVb.getAllocationDatSetList());
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			vObjTemp.setStaticDelete(lAllocationControlsVb.isStaticDelete());
			exceptionCode.setOtherInfo(vObjTemp);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	public ExceptionCode getProductPaginationQueryResults(ExceptionCode vObject){
		int intStatus = 1;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		AllocationControlsVb vObjTemp = null;
		List<AllocationControlsVb> collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		if (collTemp.size() == 0 && lAllocationControlsVb.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		}
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(lAllocationControlsVb);
			return exceptionCode;
		}else{
			ArrayList lResult = (ArrayList) vObject.getResponse();
			vObjTemp = collTemp.get(0);
			vObjTemp.setCountOfUnauthorizedOuc(getAllocationOucsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedProd(getAllocationProductsDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedLine(getAllocationLinesDao().selectPendingRecordByPatent(lAllocationControlsVb));
			vObjTemp.setCountOfUnauthorizedSbu(getAllocationSbusDao().selectPendingRecordByPatent(lAllocationControlsVb));
			boolean isUpdaterequired =updateRecordModifierProd(vObject);
			String actionId = "SC"+currentUserId;
			if(isUpdaterequired)
				getAllocationProductsDao().insertPgnRecordsForUser((List<AllocationProdcutsVb>) vObject.getRequest(),actionId);			
			AllocationProdcutsVb prodTempVb = lAllocationControlsVb.getAllocationProdList().get(0);
			prodTempVb.setMaxRecords(50);
			prodTempVb.setYear(lAllocationControlsVb.getYear());
			prodTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
			prodTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			prodTempVb.setActionId("SC"+currentUserId);	
			List<AllocationProdcutsVb> collTempProd = getAllocationProductsDao().getQueryResults(prodTempVb);
			exceptionCode = CommonUtils.getResultObject("Allocation Products", Constants.SUCCESSFUL_OPERATION, "Query", "");

			lResult.remove(2);
			lResult.add(2, collTempProd);
			vObjTemp.setAllocationOucList(lAllocationControlsVb.getAllocationOucList());
			vObjTemp.setAllocationProdList(lAllocationControlsVb.getAllocationProdList());
			vObjTemp.setAllocationLineList(lAllocationControlsVb.getAllocationLineList());
			vObjTemp.setAllocationSbuList(lAllocationControlsVb.getAllocationSbuList());
			vObjTemp.setAllocationDatSetList(lAllocationControlsVb.getAllocationDatSetList());
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			vObjTemp.setStaticDelete(lAllocationControlsVb.isStaticDelete());
			exceptionCode.setOtherInfo(vObjTemp);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}	
	public List<ReviewResultVb> reviewRecordOuc(AllocationOucsVb vObject){
		try{
			List<AllocationOucsVb> approvedCollection = getAllocationOucsDao().getQueryResultsForReview(vObject,1);
			List<AllocationOucsVb> pendingCollection = getAllocationOucsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsOucs(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordSbu(AllocationSbusVb vObject){
		try{
			List<AllocationSbusVb> approvedCollection = getAllocationSbusDao().getQueryResultsForReview(vObject,1);
			List<AllocationSbusVb> pendingCollection = getAllocationSbusDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsSbus(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
	public List<ReviewResultVb> reviewRecordProd(AllocationProdcutsVb vObject){
		try{
			List<AllocationProdcutsVb> approvedCollection = getAllocationProductsDao().getQueryResultsForReview(vObject,1);
			List<AllocationProdcutsVb> pendingCollection = getAllocationProductsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsProd(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
	public List<ReviewResultVb> reviewRecordLine(AllocationLinesVb vObject){
		try{
			List<AllocationLinesVb> approvedCollection = getAllocationLinesDao().getQueryResultsForReview(vObject,1);
			List<AllocationLinesVb> pendingCollection = getAllocationLinesDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsLines(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
	private boolean updateRecordModifierOuc(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationOucsVb> lSessionOucs = (ArrayList<AllocationOucsVb>) lResult.get(0);		
		List<AllocationOucsVb> listACOUCs = (List<AllocationOucsVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACOUCs == null || listACOUCs.isEmpty()) return isUpdateRequired; 
		for(AllocationOucsVb lOucs :listACOUCs){
			if(lSessionOucs == null || lSessionOucs.isEmpty()){
				lOucs.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationOucsVb lOucSessionVb :lSessionOucs){
					if(compareKeyFields(lOucSessionVb,lOucs) && !compare(lOucSessionVb,lOucs)){
						lOucs.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lOucSessionVb,lOucs)){
						lOucs.setRecordModified(false);
						break;
					}
				}
			}
			if(lOucs.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}
	public boolean compare(AllocationOucsVb dbObject,AllocationOucsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getOucSequence().equalsIgnoreCase(scrnObject.getOucSequence()))
		if(!"-1".equalsIgnoreCase(scrnObject.getOucAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getOucAttributeLevel()) && (scrnObject.getOucAttributeLevel().equalsIgnoreCase(dbObject.getOucAttributeLevel())))
		if(dbObject.getStartOuc().equalsIgnoreCase(scrnObject.getStartOuc()))
		if(dbObject.getEndOuc().equalsIgnoreCase(scrnObject.getEndOuc()))
		if(dbObject.getAllocationOucStatus() == scrnObject.getAllocationOucStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	public boolean compareKeyFields(AllocationOucsVb dbObject,AllocationOucsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getOucSequence().equalsIgnoreCase(scrnObject.getOucSequence()))
			return true;

		return false;
	}
	private boolean updateRecordModifierSbu(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationSbusVb> lSessionSbus = (ArrayList<AllocationSbusVb>) lResult.get(3);		
		List<AllocationSbusVb> listACSbus = (List<AllocationSbusVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACSbus == null || listACSbus.isEmpty()) return isUpdateRequired; 
		for(AllocationSbusVb lSbus :listACSbus){
			if(lSessionSbus == null || lSessionSbus.isEmpty()){
				lSbus.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationSbusVb lSbuSessionVb :lSessionSbus){
					if(compareKeyFields(lSbuSessionVb,lSbus) && !compare(lSbuSessionVb,lSbus)){
						lSbus.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lSbuSessionVb,lSbus)){
						lSbus.setRecordModified(false);
						break;
					}
				}
			}
			if(lSbus.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}
	public boolean compareKeyFields(AllocationSbusVb dbObject,AllocationSbusVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getSbuSequence().equalsIgnoreCase(scrnObject.getSbuSequence()))
			return true;

		return false;
	}
	public boolean compare(AllocationSbusVb dbObject,AllocationSbusVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getSbuSequence().equalsIgnoreCase(scrnObject.getSbuSequence()))
		if(!"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && !"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && (scrnObject.getVisionSbu().equalsIgnoreCase(dbObject.getVisionSbu())))
		if(dbObject.getAllocationSbuStatus() == scrnObject.getAllocationSbuStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	private boolean updateRecordModifierProd(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationProdcutsVb> lSessionProds = (ArrayList<AllocationProdcutsVb>) lResult.get(2);		
		List<AllocationProdcutsVb> listACOUCs = (List<AllocationProdcutsVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACOUCs == null || listACOUCs.isEmpty()) return isUpdateRequired; 
		for(AllocationProdcutsVb lProds :listACOUCs){
			if(lSessionProds == null || lSessionProds.isEmpty()){
				lProds.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationProdcutsVb lProdSessionVb :lSessionProds){
					if(compareKeyFields(lProdSessionVb,lProds) && !compare(lProdSessionVb,lProds)){
						lProds.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lProdSessionVb,lProds)){
						lProds.setRecordModified(false);
						break;
					}
				}
			}
			if(lProds.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}	
	public boolean compareKeyFields(AllocationProdcutsVb dbObject,AllocationProdcutsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getProductSequence().equalsIgnoreCase(scrnObject.getProductSequence()))
			return true;

		return false;
	}	
	public boolean compare(AllocationProdcutsVb dbObject,AllocationProdcutsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getProductAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getProductAttributeLevel()) && (scrnObject.getProductAttributeLevel().equalsIgnoreCase(dbObject.getProductAttributeLevel())))
		if(dbObject.getStartProduct().equalsIgnoreCase(scrnObject.getStartProduct()))
			if(dbObject.getEndProduct().equalsIgnoreCase(scrnObject.getEndProduct()))
		if(dbObject.getAllocationProductStatus() == scrnObject.getAllocationProductStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}	
	private boolean updateRecordModifierLine(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationLinesVb> lSessionLine = (ArrayList<AllocationLinesVb>) lResult.get(1);		
		List<AllocationLinesVb> listACLines = (List<AllocationLinesVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACLines == null || listACLines.isEmpty()) return isUpdateRequired; 
		for(AllocationLinesVb lLine :listACLines){
			if(lSessionLine == null || lSessionLine.isEmpty()){
				lLine.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationLinesVb lLineSessionVb :lSessionLine){
					if(compareKeyFields(lLineSessionVb,lLine) && !compare(lLineSessionVb,lLine)){
						lLine.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lLineSessionVb,lLine)){
						lLine.setRecordModified(false);
						break;
					}
				}
			}
			if(lLine.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}	
	public boolean compareKeyFields(AllocationLinesVb dbObject,AllocationLinesVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getLineSequence().equalsIgnoreCase(scrnObject.getLineSequence()))
			return true;

		return false;
	}	
	public boolean compare(AllocationLinesVb dbObject,AllocationLinesVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getMrlAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getMrlAttributeLevel()) && (scrnObject.getMrlAttributeLevel().equalsIgnoreCase(dbObject.getMrlAttributeLevel())))
		if(!"-1".equalsIgnoreCase(scrnObject.getOperand()) && !"-1".equalsIgnoreCase(scrnObject.getOperand()) && (scrnObject.getOperand().equalsIgnoreCase(dbObject.getOperand())))
		if(dbObject.getMrlAttribute().equalsIgnoreCase(scrnObject.getMrlAttribute()))
		if(dbObject.getBalType() == scrnObject.getBalType())
			if(dbObject.getAllocationMrlStatus() == scrnObject.getAllocationMrlStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}	
	private void clearDataFromPgnForUser() {
		try {
			AllocationOucsVb vobOucsVb= new AllocationOucsVb();
			AllocationSbusVb vobSbusVb= new AllocationSbusVb();
			AllocationLinesVb vobjLinesVb = new AllocationLinesVb();
			AllocationProdcutsVb vobjProdcutsVb = new AllocationProdcutsVb();
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vobOucsVb.setActionId("SC"+currentUserId);
			vobSbusVb.setActionId("SC"+currentUserId);
			vobjLinesVb.setActionId("SC"+currentUserId);
			vobjProdcutsVb.setActionId("SC"+currentUserId);
			getAllocationOucsDao().deletePgnRecord(vobOucsVb);
			getAllocationSbusDao().deletePgnRecord(vobSbusVb);
			getAllocationProductsDao().deletePgnRecord(vobjProdcutsVb);
			getAllocationLinesDao().deletePgnRecord(vobjLinesVb);
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}	
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode insertRecord(AllocationControlsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationControlsVb> deepCopy = new DeepCopy<AllocationControlsVb>();
		AllocationControlsVb clonedObject = null;
		try
		{
			ArrayList lResult = new ArrayList();
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}			
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doInsertApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			lResult.add(vObject.getAllocationOucList());
			lResult.add(vObject.getAllocationSbuList());
			lResult.add(vObject.getAllocationLineList());
			lResult.add(vObject.getAllocationProdList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationOucList());
			lResult.add(clonedObject.getAllocationSbuList());
			lResult.add(clonedObject.getAllocationLineList());
			lResult.add(clonedObject.getAllocationProdList());			
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(AllocationControlsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationControlsVb> deepCopy = new DeepCopy<AllocationControlsVb>();
		AllocationControlsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doUpdateApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doUpdateRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationOucList());
			lResult.add(vObject.getAllocationSbuList());
			lResult.add(vObject.getAllocationLineList());
			lResult.add(vObject.getAllocationProdList());
			clearDataFromPgnForUser();
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationOucList());
			lResult.add(clonedObject.getAllocationSbuList());
			lResult.add(clonedObject.getAllocationLineList());
			lResult.add(clonedObject.getAllocationProdList());			
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(AllocationControlsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationControlsVb> deepCopy = new DeepCopy<AllocationControlsVb>();
		AllocationControlsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationOucList());
			lResult.add(vObject.getAllocationSbuList());
			lResult.add(vObject.getAllocationLineList());
			lResult.add(vObject.getAllocationProdList());			
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationOucList());
			lResult.add(clonedObject.getAllocationSbuList());
			lResult.add(clonedObject.getAllocationLineList());
			lResult.add(clonedObject.getAllocationProdList());			
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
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
	public ExceptionCode deleteRecord(AllocationControlsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationControlsVb> deepCopy = new DeepCopy<AllocationControlsVb>();
		AllocationControlsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doDeleteRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationOucList());
			lResult.add(vObject.getAllocationSbuList());
			lResult.add(vObject.getAllocationLineList());
			lResult.add(vObject.getAllocationProdList());			
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationOucList());
			lResult.add(clonedObject.getAllocationSbuList());
			lResult.add(clonedObject.getAllocationLineList());
			lResult.add(clonedObject.getAllocationProdList());			
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(AllocationControlsVb vObject){
 		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationControlsVb> deepCopy = new DeepCopy<AllocationControlsVb>();
		AllocationControlsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationOucList());
			lResult.add(vObject.getAllocationSbuList());
			lResult.add(vObject.getAllocationLineList());
			lResult.add(vObject.getAllocationProdList());			
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationOucList());
			lResult.add(clonedObject.getAllocationSbuList());
			lResult.add(clonedObject.getAllocationLineList());
			lResult.add(clonedObject.getAllocationProdList());			
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	public AllocationDataSetsDao getAllocationDataSetsDao() {
		return allocationDataSetsDao;
	}
	public void setAllocationDataSetsDao(AllocationDataSetsDao allocationDataSetsDao) {
		this.allocationDataSetsDao = allocationDataSetsDao;
	}
	public OucAttributeLevelsDao getOucAttributeLevelsDao() {
		return oucAttributeLevelsDao;
	}
	public void setOucAttributeLevelsDao(OucAttributeLevelsDao oucAttributeLevelsDao) {
		this.oucAttributeLevelsDao = oucAttributeLevelsDao;
	}
	public MrlAttributeLevelsDao getMrlAttributeLevelsDao() {
		return mrlAttributeLevelsDao;
	}
	public void setMrlAttributeLevelsDao(MrlAttributeLevelsDao mrlAttributeLevelsDao) {
		this.mrlAttributeLevelsDao = mrlAttributeLevelsDao;
	}
	public ProductAttributeLevelsDao getProductAttributeLevelsDao() {
		return productAttributeLevelsDao;
	}
	public void setProductAttributeLevelsDao(
			ProductAttributeLevelsDao productAttributeLevelsDao) {
		this.productAttributeLevelsDao = productAttributeLevelsDao;
	}
	@Override
	protected void doFormateData(AllocationControlsVb vObject){
		if("-1".equalsIgnoreCase(vObject.getStartMonth())){
			vObject.setStartMonth("");
		}
		if("-1".equalsIgnoreCase(vObject.getEndMonth())){
			vObject.setEndMonth("");
		}		
	}
	public AllocationSbusDao getAllocationSbusDao() {
		return allocationSbusDao;
	}
	public void setAllocationSbusDao(AllocationSbusDao allocationSbusDao) {
		this.allocationSbusDao = allocationSbusDao;
	}
}
