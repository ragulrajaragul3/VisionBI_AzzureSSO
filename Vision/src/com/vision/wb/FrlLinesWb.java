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
import com.vision.dao.FrlAttributeLevelsDao;
import com.vision.dao.FrlBalanceTypesDao;
import com.vision.dao.FrlCalculationsDao;
import com.vision.dao.FrlLinesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;

import java.util.Iterator;

import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.FrlBalanceTypesVb;
import com.vision.vb.FrlCalculationsVb;
import com.vision.vb.FrlLinesVb;
import com.vision.vb.MrlCalculationsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class FrlLinesWb extends AbstractWorkerBean<FrlLinesVb>{
	private FrlLinesDao frlLinesDao;
	private FrlBalanceTypesDao frlBalanceTypesDao;
	private FrlCalculationsDao frlCalculationsDao;
	private FrlAttributeLevelsDao frlAttributeLevelsDao;
	public static Logger logger = Logger.getLogger(FrlLinesWb.class);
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
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(25);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(24);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(29);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<FrlAttributeLevelsVb> list = getFrlAttributeLevelsDao().getFrlAttributeLevels();
			for(FrlAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getFrlAttributeLevel());
				vObject.setDescription(lObject.getFrlAttributeLevel()+" - "+lObject.getFrlAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(26);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FRL_LINES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<FrlLinesVb> getScreenDao() {
		return frlLinesDao;
	}

	@Override
	protected void setAtNtValues(FrlLinesVb object) {
		object.setRecordIndicatorNt(7);
		object.setFrlStatusNt(1);
		object.setSourceTypeNt(21);
		object.setFrlTypeNt(25);
		for(FrlBalanceTypesVb balTypesVb:object.getFrlBalanceTypeList()){
			balTypesVb.setRecordIndicatorNt(7);
			balTypesVb.setBalTypeNt(24);
			balTypesVb.setFrlBalStatusNt(1);
			balTypesVb.setYtdCalcNt(29);
		}
		if(object.getFrlCalculationsList()!=null){
			for(FrlCalculationsVb calculationsVb:object.getFrlCalculationsList()){
				calculationsVb.setBalTypeNt(24);
				calculationsVb.setRecordIndicatorNt(7);
				calculationsVb.setFrlCalcStatusNt(1);
				calculationsVb.setSourceBalTypeNt(24);
			}
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<FrlLinesVb> approvedCollection, List<FrlLinesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lFrlLine = new ReviewResultVb(rsb.getString("frlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlLine()));
		lResult.add(lFrlLine);
		ReviewResultVb lFrlLineDesc = new ReviewResultVb(rsb.getString("frlDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlDescription());
		lResult.add(lFrlLineDesc);
		ReviewResultVb lFrlLineShortDesc = new ReviewResultVb(rsb.getString("frlShortDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlShortDesc());
		lResult.add(lFrlLineShortDesc);
		ReviewResultVb lSourceType = new ReviewResultVb(rsb.getString("sourceType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getSourceType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getSourceType()));
		lResult.add(lSourceType);
		ReviewResultVb lFrlType = new ReviewResultVb(rsb.getString("frlType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getFrlType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getFrlType()));
		lResult.add(lFrlType);
		ReviewResultVb lMrlContrlLine = new ReviewResultVb(rsb.getString("mrlControlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMrlControlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMrlControlLine()));
		lResult.add(lMrlContrlLine);
		ReviewResultVb lFrlArribute1 = new ReviewResultVb(rsb.getString("frlAttribute")+" 01",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute01()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute01()));
		lResult.add(lFrlArribute1);
		ReviewResultVb lFrlArribute2 = new ReviewResultVb(rsb.getString("frlAttribute")+" 02",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute02()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute02()));
		lResult.add(lFrlArribute2);
		ReviewResultVb lFrlArribute3 = new ReviewResultVb(rsb.getString("frlAttribute")+" 03",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute03()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute03()));
		lResult.add(lFrlArribute3);
		ReviewResultVb lFrlArribute4 = new ReviewResultVb(rsb.getString("frlAttribute")+" 04",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute04()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute04()));
		lResult.add(lFrlArribute4);
		ReviewResultVb lFrlArribute5 = new ReviewResultVb(rsb.getString("frlAttribute")+" 05",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute05()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute05()));
		lResult.add(lFrlArribute5);	
		ReviewResultVb lFrlArribute6 = new ReviewResultVb(rsb.getString("frlAttribute")+" 06",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute06()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute06()));
		lResult.add(lFrlArribute6);
		ReviewResultVb lFrlArribute7 = new ReviewResultVb(rsb.getString("frlAttribute")+" 07",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute07()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute07()));
		lResult.add(lFrlArribute7);
		ReviewResultVb lFrlArribute8 = new ReviewResultVb(rsb.getString("frlAttribute")+" 08",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute08()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute08()));
		lResult.add(lFrlArribute8);	
		ReviewResultVb lFrlArribute9 = new ReviewResultVb(rsb.getString("frlAttribute")+" 09",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute09()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute09()));
		lResult.add(lFrlArribute9);		
		ReviewResultVb lFrlArribute10 = new ReviewResultVb(rsb.getString("frlAttribute")+" 10",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute10()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute10()));
		lResult.add(lFrlArribute10);		
		ReviewResultVb lFrlArribute11 = new ReviewResultVb(rsb.getString("frlAttribute")+" 11",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute11()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute11()));
		lResult.add(lFrlArribute11);
		ReviewResultVb lFrlArribute12 = new ReviewResultVb(rsb.getString("frlAttribute")+" 12",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute12()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute12()));
		lResult.add(lFrlArribute12);
		ReviewResultVb lFrlArribute13 = new ReviewResultVb(rsb.getString("frlAttribute")+" 13",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute13()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute13()));
		lResult.add(lFrlArribute13);
		ReviewResultVb lFrlArribute14 = new ReviewResultVb(rsb.getString("frlAttribute")+" 14",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute14()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute14()));
		lResult.add(lFrlArribute14);
		ReviewResultVb lFrlArribute15 = new ReviewResultVb(rsb.getString("frlAttribute")+" 15",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute15()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute15()));
		lResult.add(lFrlArribute15);
		ReviewResultVb lFrlArribute16 = new ReviewResultVb(rsb.getString("frlAttribute")+" 16",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute16()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute16()));
		lResult.add(lFrlArribute16);
		ReviewResultVb lFrlArribute17 = new ReviewResultVb(rsb.getString("frlAttribute")+" 17",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute17()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute17()));
		lResult.add(lFrlArribute17);
		ReviewResultVb lFrlArribute18 = new ReviewResultVb(rsb.getString("frlAttribute")+" 18",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute18()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute18()));
		lResult.add(lFrlArribute18);
		ReviewResultVb lFrlArribute19 = new ReviewResultVb(rsb.getString("frlAttribute")+" 19",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute19()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute19()));
		lResult.add(lFrlArribute19);
		ReviewResultVb lFrlArribute20 = new ReviewResultVb(rsb.getString("frlAttribute")+" 20",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute20()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute20()));
		lResult.add(lFrlArribute20);
		ReviewResultVb lFrlArribute21 = new ReviewResultVb(rsb.getString("frlAttribute")+" 21",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute21()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute21()));
		lResult.add(lFrlArribute21);
		ReviewResultVb lFrlArribute22 = new ReviewResultVb(rsb.getString("frlAttribute")+" 22",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute22()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute22()));
		lResult.add(lFrlArribute22);
		ReviewResultVb lFrlArribute23 = new ReviewResultVb(rsb.getString("frlAttribute")+" 23",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute23()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute23()));
		lResult.add(lFrlArribute23);
		ReviewResultVb lFrlArribute24 = new ReviewResultVb(rsb.getString("frlAttribute")+" 24",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute24()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute24()));
		lResult.add(lFrlArribute24);
		ReviewResultVb lFrlArribute25 = new ReviewResultVb(rsb.getString("frlAttribute")+" 25",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute25()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute25()));
		lResult.add(lFrlArribute25);		
		ReviewResultVb lFrlArribute26 = new ReviewResultVb(rsb.getString("frlAttribute")+" 26",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute26()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute26()));
		lResult.add(lFrlArribute26);
		ReviewResultVb lFrlArribute27 = new ReviewResultVb(rsb.getString("frlAttribute")+" 27",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute27()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute27()));
		lResult.add(lFrlArribute27);		
		ReviewResultVb lFrlArribute28 = new ReviewResultVb(rsb.getString("frlAttribute")+" 28",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute28()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute28()));
		lResult.add(lFrlArribute28);
		ReviewResultVb lFrlArribute29 = new ReviewResultVb(rsb.getString("frlAttribute")+" 29",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute29()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute29()));
		lResult.add(lFrlArribute29);
		ReviewResultVb lFrlArribute30 = new ReviewResultVb(rsb.getString("frlAttribute")+" 30",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlAttribute30()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlAttribute30()));
		lResult.add(lFrlArribute30);		
		ReviewResultVb lFrlLevelStatus = new ReviewResultVb(rsb.getString("frlStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFrlStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFrlStatus()));
		lResult.add(lFrlLevelStatus);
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
	public List<ReviewResultVb> transformToBalTypeReviewResults(List<FrlBalanceTypesVb> approvedCollection, List<FrlBalanceTypesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getFrlBalanceTypesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getFrlBalanceTypesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ReviewResultVb lFrlLine = new ReviewResultVb(rsb.getString("frlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlLine()));
		lResult.add(lFrlLine);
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
		ReviewResultVb lFrlBalStatus = new ReviewResultVb(rsb.getString("frlBalStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFrlBalStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFrlBalStatus()));
		lResult.add(lFrlBalStatus);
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
	public List<ReviewResultVb> transformToCalculationReviewResults(List<FrlCalculationsVb> approvedCollection, List<FrlCalculationsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getFrlCalculationsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getFrlCalculationsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lFrlLine = new ReviewResultVb(rsb.getString("frlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlLine()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlLine()));
		lResult.add(lFrlLine);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lFrlSequence = new ReviewResultVb(rsb.getString("frlSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFrlSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFrlSequence()));
		lResult.add(lFrlSequence);		
		ReviewResultVb lOperand = new ReviewResultVb(rsb.getString("operand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOperand() == "-1"?"":String.valueOf(pendingCollection.get(0).getOperand()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOperand() == "-1"?"":String.valueOf(approvedCollection.get(0).getOperand()));
		lResult.add(lOperand);
		ReviewResultVb lFrlLineStart = new ReviewResultVb(rsb.getString("sourceFrlLineStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getSourceFrlLineStart()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getSourceFrlLineStart()));
		lResult.add(lFrlLineStart);		
		ReviewResultVb lFrlLineEnd = new ReviewResultVb(rsb.getString("sourceFrlLineEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getSourceFrlLineEnd()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getSourceFrlLineEnd()));
		lResult.add(lFrlLineEnd);
		ReviewResultVb lSourceBalType = new ReviewResultVb(rsb.getString("sourceBalType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getSourceBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getSourceBalType()));
		lResult.add(lSourceBalType);		
		ReviewResultVb lFrlConstant = new ReviewResultVb(rsb.getString("frlConstant"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlConstant() == "-1"?"":String.valueOf(pendingCollection.get(0).getFrlConstant()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlConstant() == "-1"?"":String.valueOf(approvedCollection.get(0).getFrlConstant()));
		lResult.add(lFrlConstant);
		ReviewResultVb lPeriodYear = new ReviewResultVb(rsb.getString("periodYear"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPeriodYear() == "-1"?"":String.valueOf(pendingCollection.get(0).getPeriodYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPeriodYear() == "-1"?"":String.valueOf(approvedCollection.get(0).getPeriodYear()));
		lResult.add(lPeriodYear);
		ReviewResultVb lPeriodMonth = new ReviewResultVb(rsb.getString("periodMonth"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPeriodMonth() == "-1"?"":String.valueOf(pendingCollection.get(0).getPeriodMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPeriodMonth() == "-1"?"":String.valueOf(approvedCollection.get(0).getPeriodMonth()));
		lResult.add(lPeriodMonth);		
		ReviewResultVb lFrlCalcStatus = new ReviewResultVb(rsb.getString("frlCalcStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFrlCalcStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFrlCalcStatus()));
		lResult.add(lFrlCalcStatus);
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
	protected void setVerifReqDeleteType(FrlLinesVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FRL_LINES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	public ExceptionCode getQueryResults(FrlLinesVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<FrlLinesVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			FrlLinesVb vObjectTemp = collTemp.get(0);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			FrlBalanceTypesVb balTypesVb = new FrlBalanceTypesVb();
			balTypesVb.setFrlLine(vObject.getFrlLine());
			balTypesVb.setVerificationRequired(vObject.isVerificationRequired());
			List<FrlBalanceTypesVb> balanceTypes = getFrlBalanceTypesDao().getQueryResults(balTypesVb,1);
			FrlCalculationsVb frlCalcVb = new FrlCalculationsVb();
			frlCalcVb.setFrlLine(vObject.getFrlLine());
			frlCalcVb.setVerificationRequired(vObject.isVerificationRequired());			
			List<FrlCalculationsVb> frlCalculationsList = getFrlCalculationsDao().getQueryResults(frlCalcVb,1);
			if(frlCalculationsList!=null && frlCalculationsList.size()>0){
				vObjectTemp.setFrlCalculationsList(frlCalculationsList);
				arrListLocal = (calculationsGroupByBalanceType(frlCalculationsList,arrListLocal));
			}
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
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
	public ExceptionCode insertRecord(FrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FrlLinesVb> deepCopy = new DeepCopy<FrlLinesVb>();
		FrlLinesVb clonedObject = null;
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
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getFrlCalculationsList(),arrListLocal);
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setResponse(vObject.getFrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(clonedObject.getFrlCalculationsList()!=null)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getFrlCalculationsList(),arrListLocal);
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
	public ExceptionCode modifyRecord(FrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FrlLinesVb> deepCopy = new DeepCopy<FrlLinesVb>();
		FrlLinesVb clonedObject = null;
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
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getFrlCalculationsList(),arrListLocal);
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setResponse(vObject.getFrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getFrlCalculationsList(),arrListLocal);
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
	public ExceptionCode reject(FrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FrlLinesVb> deepCopy = new DeepCopy<FrlLinesVb>();
		FrlLinesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getFrlCalculationsList(),arrListLocal);
			exceptionCode.setResponse(vObject.getFrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getFrlCalculationsList(),arrListLocal);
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
	public ExceptionCode approve(FrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FrlLinesVb> deepCopy = new DeepCopy<FrlLinesVb>();
		FrlLinesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = doValidate(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getFrlCalculationsList(),arrListLocal);
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setResponse(vObject.getFrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getFrlCalculationsList(),arrListLocal);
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
	public ExceptionCode deleteRecord(FrlLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FrlLinesVb> deepCopy = new DeepCopy<FrlLinesVb>();
		FrlLinesVb clonedObject = null;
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
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(vObject.getFrlCalculationsList(),arrListLocal);
			exceptionCode.setResponse(vObject.getFrlBalanceTypeList());
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlBalanceTypeList());
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			if(vObject.getFrlCalculationsList()!= null && vObject.getFrlCalculationsList().size()>0)
				arrListLocal = calculationsGroupByBalanceType(clonedObject.getFrlCalculationsList(),arrListLocal);
			exceptionCode.setRequest(arrListLocal);			
			return exceptionCode;
		}
	}	
	
	public FrlLinesDao getFrlLinesDao() {
		return frlLinesDao;
	}
	public void setFrlLinesDao(FrlLinesDao frlLinesDao) {
		this.frlLinesDao = frlLinesDao;
	}
	public FrlBalanceTypesDao getFrlBalanceTypesDao() {
		return frlBalanceTypesDao;
	}
	public void setFrlBalanceTypesDao(FrlBalanceTypesDao frlBalanceTypesDao) {
		this.frlBalanceTypesDao = frlBalanceTypesDao;
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(FrlLinesVb dObject){
		try
		{
			dObject.setMrlControlLineDesc(getFrlLinesDao().getMRLControlLineDesc(dObject));
			List<String> listAttributes=new ArrayList<String>();
			if(dObject.getFrlAttribute01()!=null && !dObject.getFrlAttribute01().isEmpty())listAttributes.add(dObject.getFrlAttribute01());
			if(dObject.getFrlAttribute02()!=null && !dObject.getFrlAttribute02().isEmpty())listAttributes.add(dObject.getFrlAttribute02());
			if(dObject.getFrlAttribute03()!=null && !dObject.getFrlAttribute03().isEmpty())listAttributes.add(dObject.getFrlAttribute03());
			if(dObject.getFrlAttribute04()!=null && !dObject.getFrlAttribute04().isEmpty())listAttributes.add(dObject.getFrlAttribute04());
			if(dObject.getFrlAttribute05()!=null && !dObject.getFrlAttribute05().isEmpty())listAttributes.add(dObject.getFrlAttribute05());
			if(dObject.getFrlAttribute06()!=null && !dObject.getFrlAttribute06().isEmpty())listAttributes.add(dObject.getFrlAttribute06());
			if(dObject.getFrlAttribute07()!=null && !dObject.getFrlAttribute07().isEmpty())listAttributes.add(dObject.getFrlAttribute07());
			if(dObject.getFrlAttribute08()!=null && !dObject.getFrlAttribute08().isEmpty())listAttributes.add(dObject.getFrlAttribute08());
			if(dObject.getFrlAttribute09()!=null && !dObject.getFrlAttribute09().isEmpty())listAttributes.add(dObject.getFrlAttribute09());
			if(dObject.getFrlAttribute10()!=null && !dObject.getFrlAttribute10().isEmpty())listAttributes.add(dObject.getFrlAttribute10());
			if(dObject.getFrlAttribute11()!=null && !dObject.getFrlAttribute11().isEmpty())listAttributes.add(dObject.getFrlAttribute11());
			if(dObject.getFrlAttribute12()!=null && !dObject.getFrlAttribute12().isEmpty())listAttributes.add(dObject.getFrlAttribute12());
			if(dObject.getFrlAttribute13()!=null && !dObject.getFrlAttribute13().isEmpty())listAttributes.add(dObject.getFrlAttribute13());
			if(dObject.getFrlAttribute14()!=null && !dObject.getFrlAttribute14().isEmpty())listAttributes.add(dObject.getFrlAttribute14());
			if(dObject.getFrlAttribute15()!=null && !dObject.getFrlAttribute15().isEmpty())listAttributes.add(dObject.getFrlAttribute15());
			if(dObject.getFrlAttribute16()!=null && !dObject.getFrlAttribute16().isEmpty())listAttributes.add(dObject.getFrlAttribute16());
			if(dObject.getFrlAttribute17()!=null && !dObject.getFrlAttribute17().isEmpty())listAttributes.add(dObject.getFrlAttribute17());
			if(dObject.getFrlAttribute18()!=null && !dObject.getFrlAttribute18().isEmpty())listAttributes.add(dObject.getFrlAttribute18());
			if(dObject.getFrlAttribute19()!=null && !dObject.getFrlAttribute19().isEmpty())listAttributes.add(dObject.getFrlAttribute19());
			if(dObject.getFrlAttribute20()!=null && !dObject.getFrlAttribute20().isEmpty())listAttributes.add(dObject.getFrlAttribute20());
			if(dObject.getFrlAttribute21()!=null && !dObject.getFrlAttribute21().isEmpty())listAttributes.add(dObject.getFrlAttribute21());
			if(dObject.getFrlAttribute22()!=null && !dObject.getFrlAttribute22().isEmpty())listAttributes.add(dObject.getFrlAttribute22());
			if(dObject.getFrlAttribute23()!=null && !dObject.getFrlAttribute23().isEmpty())listAttributes.add(dObject.getFrlAttribute23());
			if(dObject.getFrlAttribute24()!=null && !dObject.getFrlAttribute24().isEmpty())listAttributes.add(dObject.getFrlAttribute24());
			if(dObject.getFrlAttribute25()!=null && !dObject.getFrlAttribute25().isEmpty())listAttributes.add(dObject.getFrlAttribute25());
			if(dObject.getFrlAttribute26()!=null && !dObject.getFrlAttribute26().isEmpty())listAttributes.add(dObject.getFrlAttribute26());
			if(dObject.getFrlAttribute27()!=null && !dObject.getFrlAttribute27().isEmpty())listAttributes.add(dObject.getFrlAttribute27());
			if(dObject.getFrlAttribute28()!=null && !dObject.getFrlAttribute28().isEmpty())listAttributes.add(dObject.getFrlAttribute28());
			if(dObject.getFrlAttribute29()!=null && !dObject.getFrlAttribute29().isEmpty())listAttributes.add(dObject.getFrlAttribute29());
			if(dObject.getFrlAttribute30()!=null && !dObject.getFrlAttribute30().isEmpty())listAttributes.add(dObject.getFrlAttribute30());

			
			Map<String,String> mapAttributes=getFrlLinesDao().getAttributeDesc(listAttributes, dObject.isVerificationRequired());
			if(mapAttributes==null || mapAttributes.size()==0)return;
			
			dObject.setFrlAttribute01Desc(mapAttributes.containsKey(dObject.getFrlAttribute01())?mapAttributes.get(dObject.getFrlAttribute01()):"");
			dObject.setFrlAttribute02Desc(mapAttributes.containsKey(dObject.getFrlAttribute02())?mapAttributes.get(dObject.getFrlAttribute02()):"");
			dObject.setFrlAttribute03Desc(mapAttributes.containsKey(dObject.getFrlAttribute03())?mapAttributes.get(dObject.getFrlAttribute03()):"");
			dObject.setFrlAttribute04Desc(mapAttributes.containsKey(dObject.getFrlAttribute04())?mapAttributes.get(dObject.getFrlAttribute04()):"");
			dObject.setFrlAttribute05Desc(mapAttributes.containsKey(dObject.getFrlAttribute05())?mapAttributes.get(dObject.getFrlAttribute05()):"");
			dObject.setFrlAttribute06Desc(mapAttributes.containsKey(dObject.getFrlAttribute06())?mapAttributes.get(dObject.getFrlAttribute06()):"");
			dObject.setFrlAttribute07Desc(mapAttributes.containsKey(dObject.getFrlAttribute07())?mapAttributes.get(dObject.getFrlAttribute07()):"");
			dObject.setFrlAttribute08Desc(mapAttributes.containsKey(dObject.getFrlAttribute08())?mapAttributes.get(dObject.getFrlAttribute08()):"");
			dObject.setFrlAttribute09Desc(mapAttributes.containsKey(dObject.getFrlAttribute09())?mapAttributes.get(dObject.getFrlAttribute09()):"");
			dObject.setFrlAttribute10Desc(mapAttributes.containsKey(dObject.getFrlAttribute10())?mapAttributes.get(dObject.getFrlAttribute10()):"");
			dObject.setFrlAttribute11Desc(mapAttributes.containsKey(dObject.getFrlAttribute11())?mapAttributes.get(dObject.getFrlAttribute11()):"");
			dObject.setFrlAttribute12Desc(mapAttributes.containsKey(dObject.getFrlAttribute12())?mapAttributes.get(dObject.getFrlAttribute12()):"");
			dObject.setFrlAttribute13Desc(mapAttributes.containsKey(dObject.getFrlAttribute13())?mapAttributes.get(dObject.getFrlAttribute13()):"");
			dObject.setFrlAttribute14Desc(mapAttributes.containsKey(dObject.getFrlAttribute14())?mapAttributes.get(dObject.getFrlAttribute14()):"");
			dObject.setFrlAttribute15Desc(mapAttributes.containsKey(dObject.getFrlAttribute15())?mapAttributes.get(dObject.getFrlAttribute15()):"");
			dObject.setFrlAttribute16Desc(mapAttributes.containsKey(dObject.getFrlAttribute16())?mapAttributes.get(dObject.getFrlAttribute16()):"");
			dObject.setFrlAttribute17Desc(mapAttributes.containsKey(dObject.getFrlAttribute17())?mapAttributes.get(dObject.getFrlAttribute17()):"");
			dObject.setFrlAttribute18Desc(mapAttributes.containsKey(dObject.getFrlAttribute18())?mapAttributes.get(dObject.getFrlAttribute18()):"");
			dObject.setFrlAttribute19Desc(mapAttributes.containsKey(dObject.getFrlAttribute19())?mapAttributes.get(dObject.getFrlAttribute19()):"");
			dObject.setFrlAttribute20Desc(mapAttributes.containsKey(dObject.getFrlAttribute20())?mapAttributes.get(dObject.getFrlAttribute20()):"");
			dObject.setFrlAttribute21Desc(mapAttributes.containsKey(dObject.getFrlAttribute21())?mapAttributes.get(dObject.getFrlAttribute21()):"");
			dObject.setFrlAttribute22Desc(mapAttributes.containsKey(dObject.getFrlAttribute22())?mapAttributes.get(dObject.getFrlAttribute22()):"");
			dObject.setFrlAttribute23Desc(mapAttributes.containsKey(dObject.getFrlAttribute23())?mapAttributes.get(dObject.getFrlAttribute23()):"");
			dObject.setFrlAttribute24Desc(mapAttributes.containsKey(dObject.getFrlAttribute24())?mapAttributes.get(dObject.getFrlAttribute24()):"");
			dObject.setFrlAttribute25Desc(mapAttributes.containsKey(dObject.getFrlAttribute25())?mapAttributes.get(dObject.getFrlAttribute25()):"");
			dObject.setFrlAttribute26Desc(mapAttributes.containsKey(dObject.getFrlAttribute26())?mapAttributes.get(dObject.getFrlAttribute26()):"");
			dObject.setFrlAttribute27Desc(mapAttributes.containsKey(dObject.getFrlAttribute27())?mapAttributes.get(dObject.getFrlAttribute27()):"");
			dObject.setFrlAttribute28Desc(mapAttributes.containsKey(dObject.getFrlAttribute28())?mapAttributes.get(dObject.getFrlAttribute28()):"");
			dObject.setFrlAttribute29Desc(mapAttributes.containsKey(dObject.getFrlAttribute29())?mapAttributes.get(dObject.getFrlAttribute29()):"");
			dObject.setFrlAttribute30Desc(mapAttributes.containsKey(dObject.getFrlAttribute30())?mapAttributes.get(dObject.getFrlAttribute30()):"");
		}catch(Exception ex){
			ex.printStackTrace();
		}
	}
	private ArrayList<Object> calculationsGroupByBalanceType(List listCalculations,ArrayList<Object> arrListLocal){
		Map map=new HashMap<String, List>();
		Set set=new HashSet<String>(); 
		for (Iterator iterator = listCalculations.iterator(); iterator.hasNext();) {
			FrlCalculationsVb frlCalculationsVb = (FrlCalculationsVb) iterator.next();
			if(frlCalculationsVb.getBalType()!=-1){
				set.add(""+frlCalculationsVb.getBalType());
			}
		}
		List list = new ArrayList(set);
		Collections.sort(list);		
		for (Iterator iterator = list.iterator(); iterator.hasNext();) {
			String strBalType = (String) iterator.next();
			List listObjCalculations=new ArrayList<FrlCalculationsVb>();
			for (int i = 0; i < listCalculations.size(); i++) {
				FrlCalculationsVb frlCalculationsVb = (FrlCalculationsVb) listCalculations.get(i);
				if(strBalType.equals(""+frlCalculationsVb.getBalType())){
					listObjCalculations.add(frlCalculationsVb);
				}
			}
			arrListLocal.add(listObjCalculations); 
			map.put(strBalType, listObjCalculations);
		}
		
		return arrListLocal;
		
	}
	public FrlCalculationsDao getFrlCalculationsDao() {
		return frlCalculationsDao;
	}
	public void setFrlCalculationsDao(FrlCalculationsDao frlCalculationsDao) {
		this.frlCalculationsDao = frlCalculationsDao;
	}	
	@Override
	protected ExceptionCode doValidate(FrlLinesVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode = getFrlLinesDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getFrlLinesDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getFrlLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}
	public List<ReviewResultVb> reviewRecordBalType(FrlBalanceTypesVb vObject){
		try{
			List<FrlBalanceTypesVb> approvedCollection = getFrlBalanceTypesDao().getQueryResultsForReview(vObject,1);
			List<FrlBalanceTypesVb> pendingCollection = getFrlBalanceTypesDao().getQueryResultsForReview(vObject,0);
			return transformToBalTypeReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecord(FrlLinesVb vObject){
		try{
			List<FrlLinesVb> approvedCollection = getScreenDao().getQueryResultsForReview(vObject,1);
			List<FrlLinesVb> pendingCollection = getScreenDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordCalculation(FrlCalculationsVb vObject){
		try{
			List<FrlCalculationsVb> approvedCollection = getFrlCalculationsDao().getQueryResultsForReview(vObject,1);
			List<FrlCalculationsVb> pendingCollection = getFrlCalculationsDao().getQueryResultsForReview(vObject,0);
			return transformToCalculationReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public FrlAttributeLevelsDao getFrlAttributeLevelsDao() {
		return frlAttributeLevelsDao;
	}
	public void setFrlAttributeLevelsDao(FrlAttributeLevelsDao frlAttributeLevelsDao) {
		this.frlAttributeLevelsDao = frlAttributeLevelsDao;
	}
}