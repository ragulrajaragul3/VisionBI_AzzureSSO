package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.OucAttributeLevelsDao;
import com.vision.dao.OucCodesDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucCodesVb;
import com.vision.vb.OucLevelVb;
import com.vision.vb.OucLevelsVb;
import com.vision.vb.ReviewResultVb;

public class OucCodesWb extends AbstractWorkerBean<OucCodesVb>{
	private OucCodesDao oucCodesDao;
	private OucLevelsWb oucLevelsWb;
	private OucAttributeLevelsDao oucAttributeLevelsDao;
	public static Logger logger = Logger.getLogger(OucCodesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(36);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<OucAttributeLevelsVb> list = getOucAttributeLevelsDao().getOucAttributeLevels();
			for(OucAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getOucAttributeLevel());
				vObject.setDescription(lObject.getOucAttributeLevel()+" - "+lObject.getOucAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("OUC_CODES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<OucCodesVb> approvedCollection, List<OucCodesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lLegalVehicle = new ReviewResultVb(rsb.getString("legalVehicle"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
		lResult.add(lLegalVehicle);
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		ReviewResultVb lShortDesc = new ReviewResultVb(rsb.getString("oucShortDescription"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucShortDesc());
		lResult.add(lShortDesc);
		ReviewResultVb lVisionDesc = new ReviewResultVb(rsb.getString("oucDescription"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucDescription());
		lResult.add(lVisionDesc);		
		ReviewResultVb lRegionProvince = new ReviewResultVb(rsb.getString("regionProvince"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRegionProvince(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRegionProvince());
		lResult.add(lRegionProvince);		
		ReviewResultVb lRegularityVehicle = new ReviewResultVb(rsb.getString("regulatoryVehicle"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRegulatoryVehicleDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRegulatoryVehicleDesc());
		lResult.add(lRegularityVehicle);		
		ReviewResultVb lOucType = new ReviewResultVb(rsb.getString("oucType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getOucType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getOucType()));
		lResult.add(lOucType);
		ReviewResultVb lOucProduct = new ReviewResultVb(rsb.getString("oucproduct"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucProduct());
		lResult.add(lOucProduct);		
		ReviewResultVb lCustomerSeqment = new ReviewResultVb(rsb.getString("customerSegment"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerSegment(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerSegment());
		lResult.add(lCustomerSeqment);		
		ReviewResultVb lMisCountry = new ReviewResultVb(rsb.getString("misCountry"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMisCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMisCountry());
		lResult.add(lMisCountry);
		ReviewResultVb lMisLebook = new ReviewResultVb(rsb.getString("misLEBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMisLebook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMisLebook());
		lResult.add(lMisLebook);
		ReviewResultVb lOucLevel1 = new ReviewResultVb(rsb.getString("oucLevel") +" "+ +0+""+1+"",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucLevel01(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucLevel01());
		lResult.add(lOucLevel1);		
		ReviewResultVb lOucAttrt1 = new ReviewResultVb(rsb.getString("oucAttribute") +" "+ +0+""+1+"",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttribute01(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttribute01());
		lResult.add(lOucAttrt1);		
		ReviewResultVb lOucAttrt2 = new ReviewResultVb(rsb.getString("oucAttribute") +" "+ +0+""+2+"",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttribute02(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttribute02());
		lResult.add(lOucAttrt2);
		ReviewResultVb lOucAttrt3 = new ReviewResultVb(rsb.getString("oucAttribute") +" "+ +0+""+3+"",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttribute03(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttribute03());
		lResult.add(lOucAttrt3);
		ReviewResultVb lOucAttrt4 = new ReviewResultVb(rsb.getString("oucAttribute") +" "+ +0+""+4+"",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttribute04(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttribute04());
		lResult.add(lOucAttrt4);
		ReviewResultVb lOucAttrt5 = new ReviewResultVb(rsb.getString("oucAttribute") +" "+ +0+""+5+"",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttribute05(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttribute05());
		lResult.add(lOucAttrt5);
		ReviewResultVb lConfidentilaty = new ReviewResultVb(rsb.getString("confidentiality"),"Y".equalsIgnoreCase(pendingCollection.get(0).getConfidentiality())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getConfidentiality())?"Yes":"No"));
		lResult.add(lConfidentilaty);
		ReviewResultVb lDropContractId = new ReviewResultVb(rsb.getString("dropContractId"),"Y".equalsIgnoreCase(pendingCollection.get(0).getDropContractId())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getDropContractId())?"Yes":"No"));
		lResult.add(lDropContractId);		
		ReviewResultVb lGroupCustId = new ReviewResultVb(rsb.getString("groupCustomerId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGroupCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGroupCustomerId());
		lResult.add(lGroupCustId);	
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lPrimaryCid = new ReviewResultVb(rsb.getString("primaryId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPrimaryId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPrimaryId());
		lResult.add(lPrimaryCid);
		ReviewResultVb lBussGroup = new ReviewResultVb(rsb.getString("businessGroup"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBusinessGroup(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBusinessGroup());
		lResult.add(lBussGroup);
		ReviewResultVb lOucCodeStatus = new ReviewResultVb(rsb.getString("oucStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getOucStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getOucStatus()));
		lResult.add(lOucCodeStatus);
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
	protected AbstractDao<OucCodesVb> getScreenDao() {
		return oucCodesDao;
	}

	@Override
	protected void setAtNtValues(OucCodesVb vObject) {
		vObject.setRecordIndicatorNt(7);
		vObject.setOucStatusNt(1);
		vObject.setOucTypeNt(36);
	}
	@Override
	protected void setVerifReqDeleteType(OucCodesVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("OUC_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	public OucCodesDao getOucCodesDao() {
		return oucCodesDao;
	}
	public void setOucCodesDao(OucCodesDao oucCodesDao) {
		this.oucCodesDao = oucCodesDao;
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(OucCodesVb vObject){
		OucLevelsVb oucLevelsVb = new OucLevelsVb();
		OucLevelVb tempOucLevel = new OucLevelVb();
		tempOucLevel.setOucCurrentLevel(vObject.getOucLevel01());
		oucLevelsVb.setOucLevel01Vb(tempOucLevel);
		ExceptionCode exceptionCode = getOucLevelsWb().getQueryResults(oucLevelsVb);
		if(exceptionCode != null && exceptionCode.getErrorCode()==1){
			OucLevelsVb oucLevelsTempVb = (OucLevelsVb) exceptionCode.getOtherInfo();
			vObject.setOucLevel1Desc(oucLevelsTempVb.getOucLevel01Vb().getOucCurrentLevelDesc());
			vObject.setOucLevel2Desc(oucLevelsTempVb.getOucLevel02Vb().getOucCurrentLevelDesc());
			vObject.setOucLevel3Desc(oucLevelsTempVb.getOucLevel03Vb().getOucCurrentLevelDesc());
			vObject.setOucLevel4Desc(oucLevelsTempVb.getOucLevel04Vb().getOucCurrentLevelDesc());
			vObject.setOucLevel5Desc(oucLevelsTempVb.getOucLevel04Vb().getOucNextLevelDesc());
			
			vObject.setOucLevel01(oucLevelsTempVb.getOucLevel01Vb().getOucCurrentLevel());
			vObject.setOucLevel02(oucLevelsTempVb.getOucLevel02Vb().getOucCurrentLevel());
			vObject.setOucLevel03(oucLevelsTempVb.getOucLevel03Vb().getOucCurrentLevel());
			vObject.setOucLevel04(oucLevelsTempVb.getOucLevel04Vb().getOucCurrentLevel());
			vObject.setOucLevel05(oucLevelsTempVb.getOucLevel04Vb().getOucNextLevel());
		}
/*		List<OucCodesVb> lResult = null;
		lResult = getOucCodesDao().getQuertyLevels(vObject,0);
		if(lResult==null || lResult.size()==0)
			lResult = getOucCodesDao().getQuertyLevels(vObject,1);
		if(lResult != null && !lResult.isEmpty()){
			vObject.setOucLevel1Desc(lResult.get(0).getOucLevel1Desc());
			vObject.setOucLevel2Desc(lResult.get(0).getOucLevel2Desc());
			vObject.setOucLevel3Desc(lResult.get(0).getOucLevel3Desc());
			vObject.setOucLevel4Desc(lResult.get(0).getOucLevel4Desc());
			vObject.setOucLevel5Desc(lResult.get(0).getOucLevel5Desc());
			vObject.setOucLevel02(lResult.get(0).getOucLevel02());
			vObject.setOucLevel03(lResult.get(0).getOucLevel03());
			vObject.setOucLevel04(lResult.get(0).getOucLevel04());
			vObject.setOucLevel05(lResult.get(0).getOucLevel05());
		}*/
	}
	public OucAttributeLevelsDao getOucAttributeLevelsDao() {
		return oucAttributeLevelsDao;
	}
	public void setOucAttributeLevelsDao(OucAttributeLevelsDao oucAttributeLevelsDao) {
		this.oucAttributeLevelsDao = oucAttributeLevelsDao;
	}
	public OucLevelsWb getOucLevelsWb() {
		return oucLevelsWb;
	}
	public void setOucLevelsWb(OucLevelsWb oucLevelsWb) {
		this.oucLevelsWb = oucLevelsWb;
	}
}
