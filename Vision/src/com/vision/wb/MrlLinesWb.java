package com.vision.wb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import org.apache.log4j.Logger;




import com.vision.dao.AbstractDao;
import com.vision.dao.MrlAttributeLevelsDao;
import com.vision.dao.MrlBalanceTypesDao;
import com.vision.dao.MrlCalculationsDao;
import com.vision.dao.MrlLinesDao;
import com.vision.dao.MrlMappingsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;

import java.util.Iterator;

import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.MrlBalanceTypesVb;
import com.vision.vb.MrlCalculationsVb;
import com.vision.vb.MrlLinesVb;
import com.vision.vb.MrlMappingsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.NumSubTabVb;

public class MrlLinesWb extends AbstractWorkerBean<MrlLinesVb>{
	private MrlLinesDao mrlLinesDao;
	private MrlBalanceTypesDao mrlBalanceTypesDao;
	private MrlCalculationsDao mrlCalculationsDao;
	private MrlMappingsDao mrlMappingsDao;
	private MrlAttributeLevelsDao mrlAttributeLevelsDao;
	public static Logger logger = Logger.getLogger(MrlLinesWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(21);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(27);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(24);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(29);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<MrlAttributeLevelsVb> list = getMrlAttributeLevelsDao().getMrlAttributeLevels();
			for(MrlAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getMrlAttributeLevel());
				vObject.setDescription(lObject.getMrlAttributeLevel()+" - "+lObject.getMrlAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(28);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("MRL_LINES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<MrlLinesVb> getScreenDao() {
		return mrlLinesDao;
	}

	@Override
	protected void setAtNtValues(MrlLinesVb object) {
		object.setRecordIndicatorNt(7);
		object.setMrlStatusNt(1);
		object.setSourceTypeNt(21);
		object.setMrlTypeNt(27);
		if(object.getMrlBalanceTypeList()!=null){
			for(MrlBalanceTypesVb balTypesVb:object.getMrlBalanceTypeList()){
				balTypesVb.setRecordIndicatorNt(7);
				balTypesVb.setBalTypeNt(24);
				balTypesVb.setMrlBalStatusNt(1);
				balTypesVb.setYtdCalcNt(29);
			}
		}
		if(object.getMrlCalculationsList()!=null){
			for(MrlCalculationsVb calculationsVb:object.getMrlCalculationsList()){
				calculationsVb.setBalTypeNt(24);
				calculationsVb.setRecordIndicatorNt(7);
				calculationsVb.setMrlCalcStatusNt(1);
				calculationsVb.setSourceBalTypeNt(24);
			}
		}
		if(object.getMrlMappingList()!=null){
			for(MrlMappingsVb vobjVb:object.getMrlMappingList()){
				vobjVb.setBalTypeNt(24);
				vobjVb.setRecordIndicatorNt(7);
				vobjVb.setMrlMapStatusNt(1);
			}
		}		
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<MrlLinesVb> approvedCollection, List<MrlLinesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlLine()));
		lResult.add(lMrlLine);
		ReviewResultVb lMrlLineDesc = new ReviewResultVb(rsb.getString("mrlDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlDescription());
		lResult.add(lMrlLineDesc);
		ReviewResultVb lMrlLineShortDesc = new ReviewResultVb(rsb.getString("mrlShortDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlShortDesc());
		lResult.add(lMrlLineShortDesc);
		ReviewResultVb lSourceType = new ReviewResultVb(rsb.getString("sourceType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getSourceType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getSourceType()));
		lResult.add(lSourceType);
		ReviewResultVb lMrlType = new ReviewResultVb(rsb.getString("mrlType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getMrlType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getMrlType()));
		lResult.add(lMrlType);
		ReviewResultVb lMrlContrlLineBs = new ReviewResultVb(rsb.getString("mrlControlLineBs"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlControlLineBs()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlControlLineBs()));
		lResult.add(lMrlContrlLineBs);
		ReviewResultVb lMrlContrlLinePl = new ReviewResultVb(rsb.getString("mrlControlLinePl"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlControlLinePl()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlControlLinePl()));
		lResult.add(lMrlContrlLinePl);		
		ReviewResultVb lMrlArribute1 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 01",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute01()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute01()));
		lResult.add(lMrlArribute1);
		ReviewResultVb lMrlArribute2 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 02",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute02()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute02()));
		lResult.add(lMrlArribute2);
		ReviewResultVb lMrlArribute3 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 03",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute03()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute03()));
		lResult.add(lMrlArribute3);
		ReviewResultVb lMrlArribute4 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 04",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute04()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute04()));
		lResult.add(lMrlArribute4);
		ReviewResultVb lMrlArribute5 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 05",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute05()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute05()));
		lResult.add(lMrlArribute5);	
		ReviewResultVb lMrlArribute6 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 06",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute06()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute06()));
		lResult.add(lMrlArribute6);
		ReviewResultVb lMrlArribute7 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 07",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute07()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute07()));
		lResult.add(lMrlArribute7);
		ReviewResultVb lMrlArribute8 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 08",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute08()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute08()));
		lResult.add(lMrlArribute8);	
		ReviewResultVb lMrlArribute9 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 09",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute09()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute09()));
		lResult.add(lMrlArribute9);		
		ReviewResultVb lMrlArribute10 = new ReviewResultVb(rsb.getString("mrlAttribute")+" 10",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlAttribute10()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlAttribute10()));
		lResult.add(lMrlArribute10);		
		ReviewResultVb lMrlLevelStatus = new ReviewResultVb(rsb.getString("mrlStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMrlStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMrlStatus()));
		lResult.add(lMrlLevelStatus);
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
	public  List<ReviewResultVb> transformToMappingReviewResults(List<MrlMappingsVb> approvedCollection, List<MrlMappingsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getMrlMappingsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMrlMappingsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlLine()));
		lResult.add(lMrlLine);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balanceType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lMgtLine1 = new ReviewResultVb(rsb.getString("mgtLine")+" 01",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine01()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine01()));
		lResult.add(lMgtLine1);
		ReviewResultVb lMgtLine2 = new ReviewResultVb(rsb.getString("mgtLine")+" 02",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine02()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine02()));
		lResult.add(lMgtLine2);
		ReviewResultVb lMgtLine3 = new ReviewResultVb(rsb.getString("mgtLine")+" 03",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine03()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine03()));
		lResult.add(lMgtLine3);
		ReviewResultVb lMgtLine4 = new ReviewResultVb(rsb.getString("mgtLine")+" 04",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine04()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine04()));
		lResult.add(lMgtLine4);
		ReviewResultVb lMgtLine5 = new ReviewResultVb(rsb.getString("mgtLine")+" 05",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine05()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine05()));
		lResult.add(lMgtLine5);	
		ReviewResultVb lMgtLine6 = new ReviewResultVb(rsb.getString("mgtLine")+" 06",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine06()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine06()));
		lResult.add(lMgtLine6);
		ReviewResultVb lMgtLine7 = new ReviewResultVb(rsb.getString("mgtLine")+" 07",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine07()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine07()));
		lResult.add(lMgtLine7);
		ReviewResultVb lMgtLine8 = new ReviewResultVb(rsb.getString("mgtLine")+" 08",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine08()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine08()));
		lResult.add(lMgtLine8);	
		ReviewResultVb lMgtLine9 = new ReviewResultVb(rsb.getString("mgtLine")+" 09",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine09()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine09()));
		lResult.add(lMgtLine9);		
		ReviewResultVb lMgtLine10 = new ReviewResultVb(rsb.getString("mgtLine")+" 10",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine10()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine10()));
		lResult.add(lMgtLine10);		
		ReviewResultVb lMgtLine11 = new ReviewResultVb(rsb.getString("mgtLine")+" 11",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine11()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine11()));
		lResult.add(lMgtLine11);
		ReviewResultVb lMgtLine12 = new ReviewResultVb(rsb.getString("mgtLine")+" 12",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine12()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine12()));
		lResult.add(lMgtLine12);
		ReviewResultVb lMgtLine13 = new ReviewResultVb(rsb.getString("mgtLine")+" 13",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine13()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine13()));
		lResult.add(lMgtLine13);
		ReviewResultVb lMgtLine14 = new ReviewResultVb(rsb.getString("mgtLine")+" 14",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine14()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine14()));
		lResult.add(lMgtLine14);
		ReviewResultVb lMgtLine15 = new ReviewResultVb(rsb.getString("mgtLine")+" 15",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine15()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine15()));
		lResult.add(lMgtLine15);
		ReviewResultVb lMgtLine16 = new ReviewResultVb(rsb.getString("mgtLine")+" 16",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine16()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine16()));
		lResult.add(lMgtLine16);
		ReviewResultVb lMgtLine17 = new ReviewResultVb(rsb.getString("mgtLine")+" 17",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine17()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine17()));
		lResult.add(lMgtLine17);
		ReviewResultVb lMgtLine18 = new ReviewResultVb(rsb.getString("mgtLine")+" 18",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine18()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine18()));
		lResult.add(lMgtLine18);
		ReviewResultVb lMgtLine19 = new ReviewResultVb(rsb.getString("mgtLine")+" 19",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine19()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine19()));
		lResult.add(lMgtLine19);
		ReviewResultVb lMgtLine20 = new ReviewResultVb(rsb.getString("mgtLine")+" 20",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMgtLine20()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMgtLine20()));
		lResult.add(lMgtLine20);
		ReviewResultVb lMrlLevelStatus = new ReviewResultVb(rsb.getString("mgtStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMrlMapStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMrlMapStatus()));
		lResult.add(lMrlLevelStatus);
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
	public List<ReviewResultVb> transformToBalTypeReviewResults(List<MrlBalanceTypesVb> approvedCollection, List<MrlBalanceTypesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getMrlBalanceTypesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMrlBalanceTypesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlLine()));
		lResult.add(lMrlLine);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);		
		ReviewResultVb lYtdCalc = new ReviewResultVb(rsb.getString("ytdCalc"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5),pendingCollection.get(0).getYtdCalc()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5),approvedCollection.get(0).getYtdCalc()));
		lResult.add(lYtdCalc);		
		ReviewResultVb lSignChange = new ReviewResultVb(rsb.getString("signChange"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSignChange() == "-1"?"":String.valueOf(pendingCollection.get(0).getSignChange()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSignChange() == "-1"?"":String.valueOf(approvedCollection.get(0).getSignChange()));
		lResult.add(lSignChange);
		ReviewResultVb lBetterWorseInd = new ReviewResultVb(rsb.getString("betterWorseInd"),"B".equalsIgnoreCase(pendingCollection.get(0).getBetterWorseInd())?rsb.getString("better"):rsb.getString("worse"),
				("B".equalsIgnoreCase(approvedCollection.get(0).getBetterWorseInd())?rsb.getString("better"):rsb.getString("worse")));
		lResult.add(lBetterWorseInd);
		ReviewResultVb lConversion = new ReviewResultVb(rsb.getString("conversion"),"Y".equalsIgnoreCase(pendingCollection.get(0).getConversion())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getConversion())?rsb.getString("yes"):rsb.getString("no")));
		lResult.add(lConversion);
		ReviewResultVb lMrlBalStatus = new ReviewResultVb(rsb.getString("mrlBalStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMrlBalStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMrlBalStatus()));
		lResult.add(lMrlBalStatus);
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
	public List<ReviewResultVb> transformToCalculationReviewResults(List<MrlCalculationsVb> approvedCollection, List<MrlCalculationsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getMrlCalculationsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMrlCalculationsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlLine()));
		lResult.add(lMrlLine);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lMrlSequence = new ReviewResultVb(rsb.getString("mrlSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlSequence()));
		lResult.add(lMrlSequence);		
		ReviewResultVb lOperand = new ReviewResultVb(rsb.getString("operand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOperand() == "-1"?"":String.valueOf(pendingCollection.get(0).getOperand()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOperand() == "-1"?"":String.valueOf(approvedCollection.get(0).getOperand()));
		lResult.add(lOperand);
		ReviewResultVb lMrlLineStart = new ReviewResultVb(rsb.getString("sourceMrlLineStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getSourceMrlLineStart()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getSourceMrlLineStart()));
		lResult.add(lMrlLineStart);		
		ReviewResultVb lMrlLineEnd = new ReviewResultVb(rsb.getString("sourceMrlLineEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getSourceMrlLineEnd()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getSourceMrlLineEnd()));
		lResult.add(lMrlLineEnd);
		ReviewResultVb lSourceBalType = new ReviewResultVb(rsb.getString("sourceBalType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getSourceBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getSourceBalType()));
		lResult.add(lSourceBalType);		
		ReviewResultVb lMrlConstant = new ReviewResultVb(rsb.getString("mrlConstant"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlConstant() == "-1"?"":String.valueOf(pendingCollection.get(0).getMrlConstant()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlConstant() == "-1"?"":String.valueOf(approvedCollection.get(0).getMrlConstant()));
		lResult.add(lMrlConstant);
		ReviewResultVb lPeriodYear = new ReviewResultVb(rsb.getString("periodYear"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPeriodYear() == "-1"?"":String.valueOf(pendingCollection.get(0).getPeriodYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPeriodYear() == "-1"?"":String.valueOf(approvedCollection.get(0).getPeriodYear()));
		lResult.add(lPeriodYear);
		ReviewResultVb lPeriodMonth = new ReviewResultVb(rsb.getString("periodMonth"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPeriodMonth() == "-1"?"":String.valueOf(pendingCollection.get(0).getPeriodMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPeriodMonth() == "-1"?"":String.valueOf(approvedCollection.get(0).getPeriodMonth()));
		lResult.add(lPeriodMonth);		
		ReviewResultVb lMrlCalcStatus = new ReviewResultVb(rsb.getString("mrlCalcStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMrlCalcStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMrlCalcStatus()));
		lResult.add(lMrlCalcStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getRecordIndicator()));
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
	protected void setVerifReqDeleteType(MrlLinesVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("MRL_LINES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	public ExceptionCode getQueryResults(MrlLinesVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<MrlLinesVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, Constants.QUERY, "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			MrlLinesVb vObjectTemp = collTemp.get(0);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			MrlBalanceTypesVb balTypesVb = new MrlBalanceTypesVb();
			MrlMappingsVb mappingsVb = new MrlMappingsVb();
			balTypesVb.setMrlLine(vObject.getMrlLine());
			balTypesVb.setVerificationRequired(vObject.isVerificationRequired());
			List<MrlBalanceTypesVb> balanceTypes = getMrlBalanceTypesDao().getQueryResults(balTypesVb,1);
			mappingsVb.setMrlLine(vObject.getMrlLine());
			mappingsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<MrlMappingsVb> mrlMappings = getMrlMappingsDao().getQueryResults(mappingsVb, 1);
			MrlCalculationsVb mrlCalcVb = new MrlCalculationsVb();
			mrlCalcVb.setMrlLine(vObject.getMrlLine());
			mrlCalcVb.setVerificationRequired(vObject.isVerificationRequired());			
			List<MrlCalculationsVb> mrlCalculationsList = getMrlCalculationsDao().getQueryResults(mrlCalcVb,1);
			if(mrlCalculationsList!=null && mrlCalculationsList.size()>0){
				vObjectTemp.setMrlCalculationsList(mrlCalculationsList);
				arrListLocal = (calculationsGroupByBalanceType(mrlCalculationsList,arrListLocal));
			}
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			vObjectTemp.setMrlMappingList(mrlMappings);
			doSetDesctiptionsAfterQuery(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, Constants.QUERY, "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(balanceTypes);
			exceptionCode.setRequest(arrListLocal);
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
	public ExceptionCode insertRecord(MrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlLinesVb> deepCopy = new DeepCopy<MrlLinesVb>();
		MrlLinesVb clonedObject = null;
		try
		{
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
			ArrayList<Object> arrListLocal = new ArrayList<Object>();	
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getMrlCalculationsList(),arrListLocal);
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setResponse(vObject.getMrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(clonedObject.getMrlCalculationsList()!=null)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getMrlCalculationsList(),arrListLocal);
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
	public ExceptionCode modifyRecord(MrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlLinesVb> deepCopy = new DeepCopy<MrlLinesVb>();
		MrlLinesVb clonedObject = null;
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
			ArrayList<Object> arrListLocal = new ArrayList<Object>();			
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getMrlCalculationsList(),arrListLocal);
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setResponse(vObject.getMrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getMrlCalculationsList(),arrListLocal);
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
	public ExceptionCode reject(MrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlLinesVb> deepCopy = new DeepCopy<MrlLinesVb>();
		MrlLinesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();			
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getMrlCalculationsList(),arrListLocal);
			exceptionCode.setResponse(vObject.getMrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getMrlCalculationsList(),arrListLocal);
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
	public ExceptionCode approve(MrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlLinesVb> deepCopy = new DeepCopy<MrlLinesVb>();
		MrlLinesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = doValidate(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();			
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)	
				arrListLocal = calculationsGroupByBalanceType(vObject.getMrlCalculationsList(),arrListLocal);
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setResponse(vObject.getMrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)	
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getMrlCalculationsList(),arrListLocal);
			exceptionCode.setRequest(arrListLocal);			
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
	public ExceptionCode deleteRecord(MrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlLinesVb> deepCopy = new DeepCopy<MrlLinesVb>();
		MrlLinesVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
/*			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}*/
			exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();			
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getMrlCalculationsList(),arrListLocal);
			exceptionCode.setResponse(vObject.getMrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getMrlCalculationsList()!= null && vObject.getMrlCalculationsList().size()>0)	
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getMrlCalculationsList(),arrListLocal);
			exceptionCode.setRequest(arrListLocal);			
			return exceptionCode;
		}
	}	
	
	public MrlLinesDao getMrlLinesDao() {
		return mrlLinesDao;
	}
	public void setMrlLinesDao(MrlLinesDao mrlLinesDao) {
		this.mrlLinesDao = mrlLinesDao;
	}
	public MrlBalanceTypesDao getMrlBalanceTypesDao() {
		return mrlBalanceTypesDao;
	}
	public void setMrlBalanceTypesDao(MrlBalanceTypesDao mrlBalanceTypesDao) {
		this.mrlBalanceTypesDao = mrlBalanceTypesDao;
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(MrlLinesVb dObject){
		try
		{
			dObject.setMrlControlLineBsDesc(getMrlLinesDao().getMRLControlLineBsDesc(dObject));
			dObject.setMrlControlLinePlDesc(getMrlLinesDao().getMRLControlLinePlDesc(dObject));
			List<String> listAttributes=new ArrayList<String>();
			if(dObject.getMrlAttribute01()!=null && !dObject.getMrlAttribute01().isEmpty())listAttributes.add(dObject.getMrlAttribute01());
			if(dObject.getMrlAttribute02()!=null && !dObject.getMrlAttribute02().isEmpty())listAttributes.add(dObject.getMrlAttribute02());
			if(dObject.getMrlAttribute03()!=null && !dObject.getMrlAttribute03().isEmpty())listAttributes.add(dObject.getMrlAttribute03());
			if(dObject.getMrlAttribute04()!=null && !dObject.getMrlAttribute04().isEmpty())listAttributes.add(dObject.getMrlAttribute04());
			if(dObject.getMrlAttribute05()!=null && !dObject.getMrlAttribute05().isEmpty())listAttributes.add(dObject.getMrlAttribute05());
			if(dObject.getMrlAttribute06()!=null && !dObject.getMrlAttribute06().isEmpty())listAttributes.add(dObject.getMrlAttribute06());
			if(dObject.getMrlAttribute07()!=null && !dObject.getMrlAttribute07().isEmpty())listAttributes.add(dObject.getMrlAttribute07());
			if(dObject.getMrlAttribute08()!=null && !dObject.getMrlAttribute08().isEmpty())listAttributes.add(dObject.getMrlAttribute08());
			if(dObject.getMrlAttribute09()!=null && !dObject.getMrlAttribute09().isEmpty())listAttributes.add(dObject.getMrlAttribute09());
			if(dObject.getMrlAttribute10()!=null && !dObject.getMrlAttribute10().isEmpty())listAttributes.add(dObject.getMrlAttribute10());
			
			Map<String,String> mapAttributes=getMrlLinesDao().getAttributeDesc(listAttributes, dObject.isVerificationRequired());
			if(mapAttributes==null || mapAttributes.size()==0)return;
			
			dObject.setMrlAttribute01Desc(mapAttributes.containsKey(dObject.getMrlAttribute01())?mapAttributes.get(dObject.getMrlAttribute01()):"");
			dObject.setMrlAttribute02Desc(mapAttributes.containsKey(dObject.getMrlAttribute02())?mapAttributes.get(dObject.getMrlAttribute02()):"");
			dObject.setMrlAttribute03Desc(mapAttributes.containsKey(dObject.getMrlAttribute03())?mapAttributes.get(dObject.getMrlAttribute03()):"");
			dObject.setMrlAttribute04Desc(mapAttributes.containsKey(dObject.getMrlAttribute04())?mapAttributes.get(dObject.getMrlAttribute04()):"");
			dObject.setMrlAttribute05Desc(mapAttributes.containsKey(dObject.getMrlAttribute05())?mapAttributes.get(dObject.getMrlAttribute05()):"");
			dObject.setMrlAttribute06Desc(mapAttributes.containsKey(dObject.getMrlAttribute06())?mapAttributes.get(dObject.getMrlAttribute06()):"");
			dObject.setMrlAttribute07Desc(mapAttributes.containsKey(dObject.getMrlAttribute07())?mapAttributes.get(dObject.getMrlAttribute07()):"");
			dObject.setMrlAttribute08Desc(mapAttributes.containsKey(dObject.getMrlAttribute08())?mapAttributes.get(dObject.getMrlAttribute08()):"");
			dObject.setMrlAttribute09Desc(mapAttributes.containsKey(dObject.getMrlAttribute09())?mapAttributes.get(dObject.getMrlAttribute09()):"");
			dObject.setMrlAttribute10Desc(mapAttributes.containsKey(dObject.getMrlAttribute10())?mapAttributes.get(dObject.getMrlAttribute10()):"");
		}catch(Exception ex){
			ex.printStackTrace();
		}
	}
	private ArrayList<Object> calculationsGroupByBalanceType(List listCalculations,ArrayList<Object> arrListLocal){
		Map map=new HashMap<String, List>();
		Set set=new HashSet<String>();
		for (Iterator iterator = listCalculations.iterator(); iterator.hasNext();){
			MrlCalculationsVb mrlCalculationsVb = (MrlCalculationsVb) iterator.next();
			if(mrlCalculationsVb.getBalType()!=-1){
				set.add(""+mrlCalculationsVb.getBalType());
			}
		}
		List list = new ArrayList(set);
		Collections.sort(list);
		for (Iterator iterator = list.iterator(); iterator.hasNext();) {
			String strBalType = (String) iterator.next();
			List listObjCalculations=new ArrayList<MrlCalculationsVb>();
			for (int i = 0; i < listCalculations.size(); i++) {
				MrlCalculationsVb mrlCalculationsVb = (MrlCalculationsVb) listCalculations.get(i);
				if(strBalType.equals(""+mrlCalculationsVb.getBalType())){
					listObjCalculations.add(mrlCalculationsVb);
				}
			}
			arrListLocal.add(listObjCalculations); 
			map.put(strBalType, listObjCalculations);
		}
		
		return arrListLocal;
		
	}	
	public MrlCalculationsDao getMrlCalculationsDao() {
		return mrlCalculationsDao;
	}
	public void setMrlCalculationsDao(MrlCalculationsDao mrlCalculationsDao) {
		this.mrlCalculationsDao = mrlCalculationsDao;
	}	
	@Override
	protected ExceptionCode doValidate(MrlLinesVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode = getMrlLinesDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getMrlLinesDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getMrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}
	public List<ReviewResultVb> reviewRecordBalType(MrlBalanceTypesVb vObject){
		try{
			List<MrlBalanceTypesVb> approvedCollection = getMrlBalanceTypesDao().getQueryResultsForReview(vObject,1);
			List<MrlBalanceTypesVb> pendingCollection = getMrlBalanceTypesDao().getQueryResultsForReview(vObject,0);
			return transformToBalTypeReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecord(MrlLinesVb vObject){
		try{
			List<MrlLinesVb> approvedCollection = getScreenDao().getQueryResultsForReview(vObject,1);
			List<MrlLinesVb> pendingCollection = getScreenDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordCalculation(MrlCalculationsVb vObject){
		try{
			List<MrlCalculationsVb> approvedCollection = getMrlCalculationsDao().getQueryResultsForReview(vObject,1);
			List<MrlCalculationsVb> pendingCollection = getMrlCalculationsDao().getQueryResultsForReview(vObject,0);
			return transformToCalculationReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordMapping(MrlMappingsVb vObject){
		try{
			List<MrlMappingsVb> approvedCollection = getMrlMappingsDao().getQueryResultsForReview(vObject,1);
			List<MrlMappingsVb> pendingCollection = getMrlMappingsDao().getQueryResultsForReview(vObject,0);
			return transformToMappingReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
	public MrlMappingsDao getMrlMappingsDao() {
		return mrlMappingsDao;
	}
	public void setMrlMappingsDao(MrlMappingsDao mrlMappingsDao) {
		this.mrlMappingsDao = mrlMappingsDao;
	}
	public MrlAttributeLevelsDao getMrlAttributeLevelsDao() {
		return mrlAttributeLevelsDao;
	}
	public void setMrlAttributeLevelsDao(MrlAttributeLevelsDao mrlAttributeLevelsDao) {
		this.mrlAttributeLevelsDao = mrlAttributeLevelsDao;
	}	
}