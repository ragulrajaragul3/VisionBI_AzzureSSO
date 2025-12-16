/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CountriesDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CountriesVb;
import com.vision.vb.ReviewResultVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class CountriesWb extends AbstractWorkerBean<CountriesVb>{
	
	private CountriesDao countriesDao;
	public static Logger logger = Logger.getLogger(CountriesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(11);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(12);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(13);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(11);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(12);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(13);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(14);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(15);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(19);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("COUNTRIES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<CountriesVb> approvedCollection, List<CountriesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lCountryDescription = new ReviewResultVb(rsb.getString("description"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountryDescription(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountryDescription());
		lResult.add(lCountryDescription);
		ReviewResultVb lContinent = new ReviewResultVb(rsb.getString("continent"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(10),pendingCollection.get(0).getContinent()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(10),approvedCollection.get(0).getContinent()));
		lResult.add(lContinent); 
		ReviewResultVb lGeogConcentrationCode = new ReviewResultVb(rsb.getString("geogConcentrationCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getGeogConcentrationCode()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getGeogConcentrationCode()));
		lResult.add(lGeogConcentrationCode); 
		ReviewResultVb lGeogSubConcentrationCode = new ReviewResultVb(rsb.getString("geogSubConcentrationCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getGeogSubConcentrationCode()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getGeogSubConcentrationCode()));
		lResult.add(lGeogSubConcentrationCode); 
		ReviewResultVb lOecdCode = new ReviewResultVb(rsb.getString("oecdCode"),"Y".equalsIgnoreCase(pendingCollection.get(0).getOecdCode())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getOecdCode())?"Yes":"No"));
		lResult.add(lOecdCode); 
		ReviewResultVb lG7Country = new ReviewResultVb(rsb.getString("g7Country"),"Y".equalsIgnoreCase(pendingCollection.get(0).getG7Country())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getG7Country())?"Yes":"No"));
		lResult.add(lG7Country); 
		ReviewResultVb lG10Country = new ReviewResultVb(rsb.getString("g10Country"),"Y".equalsIgnoreCase(pendingCollection.get(0).getG10Country())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getG10Country())?"Yes":"No"));
		lResult.add(lG10Country); 
		ReviewResultVb lManagementRegion = new ReviewResultVb(rsb.getString("managementRegion"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getManagementRegion()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getManagementRegion()));
		lResult.add(lManagementRegion); 
		ReviewResultVb lIsoCountry = new ReviewResultVb(rsb.getString("isoCountryCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),pendingCollection.get(0).getIsoCountryCode()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),approvedCollection.get(0).getIsoCountryCode()));
		lResult.add(lIsoCountry);
		ReviewResultVb lMarketingGroup = new ReviewResultVb(rsb.getString("marketingGroup"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),pendingCollection.get(0).getMarketingGroup()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),approvedCollection.get(0).getMarketingGroup()));
		lResult.add(lMarketingGroup);
		ReviewResultVb lReportingGroup = new ReviewResultVb(rsb.getString("reportingGroup"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(7),pendingCollection.get(0).getReportingGroup()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(7),approvedCollection.get(0).getReportingGroup()));
		lResult.add(lReportingGroup);
		ReviewResultVb lAttribute1 = new ReviewResultVb(rsb.getString("attribute1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(8),pendingCollection.get(0).getCountryAttribute1()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(8),approvedCollection.get(0).getCountryAttribute1()));
		lResult.add(lAttribute1);
		ReviewResultVb lAttribute2 = new ReviewResultVb(rsb.getString("attribute2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(9),pendingCollection.get(0).getCountryAttribute2()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(9),approvedCollection.get(0).getCountryAttribute2()));
		lResult.add(lAttribute2); 
		ReviewResultVb lCountryStatus = new ReviewResultVb(rsb.getString("status"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getCountryStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getCountryStatus()));
		lResult.add(lCountryStatus);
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
	protected void setVerifReqDeleteType(CountriesVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("COUNTRIES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public CountriesDao getCountriesDao() {
		return countriesDao;
	}
	public void setCountriesDao(CountriesDao countriesDao) {
		this.countriesDao = countriesDao;
	}
	@Override
	protected void setAtNtValues(CountriesVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setCountryStatusNt(1);
		vObject.setGeogConcentrationCodeNt(11);
		vObject.setGeogSubConcentrationCodeNt(12);
		vObject.setManagementRegionNt(13);
		vObject.setIsoCountryCodeAt(11);
		vObject.setMarketingGroupAt(12);
		vObject.setReportingGroupAt(13);
		vObject.setCountryAttribute1At(14);
		vObject.setCountryAttribute2At(15);
		vObject.setContinentAt(19);
	}
	@Override
	protected AbstractDao<CountriesVb> getScreenDao() {
		return countriesDao;
	}
}