package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationVarKeyOucsDao;
import com.vision.dao.AllocationVarKeyProdDao;
import com.vision.dao.AllocationVarKeySbusDao;
import com.vision.dao.AllocationVarKeysDao;
import com.vision.dao.AllocationVariableKeysDao;
import com.vision.dao.MrlAttributeLevelsDao;
import com.vision.dao.OucAttributeLevelsDao;
import com.vision.dao.ProductAttributeLevelsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationVarKeyOucsVb;
import com.vision.vb.AllocationVarKeyProductVb;
import com.vision.vb.AllocationVarKeySbusVb;
import com.vision.vb.AllocationVariableKeysVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ReviewResultVb;

public class AllocationVarKeysWb extends AbstractWorkerBean<AllocationControlsVb>{
	private AllocationVarKeysDao allocationVarKeysDao;
	private AllocationVariableKeysDao allocationVariableKeysDao; 
	private AllocationVarKeyOucsDao allocationVarKeyOucsDao;
	private AllocationVarKeyProdDao allocationVarKeyProdDao;
	private ProductAttributeLevelsDao productAttributeLevelsDao; 
	private OucAttributeLevelsDao oucAttributeLevelsDao;
	private MrlAttributeLevelsDao mrlAttributeLevelsDao;	
	private AllocationVarKeySbusDao allocationVarKeySbusDao; 
	public static Logger logger = Logger.getLogger(AllocationVarKeysWb.class);
	
