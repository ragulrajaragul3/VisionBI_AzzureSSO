package com.vision.wb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinDlyHeadersDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.FinDlyAuditVb;
import com.vision.vb.FinDlyBalancesVb;
import com.vision.vb.FinDlyHeadersVb;

public class FinDlyHeadersWb extends AbstractWorkerBean<FinDlyHeadersVb>{
	private FinDlyHeadersDao finDlyHeadersDao;
	public static Logger logger = Logger.getLogger(FinDlyHeadersWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3); 
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public FinDlyHeadersDao getFinDlyHeadersDao() {
		return finDlyHeadersDao;
	}
	public void setFinDlyHeadersDao(FinDlyHeadersDao finDlyHeadersDao) {
		this.finDlyHeadersDao = finDlyHeadersDao;
	}
	@Override
	protected AbstractDao<FinDlyHeadersVb> getScreenDao() {
		return finDlyHeadersDao;
	}
	@Override
	protected void setAtNtValues(FinDlyHeadersVb object) {}
	@Override
	protected void setVerifReqDeleteType(FinDlyHeadersVb object) {
		object.setVerificationRequired(false);
	}
	public ExceptionCode getQueryResults(FinDlyHeadersVb vObject){
		ExceptionCode exceptionCode = null;
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<FinDlyHeadersVb> vObjectTemp;
		vObjectTemp = getFinDlyHeadersDao().getQueryResults(vObject);
		if(vObjectTemp == null){
			exceptionCode = CommonUtils.getResultObject(rsb.getString("finDlyHeaders"), Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
		}else{
			List<FinDlyAuditVb> collTemp = getFinDlyHeadersDao().getQueryResultsForAudit(vObject);
			exceptionCode = CommonUtils.getResultObject(rsb.getString("finDlyAudit"), Constants.SUCCESSFUL_OPERATION, "Query", "");
			vObjectTemp.get(0).setFinDlyAudit(collTemp);
			List<FinDlyBalancesVb> collTemp1 = getFinDlyHeadersDao().getQueryResultsForBalnces(vObject);
			Map map=parseData(collTemp1);
			exceptionCode = CommonUtils.getResultObject(rsb.getString("finDlyBalances"), Constants.SUCCESSFUL_OPERATION, "Query", "");
			//vObjectTemp.get(0).setFinDlyBalances(collTemp1);			
			exceptionCode.setOtherInfo(vObjectTemp.get(0));
			exceptionCode.setResponse(map);
		}
		return exceptionCode;
	}
	private Map parseData(List<FinDlyBalancesVb> lstBalances){
		Set set =new HashSet();
		for (FinDlyBalancesVb lObject:lstBalances) {
			set.add(""+lObject.getBalType());
		}
		Map mapAll=new HashMap(set.size());
		for (Iterator iterator = set.iterator(); iterator.hasNext();) {
			String strBalType = (String) iterator.next();
			Map map=new HashMap(3);
			List dayCrList=new ArrayList(31);
			List dayDrList=new ArrayList(31);
			List dayPlList=new ArrayList(31);
			for (FinDlyBalancesVb lObject:lstBalances) {
				if(strBalType.equalsIgnoreCase(lObject.getBalType()+"") && lObject.getDrCrBalInd()==1){
					dayDrList.add(0, lObject.getBalance01());
					dayDrList.add(1, lObject.getBalance02());
					dayDrList.add(2, lObject.getBalance03());
					dayDrList.add(3, lObject.getBalance04());
					dayDrList.add(4, lObject.getBalance05());
					dayDrList.add(5, lObject.getBalance06());
					dayDrList.add(6, lObject.getBalance07());
					dayDrList.add(7, lObject.getBalance08());
					dayDrList.add(8, lObject.getBalance09());
					dayDrList.add(9, lObject.getBalance10());
					dayDrList.add(10, lObject.getBalance11());
					dayDrList.add(11, lObject.getBalance12());
					dayDrList.add(12,lObject.getBalance13());
					dayDrList.add(13, lObject.getBalance14());
					dayDrList.add(14, lObject.getBalance15());
					dayDrList.add(15, lObject.getBalance16());
					dayDrList.add(16, lObject.getBalance17());
					dayDrList.add(17, lObject.getBalance18());
					dayDrList.add(18, lObject.getBalance19());
					dayDrList.add(19, lObject.getBalance20());
					dayDrList.add(20, lObject.getBalance21());
					dayDrList.add(21, lObject.getBalance22());
					dayDrList.add(22, lObject.getBalance23());
					dayDrList.add(23, lObject.getBalance24());
					dayDrList.add(24, lObject.getBalance25());
					dayDrList.add(25, lObject.getBalance26());
					dayDrList.add(26, lObject.getBalance27());
					dayDrList.add(27, lObject.getBalance28());
					dayDrList.add(28, lObject.getBalance29());
					dayDrList.add(29, lObject.getBalance30());
					dayDrList.add(30, lObject.getBalance31());
					dayDrList.add(31, lObject.getBalTypeDesc());
					
					dayDrList.add(32, lObject.getBalCcy01());
					dayDrList.add(33, lObject.getBalCcy02());
					dayDrList.add(34 , lObject.getBalCcy03());
					dayDrList.add(35, lObject.getBalCcy04());
					dayDrList.add(36, lObject.getBalCcy05());
					dayDrList.add(37, lObject.getBalCcy06());
					dayDrList.add(38, lObject.getBalCcy07());
					dayDrList.add(39, lObject.getBalCcy08());
					dayDrList.add(40, lObject.getBalCcy09());
					dayDrList.add(41, lObject.getBalCcy10());
					dayDrList.add(42, lObject.getBalCcy11());
					dayDrList.add(43, lObject.getBalCcy12());
					dayDrList.add(44,lObject.getBalCcy13());
					dayDrList.add(45, lObject.getBalCcy14());
					dayDrList.add(46, lObject.getBalCcy15());
					dayDrList.add(47, lObject.getBalCcy16());
					dayDrList.add(48, lObject.getBalCcy17());
					dayDrList.add(49, lObject.getBalCcy18());
					dayDrList.add(50, lObject.getBalCcy19());
					dayDrList.add(51, lObject.getBalCcy20());
					dayDrList.add(52, lObject.getBalCcy21());
					dayDrList.add(53, lObject.getBalCcy22());
					dayDrList.add(54, lObject.getBalCcy23());
					dayDrList.add(55, lObject.getBalCcy24());
					dayDrList.add(56, lObject.getBalCcy25());
					dayDrList.add(57, lObject.getBalCcy26());
					dayDrList.add(58, lObject.getBalCcy27());
					dayDrList.add(59, lObject.getBalCcy28());
					dayDrList.add(60, lObject.getBalCcy29());
					dayDrList.add(61, lObject.getBalCcy30());
					dayDrList.add(62, lObject.getBalCcy31());
					

				}else if(strBalType.equalsIgnoreCase(lObject.getBalType()+"") && lObject.getDrCrBalInd()==2){
					dayCrList.add(0, lObject.getBalance01());
					dayCrList.add(1, lObject.getBalance02());
					dayCrList.add(2, lObject.getBalance03());
					dayCrList.add(3, lObject.getBalance04());
					dayCrList.add(4, lObject.getBalance05());
					dayCrList.add(5, lObject.getBalance06());
					dayCrList.add(6, lObject.getBalance07());
					dayCrList.add(7, lObject.getBalance08());
					dayCrList.add(8, lObject.getBalance09());
					dayCrList.add(9, lObject.getBalance10());
					dayCrList.add(10, lObject.getBalance11());
					dayCrList.add(11, lObject.getBalance12());
					dayCrList.add(12,lObject.getBalance13());
					dayCrList.add(13, lObject.getBalance14());
					dayCrList.add(14, lObject.getBalance15());
					dayCrList.add(15, lObject.getBalance16());
					dayCrList.add(16, lObject.getBalance17());
					dayCrList.add(17, lObject.getBalance18());
					dayCrList.add(18, lObject.getBalance19());
					dayCrList.add(19, lObject.getBalance20());
					dayCrList.add(20, lObject.getBalance21());
					dayCrList.add(21, lObject.getBalance22());
					dayCrList.add(22, lObject.getBalance23());
					dayCrList.add(23, lObject.getBalance24());
					dayCrList.add(24, lObject.getBalance25());
					dayCrList.add(25, lObject.getBalance26());
					dayCrList.add(26, lObject.getBalance27());
					dayCrList.add(27, lObject.getBalance28());
					dayCrList.add(28, lObject.getBalance29());
					dayCrList.add(29, lObject.getBalance30());
					dayCrList.add(30, lObject.getBalance31());
					dayCrList.add(31, lObject.getBalTypeDesc());
					
					dayCrList.add(32, lObject.getBalCcy01());
					dayCrList.add(33, lObject.getBalCcy02());
					dayCrList.add(34 , lObject.getBalCcy03());
					dayCrList.add(35, lObject.getBalCcy04());
					dayCrList.add(36, lObject.getBalCcy05());
					dayCrList.add(37, lObject.getBalCcy06());
					dayCrList.add(38, lObject.getBalCcy07());
					dayCrList.add(39, lObject.getBalCcy08());
					dayCrList.add(40, lObject.getBalCcy09());
					dayCrList.add(41, lObject.getBalCcy10());
					dayCrList.add(42, lObject.getBalCcy11());
					dayCrList.add(43, lObject.getBalCcy12());
					dayCrList.add(44,lObject.getBalCcy13());
					dayCrList.add(45, lObject.getBalCcy14());
					dayCrList.add(46, lObject.getBalCcy15());
					dayCrList.add(47, lObject.getBalCcy16());
					dayCrList.add(48, lObject.getBalCcy17());
					dayCrList.add(49, lObject.getBalCcy18());
					dayCrList.add(50, lObject.getBalCcy19());
					dayCrList.add(51, lObject.getBalCcy20());
					dayCrList.add(52, lObject.getBalCcy21());
					dayCrList.add(53, lObject.getBalCcy22());
					dayCrList.add(54, lObject.getBalCcy23());
					dayCrList.add(55, lObject.getBalCcy24());
					dayCrList.add(56, lObject.getBalCcy25());
					dayCrList.add(57, lObject.getBalCcy26());
					dayCrList.add(58, lObject.getBalCcy27());
					dayCrList.add(59, lObject.getBalCcy28());
					dayCrList.add(60, lObject.getBalCcy29());
					dayCrList.add(61, lObject.getBalCcy30());
					dayCrList.add(62, lObject.getBalCcy31());

				}else if(strBalType.equalsIgnoreCase(lObject.getBalType()+"") && lObject.getDrCrBalInd()==0){
					dayPlList.add(0, lObject.getBalance01());
					dayPlList.add(1, lObject.getBalance02());
					dayPlList.add(2, lObject.getBalance03());
					dayPlList.add(3, lObject.getBalance04());
					dayPlList.add(4, lObject.getBalance05());
					dayPlList.add(5, lObject.getBalance06());
					dayPlList.add(6, lObject.getBalance07());
					dayPlList.add(7, lObject.getBalance08());
					dayPlList.add(8, lObject.getBalance09());
					dayPlList.add(9, lObject.getBalance10());
					dayPlList.add(10, lObject.getBalance11());
					dayPlList.add(11, lObject.getBalance12());
					dayPlList.add(12,lObject.getBalance13());
					dayPlList.add(13, lObject.getBalance14());
					dayPlList.add(14, lObject.getBalance15());
					dayPlList.add(15, lObject.getBalance16());
					dayPlList.add(16, lObject.getBalance17());
					dayPlList.add(17, lObject.getBalance18());
					dayPlList.add(18, lObject.getBalance19());
					dayPlList.add(19, lObject.getBalance20());
					dayPlList.add(20, lObject.getBalance21());
					dayPlList.add(21, lObject.getBalance22());
					dayPlList.add(22, lObject.getBalance23());
					dayPlList.add(23, lObject.getBalance24());
					dayPlList.add(24, lObject.getBalance25());
					dayPlList.add(25, lObject.getBalance26());
					dayPlList.add(26, lObject.getBalance27());
					dayPlList.add(27, lObject.getBalance28());
					dayPlList.add(28, lObject.getBalance29());
					dayPlList.add(29, lObject.getBalance30());
					dayPlList.add(30, lObject.getBalance31());
					dayPlList.add(31, lObject.getBalTypeDesc());
					
					dayPlList.add(32, lObject.getBalCcy01());
					dayPlList.add(33, lObject.getBalCcy02());
					dayPlList.add(34 , lObject.getBalCcy03());
					dayPlList.add(35, lObject.getBalCcy04());
					dayPlList.add(36, lObject.getBalCcy05());
					dayPlList.add(37, lObject.getBalCcy06());
					dayPlList.add(38, lObject.getBalCcy07());
					dayPlList.add(39, lObject.getBalCcy08());
					dayPlList.add(40, lObject.getBalCcy09());
					dayPlList.add(41, lObject.getBalCcy10());
					dayPlList.add(42, lObject.getBalCcy11());
					dayPlList.add(43, lObject.getBalCcy12());
					dayPlList.add(44,lObject.getBalCcy13());
					dayPlList.add(45, lObject.getBalCcy14());
					dayPlList.add(46, lObject.getBalCcy15());
					dayPlList.add(47, lObject.getBalCcy16());
					dayPlList.add(48, lObject.getBalCcy17());
					dayPlList.add(49, lObject.getBalCcy18());
					dayPlList.add(50, lObject.getBalCcy19());
					dayPlList.add(51, lObject.getBalCcy20());
					dayPlList.add(52, lObject.getBalCcy21());
					dayPlList.add(53, lObject.getBalCcy22());
					dayPlList.add(54, lObject.getBalCcy23());
					dayPlList.add(55, lObject.getBalCcy24());
					dayPlList.add(56, lObject.getBalCcy25());
					dayPlList.add(57, lObject.getBalCcy26());
					dayPlList.add(58, lObject.getBalCcy27());
					dayPlList.add(59, lObject.getBalCcy28());
					dayPlList.add(60, lObject.getBalCcy29());
					dayPlList.add(61, lObject.getBalCcy30());
					dayPlList.add(62, lObject.getBalCcy31());

				}
			}
			map.put("DR", dayDrList);
			map.put("CR", dayCrList);
			map.put("PL", dayPlList);
			mapAll.put(strBalType, map);
		}
		
		return mapAll;
	}
}
