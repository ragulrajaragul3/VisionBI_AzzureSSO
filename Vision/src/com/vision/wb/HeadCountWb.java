/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.HeadCountDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.HeadCountVb;
import com.vision.vb.ReviewResultVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class HeadCountWb extends AbstractWorkerBean<HeadCountVb>{
	
	private HeadCountDao headCountDao;
	public static Logger logger = Logger.getLogger(HeadCountWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(37);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(18);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("HEADCOUNT");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<HeadCountVb> approvedCollection, List<HeadCountVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lDataSource = new ReviewResultVb(rsb.getString("dataSource"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getDataSource()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getDataSource()));
		lResult.add(lDataSource);
		ReviewResultVb lSequenceHc = new ReviewResultVb(rsb.getString("sequence"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSequenceHc(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSequenceHc());
		lResult.add(lSequenceHc);
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lYear);
		ReviewResultVb lHeadCountType = new ReviewResultVb(rsb.getString("headCountType"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getHeadcountType()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getHeadcountType()));
		lResult.add(lHeadCountType);
		ReviewResultVb lJobCode = new ReviewResultVb(rsb.getString("jobCode"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getJobCode(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getJobCode());
		lResult.add(lJobCode);  
		ReviewResultVb lPositionGrade = new ReviewResultVb(rsb.getString("positionGrade"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getPositionGrade()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getPositionGrade()));
		lResult.add(lPositionGrade);
		ReviewResultVb lNationality = new ReviewResultVb(rsb.getString("nationality"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNationality(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNationality());
		lResult.add(lNationality);   
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc); 
		
		ReviewResultVb lCount01 = new ReviewResultVb(rsb.getString("count")+" 01",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount01(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount01());
		lResult.add(lCount01); 
		ReviewResultVb lCount02 = new ReviewResultVb(rsb.getString("count")+" 02",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount02(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount02());
		lResult.add(lCount02); 
		ReviewResultVb lCount03 = new ReviewResultVb(rsb.getString("count")+" 03",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount03(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount03());
		lResult.add(lCount03); 
		ReviewResultVb lCount04 = new ReviewResultVb(rsb.getString("count")+" 04",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount04(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount04());
		lResult.add(lCount04); 
		ReviewResultVb lCount05 = new ReviewResultVb(rsb.getString("count")+" 05",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount05(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount05());
		lResult.add(lCount05); 
		ReviewResultVb lCount06 = new ReviewResultVb(rsb.getString("count")+" 06",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount06(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount06());
		lResult.add(lCount06); 
		ReviewResultVb lCount07 = new ReviewResultVb(rsb.getString("count")+" 07",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount07(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount07());
		lResult.add(lCount07); 
		ReviewResultVb lCount08 = new ReviewResultVb(rsb.getString("count")+" 08",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount08(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount08());
		lResult.add(lCount08); 
		ReviewResultVb lCount09 = new ReviewResultVb(rsb.getString("count")+" 09",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount09(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount09());
		lResult.add(lCount09); 
		ReviewResultVb lCount10 = new ReviewResultVb(rsb.getString("count")+" 10",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount10(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount10());
		lResult.add(lCount10); 
		ReviewResultVb lCount11 = new ReviewResultVb(rsb.getString("count")+" 11",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount11(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount11());
		lResult.add(lCount11); 
		ReviewResultVb lCount12 = new ReviewResultVb(rsb.getString("count")+" 12",
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCount12(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCount12());
		lResult.add(lCount12); 
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlLine(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlLine());
		lResult.add(lMrlLine);
		ReviewResultVb lFrlLine = new ReviewResultVb(rsb.getString("frlLine"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlLine(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlLine());
		lResult.add(lFrlLine); 
		ReviewResultVb lHeadCountStatus = new ReviewResultVb(rsb.getString("status"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getHeadcountStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getHeadcountStatus()));
		lResult.add(lHeadCountStatus);   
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
	protected void setVerifReqDeleteType(HeadCountVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("HEADCOUNT");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public HeadCountDao getHeadCountDao() {
		return headCountDao;
	}
	public void setHeadCountDao(HeadCountDao headCountDao) {
		this.headCountDao = headCountDao;
	}
	@Override
	protected void setAtNtValues(HeadCountVb vObject){
		vObject.setDataSourceAt(10);
		vObject.setHeadcountTypeNt(37);
		vObject.setPositionGradeAt(18);
		vObject.setHeadcountStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	protected AbstractDao<HeadCountVb> getScreenDao() {
		return headCountDao;
	}
	public ExceptionCode getQueryResults(HeadCountVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<HeadCountVb> collTemp = getHeadCountDao().queryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			collTemp = getHeadCountDao().queryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(((ArrayList<HeadCountVb>)collTemp).get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			getScreenDao().fetchMakerVerifierNames(((ArrayList<HeadCountVb>)collTemp).get(0));
			((ArrayList<HeadCountVb>)collTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<HeadCountVb>)collTemp).get(0).setStaticDelete(vObject.isStaticDelete());
			exceptionCode.setOtherInfo(((ArrayList<HeadCountVb>)collTemp).get(0));
			return exceptionCode;
		}
	}
	@Override
	protected void doFormateData(HeadCountVb vObject){
		if(ValidationUtil.isValid(vObject.getCount01())){
			vObject.setCount01(vObject.getCount01().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount02())){
			vObject.setCount02(vObject.getCount02().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount02())){
			vObject.setCount02(vObject.getCount02().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount03())){
			vObject.setCount03(vObject.getCount03().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount04())){
			vObject.setCount04(vObject.getCount04().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount05())){
			vObject.setCount05(vObject.getCount05().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount06())){
			vObject.setCount06(vObject.getCount06().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount07())){
			vObject.setCount07(vObject.getCount07().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount08())){
			vObject.setCount08(vObject.getCount08().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount09())){
			vObject.setCount09(vObject.getCount09().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount10())){
			vObject.setCount10(vObject.getCount10().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount11())){
			vObject.setCount11(vObject.getCount11().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCount12())){
			vObject.setCount12(vObject.getCount12().replaceAll(",", ""));
		}

		if(!ValidationUtil.isValid(vObject.getCount01())){
			vObject.setCount01("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount02())){
			vObject.setCount02("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount02())){
			vObject.setCount02("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount03())){
			vObject.setCount03("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount04())){
			vObject.setCount04("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount05())){
			vObject.setCount05("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount06())){
			vObject.setCount06("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount07())){
			vObject.setCount07("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount08())){
			vObject.setCount08("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount09())){
			vObject.setCount09("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount10())){
			vObject.setCount10("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount11())){
			vObject.setCount11("0");
		}
		if(!ValidationUtil.isValid(vObject.getCount12())){
			vObject.setCount12("0");
		}
	}
	public List<ReviewResultVb> reviewRecord(HeadCountVb vObject){
		try{
			List<HeadCountVb> approvedCollection = getHeadCountDao().queryResults(vObject,1);
			List<HeadCountVb> pendingCollection = getHeadCountDao().queryResults(vObject,0);
			return transformToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
}