/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CurrenciesDao;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.CurrenciesVb;
import com.vision.vb.ReviewResultVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class CurrenciesWb extends AbstractWorkerBean<CurrenciesVb>{
	
	private CurrenciesDao currenciesDao;
	public static Logger logger = Logger.getLogger(CurrenciesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(15);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(16);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(101);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(102);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(103);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(104);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(105);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(106);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(107);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(108);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(109);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(110);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(111);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(112);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(113);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(114);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(115);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(116);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(117);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(118);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(119);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(120);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(121);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(122);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(123);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(124);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(125);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(126);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(127);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(128);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(129);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(130);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CURRENCIES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<CurrenciesVb> approvedCollection, List<CurrenciesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCurrency = new ReviewResultVb("Currency",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
		ReviewResultVb lCcyDescription = new ReviewResultVb("Ccy Description",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCcyDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCcyDescription());
		lResult.add(lCcyDescription);
		ReviewResultVb lCbMajorCcy = new ReviewResultVb("Cb Major Ccy",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getCbMajorCcy()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getCbMajorCcy()));
		lResult.add(lCbMajorCcy);
		ReviewResultVb lFinMajorCcy = new ReviewResultVb("Fin Major Ccy",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getFinMajorCcy()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getFinMajorCcy()));
		lResult.add(lFinMajorCcy);
		ReviewResultVb lInterestBasis = new ReviewResultVb("Interest Basis",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getInterestBasis()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getInterestBasis()));
		lResult.add(lInterestBasis);
		ReviewResultVb lUnitPrecision = new ReviewResultVb("Unit Precision",
				(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getUnitsPrecision()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getUnitsPrecision()));
		lResult.add(lUnitPrecision);
		ReviewResultVb lCountry = new ReviewResultVb("Country",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lCcyAttribute1 = new ReviewResultVb("Ccy Attribute 1",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getCcyAttribute1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getCcyAttribute1()));
		lResult.add(lCcyAttribute1);
		ReviewResultVb lCcyAttribute2 = new ReviewResultVb("Ccy Attribute 2",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),pendingCollection.get(0).getCcyAttribute2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),approvedCollection.get(0).getCcyAttribute2()));
		lResult.add(lCcyAttribute2);
		ReviewResultVb lCcyAttribute3 = new ReviewResultVb("Ccy Attribute 3",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),pendingCollection.get(0).getCcyAttribute3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),approvedCollection.get(0).getCcyAttribute3()));
		lResult.add(lCcyAttribute3);
		ReviewResultVb lCcyAttribute4 = new ReviewResultVb("Ccy Attribute 4",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),pendingCollection.get(0).getCcyAttribute4()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),approvedCollection.get(0).getCcyAttribute4()));
		lResult.add(lCcyAttribute4);
		ReviewResultVb lCcyAttribute5 = new ReviewResultVb("Ccy Attribute 5",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),pendingCollection.get(0).getCcyAttribute5()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),approvedCollection.get(0).getCcyAttribute5()));
		lResult.add(lCcyAttribute5);
		ReviewResultVb lCcyAttribute6 = new ReviewResultVb("Ccy Attribute 6",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),pendingCollection.get(0).getCcyAttribute6()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),approvedCollection.get(0).getCcyAttribute6()));
		lResult.add(lCcyAttribute6);
		ReviewResultVb lCcyAttribute7 = new ReviewResultVb("Ccy Attribute 7",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),pendingCollection.get(0).getCcyAttribute7()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),approvedCollection.get(0).getCcyAttribute7()));
		lResult.add(lCcyAttribute7);
		ReviewResultVb lCcyAttribute8 = new ReviewResultVb("Ccy Attribute 8",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),pendingCollection.get(0).getCcyAttribute8()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),approvedCollection.get(0).getCcyAttribute8()));
		lResult.add(lCcyAttribute8);
		ReviewResultVb lCcyAttribute9 = new ReviewResultVb("Ccy Attribute 9",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),pendingCollection.get(0).getCcyAttribute9()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),approvedCollection.get(0).getCcyAttribute9()));
		lResult.add(lCcyAttribute9);
		ReviewResultVb lCcyAttribute10 = new ReviewResultVb("Ccy Attribute 10",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),pendingCollection.get(0).getCcyAttribute10()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),approvedCollection.get(0).getCcyAttribute10()));
		lResult.add(lCcyAttribute10);
		ReviewResultVb lCcyAttribute11 = new ReviewResultVb("Ccy Attribute 11",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),pendingCollection.get(0).getCcyAttribute11()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),approvedCollection.get(0).getCcyAttribute11()));
		lResult.add(lCcyAttribute11);
		ReviewResultVb lCcyAttribute12 = new ReviewResultVb("Ccy Attribute 12",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(16),pendingCollection.get(0).getCcyAttribute12()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(16),approvedCollection.get(0).getCcyAttribute12()));
		lResult.add(lCcyAttribute12);
		ReviewResultVb lCcyAttribute13 = new ReviewResultVb("Ccy Attribute 13",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(17),pendingCollection.get(0).getCcyAttribute13()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(17),approvedCollection.get(0).getCcyAttribute13()));
		lResult.add(lCcyAttribute13);
		ReviewResultVb lCcyAttribute14 = new ReviewResultVb("Ccy Attribute 14",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(18),pendingCollection.get(0).getCcyAttribute14()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(18),approvedCollection.get(0).getCcyAttribute14()));
		lResult.add(lCcyAttribute14);
		ReviewResultVb lCcyAttribute15 = new ReviewResultVb("Ccy Attribute 15",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(19),pendingCollection.get(0).getCcyAttribute15()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(19),approvedCollection.get(0).getCcyAttribute15()));
		lResult.add(lCcyAttribute15);
		ReviewResultVb lCcyAttribute16 = new ReviewResultVb("Ccy Attribute 16",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(20),pendingCollection.get(0).getCcyAttribute16()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(20),approvedCollection.get(0).getCcyAttribute16()));
		lResult.add(lCcyAttribute16);
		ReviewResultVb lCcyAttribute17 = new ReviewResultVb("Ccy Attribute 17",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(21),pendingCollection.get(0).getCcyAttribute17()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(21),approvedCollection.get(0).getCcyAttribute17()));
		lResult.add(lCcyAttribute17);
		ReviewResultVb lCcyAttribute18 = new ReviewResultVb("Ccy Attribute 18",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(22),pendingCollection.get(0).getCcyAttribute18()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(22),approvedCollection.get(0).getCcyAttribute18()));
		lResult.add(lCcyAttribute18);
		ReviewResultVb lCcyAttribute19 = new ReviewResultVb("Ccy Attribute 19",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(23),pendingCollection.get(0).getCcyAttribute19()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(23),approvedCollection.get(0).getCcyAttribute19()));
		lResult.add(lCcyAttribute19);
		ReviewResultVb lCcyAttribute20 = new ReviewResultVb("Ccy Attribute 20",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(24),pendingCollection.get(0).getCcyAttribute20()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(24),approvedCollection.get(0).getCcyAttribute20()));
		lResult.add(lCcyAttribute20);
		ReviewResultVb lCcyAttribute21 = new ReviewResultVb("Ccy Attribute 21",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(25),pendingCollection.get(0).getCcyAttribute21()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(25),approvedCollection.get(0).getCcyAttribute21()));
		lResult.add(lCcyAttribute21);
		ReviewResultVb lCcyAttribute22 = new ReviewResultVb("Ccy Attribute 22",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(26),pendingCollection.get(0).getCcyAttribute22()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(26),approvedCollection.get(0).getCcyAttribute22()));
		lResult.add(lCcyAttribute22);
		ReviewResultVb lCcyAttribute23 = new ReviewResultVb("Ccy Attribute 23",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(27),pendingCollection.get(0).getCcyAttribute23()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(27),approvedCollection.get(0).getCcyAttribute23()));
		lResult.add(lCcyAttribute23);
		ReviewResultVb lCcyAttribute24 = new ReviewResultVb("Ccy Attribute 24",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(28),pendingCollection.get(0).getCcyAttribute24()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(28),approvedCollection.get(0).getCcyAttribute24()));
		lResult.add(lCcyAttribute24);
		ReviewResultVb lCcyAttribute25 = new ReviewResultVb("Ccy Attribute 25",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(29),pendingCollection.get(0).getCcyAttribute25()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(29),approvedCollection.get(0).getCcyAttribute25()));
		lResult.add(lCcyAttribute25);
		ReviewResultVb lCcyAttribute26 = new ReviewResultVb("Ccy Attribute 26",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(30),pendingCollection.get(0).getCcyAttribute26()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(30),approvedCollection.get(0).getCcyAttribute26()));
		lResult.add(lCcyAttribute26);
		ReviewResultVb lCcyAttribute27 = new ReviewResultVb("Ccy Attribute 27",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(31),pendingCollection.get(0).getCcyAttribute27()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(31),approvedCollection.get(0).getCcyAttribute27()));
		lResult.add(lCcyAttribute27);
		ReviewResultVb lCcyAttribute28 = new ReviewResultVb("Ccy Attribute 28",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(32),pendingCollection.get(0).getCcyAttribute28()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(32),approvedCollection.get(0).getCcyAttribute28()));
		lResult.add(lCcyAttribute28);
		ReviewResultVb lCcyAttribute29 = new ReviewResultVb("Ccy Attribute 29",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(33),pendingCollection.get(0).getCcyAttribute29()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(33),approvedCollection.get(0).getCcyAttribute29()));
		lResult.add(lCcyAttribute29);
		ReviewResultVb lCcyAttribute30 = new ReviewResultVb("Ccy Attribute 30",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(34),pendingCollection.get(0).getCcyAttribute30()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(34),approvedCollection.get(0).getCcyAttribute30()));
		lResult.add(lCcyAttribute30);
		ReviewResultVb lCcyStatus = new ReviewResultVb("Ccy Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getCcyStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getCcyStatus()));
		lResult.add(lCcyStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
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
	@Override
	protected void setVerifReqDeleteType(CurrenciesVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("CURRENCIES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public CurrenciesDao getCurrenciesDao() {
		return currenciesDao;
	}
	public void setCurrenciesDao(CurrenciesDao currenciesDao) {
		this.currenciesDao = currenciesDao;
	}
	@Override
	protected void setAtNtValues(CurrenciesVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setCcyStatusNt(1);
		vObject.setCbMajorCcyNt(15);
		vObject.setFinMajorCcyNt(16);
		vObject.setInterestBasisNt(6);
		vObject.setCcyAttribute1At(101);
		vObject.setCcyAttribute2At(102);
		vObject.setCcyAttribute3At(103);
		vObject.setCcyAttribute4At(104);
		vObject.setCcyAttribute5At(105);
		vObject.setCcyAttribute6At(106);
		vObject.setCcyAttribute7At(107);
		vObject.setCcyAttribute8At(108);
		vObject.setCcyAttribute9At(109);
		vObject.setCcyAttribute10At(110);
		vObject.setCcyAttribute11At(111);
		vObject.setCcyAttribute12At(112);
		vObject.setCcyAttribute13At(113);
		vObject.setCcyAttribute14At(114);
		vObject.setCcyAttribute15At(115);
		vObject.setCcyAttribute16At(116);
		vObject.setCcyAttribute17At(117);
		vObject.setCcyAttribute18At(118);
		vObject.setCcyAttribute19At(119);
		vObject.setCcyAttribute20At(120);
		vObject.setCcyAttribute21At(121);
		vObject.setCcyAttribute22At(122);
		vObject.setCcyAttribute23At(123);
		vObject.setCcyAttribute24At(124);
		vObject.setCcyAttribute25At(125);
		vObject.setCcyAttribute26At(126);
		vObject.setCcyAttribute27At(127);
		vObject.setCcyAttribute28At(128);
		vObject.setCcyAttribute29At(129);
		vObject.setCcyAttribute30At(130);
	}
	@Override
	protected AbstractDao<CurrenciesVb> getScreenDao() {
		return currenciesDao;
	}
}