	public ArrayList getVariablePageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(24, new int[]{1,2,3,4,11,12,14,15,16});
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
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
	public ArrayList getPageLoadValues(){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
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
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected AbstractDao<AllocationControlsVb> getScreenDao() {
		return allocationVarKeysDao;
	}

	@Override
	protected void setAtNtValues(AllocationControlsVb object) {
		for(AllocationVarKeyOucsVb oucsVb:object.getAllocationVarKeyOucList()){
			oucsVb.setVkOucStatusNt(1);
			oucsVb.setRecordIndicatorNt(7);
		}
		for(AllocationVarKeySbusVb sbusVb:object.getAllocationVarKeySbuList()){
			sbusVb.setVkSbuStatusNt(1);
			sbusVb.setRecordIndicatorNt(7);
			sbusVb.setVisionSbuAt(3);
			if("-1".equalsIgnoreCase(sbusVb.getVisionSbu()))sbusVb.setVisionSbu("NA");
		}
		for(AllocationVarKeyProductVb prodcutsVb : object.getAllocationVarKeyProdList()){
			prodcutsVb.setVkProductStatusNt(1);
			prodcutsVb.setRecordIndicatorNt(7);
		}
		for(AllocationVariableKeysVb linesVb:object.getAllocationVarKeyLineList()){
			linesVb.setAllocVkStatusNt(1);
			linesVb.setRecordIndicatorNt(7);
			linesVb.setBalTypeNt(24);
		}		
	}
	public List<ReviewResultVb> transformToReviewResultsOucs(List<AllocationVarKeyOucsVb> approvedCollection, List<AllocationVarKeyOucsVb> pendingCollection) {
		ArrayList collTemp = getVariablePageLoadValues();
		ArrayList collTemp1 = getPageLoadValues();
		if(pendingCollection != null)
			 getAllocationVarKeyOucsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationVarKeyOucsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb("ALLOCATION SEQUENCE",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lOucSequence = new ReviewResultVb("Vk OUC Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getVkOucSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getVkOucSequence()));
		lResult.add(lOucSequence);
		ReviewResultVb lOucAttributeLevel = new ReviewResultVb("OUC Attribute Level",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp1.get(1),pendingCollection.get(0).getOucAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp1.get(1),approvedCollection.get(0).getOucAttributeLevel()));
		lResult.add(lOucAttributeLevel);
		ReviewResultVb lStartOuc = new ReviewResultVb("Start Vk OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartVkOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartVkOuc());
		lResult.add(lStartOuc);
		ReviewResultVb lEndOuc = new ReviewResultVb("End Vk OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEndVkOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEndVkOuc());
		lResult.add(lEndOuc);
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb("Vk OUC Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getVkOucStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getVkOucStatus()));
		lResult.add(lAllocaitnOucStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public List<ReviewResultVb> transformToReviewResultsSbus(List<AllocationVarKeySbusVb> approvedCollection, List<AllocationVarKeySbusVb> pendingCollection) {
		ArrayList collTemp = getVariablePageLoadValues();
		if(pendingCollection != null)
			 getAllocationVarKeySbusDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationVarKeySbusDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb("ALLOCATION SEQUENCE",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lSbuSequence = new ReviewResultVb("Vk SBU Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getVkSbuSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getVkSbuSequence()));
		lResult.add(lSbuSequence);
		ReviewResultVb lVisioSbu = new ReviewResultVb("Vision SBU",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisioSbu);
		ReviewResultVb lAllocaitnSbuStatus = new ReviewResultVb("Vk SBU Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getVkSbuStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getVkSbuStatus()));
		lResult.add(lAllocaitnSbuStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public List<ReviewResultVb> transformToReviewResultsProd(List<AllocationVarKeyProductVb> approvedCollection, List<AllocationVarKeyProductVb> pendingCollection) {
		ArrayList collTemp = getVariablePageLoadValues();
		ArrayList collTemp1 = getPageLoadValues();
		if(pendingCollection != null)
			 getAllocationVarKeyProdDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationVarKeyProdDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb("Allocation Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lProductSeq = new ReviewResultVb("Vk Product Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getVkProductSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getVkProductSequence()));
		lResult.add(lProductSeq);
		ReviewResultVb lProductAttributeLevel = new ReviewResultVb("Product Attribute Level",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp1.get(0),pendingCollection.get(0).getProductAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp1.get(0),approvedCollection.get(0).getProductAttributeLevel()));
		lResult.add(lProductAttributeLevel);
		ReviewResultVb lStarProduct = new ReviewResultVb("Start Vk Product",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartVkProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartVkProduct());
		lResult.add(lStarProduct);
		ReviewResultVb lEndProduct = new ReviewResultVb("End Vk Product",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEndVkProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEndVkProduct());
		lResult.add(lEndProduct);
		ReviewResultVb lAllocationProdStatus = new ReviewResultVb("Vk Product Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getVkProductStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getVkProductStatus()));
		lResult.add(lAllocationProdStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":String.valueOf(pendingCollection.get(0).getMaker()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":String.valueOf(approvedCollection.get(0).getMaker()));
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":String.valueOf(pendingCollection.get(0).getVerifier()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":String.valueOf(approvedCollection.get(0).getVerifier()));
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public List<ReviewResultVb> transformToReviewResultsLines(List<AllocationVariableKeysVb> approvedCollection, List<AllocationVariableKeysVb> pendingCollection) {
		ArrayList collTemp = getVariablePageLoadValues();
		ArrayList collTemp1 = getPageLoadValues();
		if(pendingCollection != null)
			 getAllocationVariableKeysDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationVariableKeysDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb("Allocation Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lLineSequence = new ReviewResultVb("Vk Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getVkSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getVkSequence()));
		lResult.add(lLineSequence);
		ReviewResultVb lMrlAttributeLevel = new ReviewResultVb("MRL Attribute Level",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp1.get(2),pendingCollection.get(0).getMrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp1.get(2),approvedCollection.get(0).getMrlAttributeLevel()));
		lResult.add(lMrlAttributeLevel);
		ReviewResultVb lMrlAttribute = new ReviewResultVb("MRL Attribute",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttribute());
		lResult.add(lMrlAttribute);
		ReviewResultVb lOperand = new ReviewResultVb("Vk Operand",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVkOperand() == ""?"":String.valueOf(pendingCollection.get(0).getVkOperand()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVkOperand() == ""?"":String.valueOf(approvedCollection.get(0).getVkOperand()));
		lResult.add(lOperand);
		ReviewResultVb lBalType = new ReviewResultVb("Vk Bal Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getVkBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getVkBalType()));
		lResult.add(lBalType);
		ReviewResultVb lVariableStatus = new ReviewResultVb("Allocation Vk Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocVkStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocVkStatus()));
		lResult.add(lVariableStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":String.valueOf(pendingCollection.get(0).getMaker()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":String.valueOf(approvedCollection.get(0).getMaker()));
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":String.valueOf(pendingCollection.get(0).getVerifier()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":String.valueOf(approvedCollection.get(0).getVerifier()));
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	@Override
	protected void setVerifReqDeleteType(AllocationControlsVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_CONTROLS");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	public AllocationVariableKeysDao getAllocationVariableKeysDao() {
		return allocationVariableKeysDao;
	}
	public void setAllocationVariableKeysDao(
			AllocationVariableKeysDao allocationVariableKeysDao) {
		this.allocationVariableKeysDao = allocationVariableKeysDao;
	}
	public AllocationVarKeyOucsDao getAllocationVarKeyOucsDao() {
		return allocationVarKeyOucsDao;
	}
	public void setAllocationVarKeyOucsDao(
			AllocationVarKeyOucsDao allocationVarKeyOucsDao) {
		this.allocationVarKeyOucsDao = allocationVarKeyOucsDao;
	}
	public AllocationVarKeyProdDao getAllocationVarKeyProdDao() {
		return allocationVarKeyProdDao;
	}
	public void setAllocationVarKeyProdDao(
			AllocationVarKeyProdDao allocationVarKeyProdDao) {
		this.allocationVarKeyProdDao = allocationVarKeyProdDao;
	}
	public ExceptionCode getQueryResults(AllocationControlsVb vObject){
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		ArrayList lResult = new ArrayList();
		AllocationVarKeyOucsVb oucTempVb = vObject.getAllocationVarKeyOucList().get(0);
		oucTempVb.setMaxRecords(50);
		oucTempVb.setYear(vObject.getYear());
		oucTempVb.setAllocationSequence(vObject.getAllocationSequence());
		oucTempVb.setVerificationRequired(vObject.isVerificationRequired());
		oucTempVb.setActionId("SC"+currentUserId);
		List<AllocationVarKeyOucsVb> collTempOucs = getAllocationVarKeyOucsDao().getQueryResults(oucTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Var Key OUCs", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempOucs);
		AllocationVariableKeysVb lineTempVb = vObject.getAllocationVarKeyLineList().get(0);
		lineTempVb.setMaxRecords(50);
		lineTempVb.setYear(vObject.getYear());
		lineTempVb.setAllocationSequence(vObject.getAllocationSequence());
		lineTempVb.setVerificationRequired(vObject.isVerificationRequired());
		lineTempVb.setActionId("SC"+currentUserId);
		List<AllocationVariableKeysVb> collTempLines = getAllocationVariableKeysDao().getQueryResults(lineTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Variable Keys", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempLines);
		AllocationVarKeyProductVb prodTempVb = vObject.getAllocationVarKeyProdList().get(0);
		prodTempVb.setMaxRecords(50);
		prodTempVb.setYear(vObject.getYear());
		prodTempVb.setAllocationSequence(vObject.getAllocationSequence());
		prodTempVb.setVerificationRequired(vObject.isVerificationRequired());
		prodTempVb.setActionId("SC"+currentUserId);	
		List<AllocationVarKeyProductVb> collTempProd = getAllocationVarKeyProdDao().getQueryResults(prodTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Var Key Products", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempProd);
		
		AllocationVarKeySbusVb sbuTempVb = vObject.getAllocationVarKeySbuList().get(0);
		sbuTempVb.setMaxRecords(50);
		sbuTempVb.setYear(vObject.getYear());
		sbuTempVb.setAllocationSequence(vObject.getAllocationSequence());
		sbuTempVb.setVerificationRequired(vObject.isVerificationRequired());
		sbuTempVb.setActionId("SC"+currentUserId);
		List<AllocationVarKeySbusVb> collTempSbus = getAllocationVarKeySbusDao().getQueryResults(sbuTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Var Key SBUs", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempSbus);
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getOucPaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired = updateRecordModifierOuc(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationVarKeyOucsDao().insertPgnRecordsForUser((List<AllocationVarKeyOucsVb>) vObject.getRequest(),actionId);
		AllocationVarKeyOucsVb oucTempVb = lAllocationControlsVb.getAllocationVarKeyOucList().get(0);
		oucTempVb.setMaxRecords(50);
		oucTempVb.setYear(lAllocationControlsVb.getYear());
		oucTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
		oucTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		oucTempVb.setActionId("SC"+currentUserId);
		List<AllocationVarKeyOucsVb> collTempOucs = getAllocationVarKeyOucsDao().getQueryResults(oucTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation OUCs", Constants.SUCCESSFUL_OPERATION, "Query", "");
		lResult.remove(0);
		lResult.add(0, collTempOucs);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getSbuPaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired = updateRecordModifierSbu(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationVarKeySbusDao().insertPgnRecordsForUser((List<AllocationVarKeySbusVb>) vObject.getRequest(),actionId);
		AllocationVarKeySbusVb sbuTempVb = lAllocationControlsVb.getAllocationVarKeySbuList().get(0);
		sbuTempVb.setMaxRecords(50);
		sbuTempVb.setYear(lAllocationControlsVb.getYear());
		sbuTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
		sbuTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		sbuTempVb.setActionId("SC"+currentUserId);
		List<AllocationVarKeySbusVb> collTempSbus = getAllocationVarKeySbusDao().getQueryResults(sbuTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation SBUs", Constants.SUCCESSFUL_OPERATION, "Query", "");
		lResult.remove(3);
		lResult.add(3, collTempSbus);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getLinePaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired =updateRecordModifierLine(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationVariableKeysDao().insertPgnRecordsForUser((List<AllocationVariableKeysVb>) vObject.getRequest(),actionId);			
		AllocationVariableKeysVb lineTempVb = lAllocationControlsVb.getAllocationVarKeyLineList().get(0);
		lineTempVb.setMaxRecords(50);
		lineTempVb.setYear(lAllocationControlsVb.getYear());
		lineTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
		lineTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		lineTempVb.setActionId("SC"+currentUserId);
		List<AllocationVariableKeysVb> collTempLines = getAllocationVariableKeysDao().getQueryResults(lineTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Lines", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.remove(1);
		lResult.add(1, collTempLines);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getProductPaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired =updateRecordModifierProd(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationVarKeyProdDao().insertPgnRecordsForUser((List<AllocationVarKeyProductVb>) vObject.getRequest(),actionId);			
		AllocationVarKeyProductVb prodTempVb = lAllocationControlsVb.getAllocationVarKeyProdList().get(0);
		prodTempVb.setMaxRecords(50);
		prodTempVb.setYear(lAllocationControlsVb.getYear());
		prodTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
		prodTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		prodTempVb.setActionId("SC"+currentUserId);
		List<AllocationVarKeyProductVb> collTempProd = getAllocationVarKeyProdDao().getQueryResults(prodTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Products", Constants.SUCCESSFUL_OPERATION, "Query", "");
		lResult.remove(2);
		lResult.add(2, collTempProd);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}	
	private boolean updateRecordModifierOuc(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationVarKeyOucsVb> lSessionOucs = (ArrayList<AllocationVarKeyOucsVb>) lResult.get(0);		
		List<AllocationVarKeyOucsVb> listACOUCs = (List<AllocationVarKeyOucsVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACOUCs == null || listACOUCs.isEmpty()) return isUpdateRequired; 
		for(AllocationVarKeyOucsVb lOucs :listACOUCs){
			if(lSessionOucs == null || lSessionOucs.isEmpty()){
				lOucs.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationVarKeyOucsVb lOucSessionVb :lSessionOucs){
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
	private boolean updateRecordModifierSbu(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationVarKeySbusVb> lSessionSbus = (ArrayList<AllocationVarKeySbusVb>) lResult.get(3);		
		List<AllocationVarKeySbusVb> listACSBUs = (List<AllocationVarKeySbusVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACSBUs == null || listACSBUs.isEmpty()) return isUpdateRequired; 
		for(AllocationVarKeySbusVb lSbus :listACSBUs){
			if(lSessionSbus == null || lSessionSbus.isEmpty()){
				lSbus.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationVarKeySbusVb lSbuSessionVb :lSessionSbus){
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
	public boolean compare(AllocationVarKeyOucsVb dbObject,AllocationVarKeyOucsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getVkOucSequence().equalsIgnoreCase(scrnObject.getVkOucSequence()))
		if(!"-1".equalsIgnoreCase(scrnObject.getOucAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getOucAttributeLevel()) && (scrnObject.getOucAttributeLevel().equalsIgnoreCase(dbObject.getOucAttributeLevel())))
		if(dbObject.getStartVkOuc().equalsIgnoreCase(scrnObject.getStartVkOuc()))
		if(dbObject.getEndVkOuc().equalsIgnoreCase(scrnObject.getEndVkOuc()))
		if(dbObject.getVkOucStatus() == scrnObject.getVkOucStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	public boolean compare(AllocationVarKeySbusVb dbObject,AllocationVarKeySbusVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getVkSbuSequence().equalsIgnoreCase(scrnObject.getVkSbuSequence()))
		if(!"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && !"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && (scrnObject.getVisionSbu().equalsIgnoreCase(dbObject.getVisionSbu())))
		if(dbObject.getVkSbuStatus() == scrnObject.getVkSbuStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	public boolean compareKeyFields(AllocationVarKeyOucsVb dbObject,AllocationVarKeyOucsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getVkOucSequence().equalsIgnoreCase(scrnObject.getVkOucSequence()))
			return true;

		return false;
	}
	public boolean compareKeyFields(AllocationVarKeySbusVb dbObject,AllocationVarKeySbusVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getVkSbuSequence().equalsIgnoreCase(scrnObject.getVkSbuSequence()))
			return true;

		return false;
	}
	private boolean updateRecordModifierLine(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationVariableKeysVb> lSessionLine = (ArrayList<AllocationVariableKeysVb>) lResult.get(1);		
		List<AllocationVariableKeysVb> listACLines = (List<AllocationVariableKeysVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACLines == null || listACLines.isEmpty()) return isUpdateRequired; 
		for(AllocationVariableKeysVb lLine :listACLines){
			if(lSessionLine == null || lSessionLine.isEmpty()){
				lLine.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationVariableKeysVb lLineSessionVb :lSessionLine){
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
	public boolean compareKeyFields(AllocationVariableKeysVb dbObject,AllocationVariableKeysVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getVkSequence().equalsIgnoreCase(scrnObject.getVkSequence()))
			return true;

		return false;
	}	
	public boolean compare(AllocationVariableKeysVb dbObject,AllocationVariableKeysVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getMrlAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getMrlAttributeLevel()) && (scrnObject.getMrlAttributeLevel().equalsIgnoreCase(dbObject.getMrlAttributeLevel())))
		if(!"-1".equalsIgnoreCase(scrnObject.getVkOperand()) && !"-1".equalsIgnoreCase(scrnObject.getVkOperand()) && (scrnObject.getVkOperand().equalsIgnoreCase(dbObject.getVkOperand())))
		if(dbObject.getMrlAttribute().equalsIgnoreCase(scrnObject.getMrlAttribute()))
		if(dbObject.getVkBalType() == scrnObject.getVkBalType())
			if(dbObject.getAllocVkStatus() == scrnObject.getAllocVkStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}	
	private boolean updateRecordModifierProd(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationVarKeyProductVb> lSessionProds = (ArrayList<AllocationVarKeyProductVb>) lResult.get(2);		
		List<AllocationVarKeyProductVb> listACOUCs = (List<AllocationVarKeyProductVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACOUCs == null || listACOUCs.isEmpty()) return isUpdateRequired; 
		for(AllocationVarKeyProductVb lProds :listACOUCs){
			if(lSessionProds == null || lSessionProds.isEmpty()){
				lProds.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationVarKeyProductVb lProdSessionVb :lSessionProds){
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
	public boolean compareKeyFields(AllocationVarKeyProductVb dbObject,AllocationVarKeyProductVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getVkProductSequence().equalsIgnoreCase(scrnObject.getVkProductSequence()))
			return true;

		return false;
	}	
	public boolean compare(AllocationVarKeyProductVb dbObject,AllocationVarKeyProductVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getProductAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getProductAttributeLevel()) && (scrnObject.getProductAttributeLevel().equalsIgnoreCase(dbObject.getProductAttributeLevel())))
		if(dbObject.getStartVkProduct().equalsIgnoreCase(scrnObject.getStartVkProduct()))
			if(dbObject.getEndVkProduct().equalsIgnoreCase(scrnObject.getEndVkProduct()))
		if(dbObject.getVkProductStatus() == scrnObject.getVkProductStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}	
	public void clearVarKeySessionValues(){
		clearDataFromPgnForUser();
	}	
	private void clearDataFromPgnForUser() {
		try {
			AllocationVarKeyOucsVb vobOucsVb= new AllocationVarKeyOucsVb();
			AllocationVariableKeysVb vobjLinesVb = new AllocationVariableKeysVb();
			AllocationVarKeyProductVb vobjProdcutsVb = new AllocationVarKeyProductVb();
			AllocationVarKeySbusVb vobjSbuVb = new AllocationVarKeySbusVb();
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vobOucsVb.setActionId("SC"+currentUserId);
			vobjLinesVb.setActionId("SC"+currentUserId);
			vobjProdcutsVb.setActionId("SC"+currentUserId);
			vobjSbuVb.setActionId("SC"+currentUserId);
			getAllocationVarKeyOucsDao().deletePgnRecord(vobOucsVb);
			getAllocationVarKeyProdDao().deletePgnRecord(vobjProdcutsVb);
			getAllocationVariableKeysDao().deletePgnRecord(vobjLinesVb);
			getAllocationVarKeySbusDao().deletePgnRecord(vobjSbuVb);
			
		} catch (Exception ex) {
			ex.printStackTrace();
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
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationVarKeyOucList());
			lResult.add(vObject.getAllocationVarKeyLineList());
			lResult.add(vObject.getAllocationVarKeyProdList());
			lResult.add(vObject.getAllocationVarKeySbuList());
			exceptionCode.setResponse(lResult);
			clearDataFromPgnForUser();
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationVarKeyOucList());
			lResult.add(clonedObject.getAllocationVarKeyLineList());
			lResult.add(clonedObject.getAllocationVarKeyProdList());
			lResult.add(clonedObject.getAllocationVarKeySbuList());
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
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationVarKeyOucList());
			lResult.add(vObject.getAllocationVarKeyLineList());
			lResult.add(vObject.getAllocationVarKeyProdList());
			lResult.add(vObject.getAllocationVarKeySbuList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationVarKeyOucList());
			lResult.add(clonedObject.getAllocationVarKeyLineList());
			lResult.add(clonedObject.getAllocationVarKeyProdList());
			lResult.add(clonedObject.getAllocationVarKeySbuList());
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	public AllocationVarKeysDao getAllocationVarKeysDao() {
		return allocationVarKeysDao;
	}
	public void setAllocationVarKeysDao(AllocationVarKeysDao allocationVarKeysDao) {
		this.allocationVarKeysDao = allocationVarKeysDao;
	}	
	public List<ReviewResultVb> reviewRecordOuc(AllocationVarKeyOucsVb vObject){
		try{
			List<AllocationVarKeyOucsVb> approvedCollection = getAllocationVarKeyOucsDao().getQueryResultsForReview(vObject,1);
			List<AllocationVarKeyOucsVb> pendingCollection = getAllocationVarKeyOucsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsOucs(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordSbu(AllocationVarKeySbusVb vObject){
		try{
			List<AllocationVarKeySbusVb> approvedCollection = getAllocationVarKeySbusDao().getQueryResultsForReview(vObject,1);
			List<AllocationVarKeySbusVb> pendingCollection = getAllocationVarKeySbusDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsSbus(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordProd(AllocationVarKeyProductVb vObject){
		try{
			List<AllocationVarKeyProductVb> approvedCollection = getAllocationVarKeyProdDao().getQueryResultsForReview(vObject,1);
			List<AllocationVarKeyProductVb> pendingCollection = getAllocationVarKeyProdDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsProd(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
	public List<ReviewResultVb> reviewRecordLine(AllocationVariableKeysVb vObject){
		try{
			List<AllocationVariableKeysVb> approvedCollection = getAllocationVariableKeysDao().getQueryResultsForReview(vObject,1);
			List<AllocationVariableKeysVb> pendingCollection = getAllocationVariableKeysDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsLines(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public ProductAttributeLevelsDao getProductAttributeLevelsDao() {
		return productAttributeLevelsDao;
	}
	public void setProductAttributeLevelsDao(
			ProductAttributeLevelsDao productAttributeLevelsDao) {
		this.productAttributeLevelsDao = productAttributeLevelsDao;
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
	public AllocationVarKeySbusDao getAllocationVarKeySbusDao() {
		return allocationVarKeySbusDao;
	}
	public void setAllocationVarKeySbusDao(
			AllocationVarKeySbusDao allocationVarKeySbusDao) {
		this.allocationVarKeySbusDao = allocationVarKeySbusDao;
	}
}
