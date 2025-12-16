package com.vision.wb;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.BudgetForecastDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.BudgetForecastVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.VisionPlanningConfigurationVb;
import com.vision.vb.VisionPlanningDataEntryVb;

public class BudgetForecastWb extends AbstractDynaWorkerBean<BudgetForecastVb> {

	public static Logger logger = Logger.getLogger(BudgetForecastWb.class);
	private BudgetForecastDao budgetForecastDao;
	
	
	public ArrayList getPageLoadValues(){
		ExceptionCode exceptionCode = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		int intCurrentUserId = SessionContextHolder.getContext().getVisionId();
		try{
			String year = getVisionVariableValue("PLANNING_YEAR");
			String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE");
			BudgetForecastVb budgetForecastVb = new BudgetForecastVb();
			budgetForecastVb.setVisionId(String.valueOf(intCurrentUserId));
			budgetForecastVb.setSessionId("SC"+intCurrentUserId);
			budgetForecastVb.setPromptId("PR015");
			budgetForecastVb.setPlanYear(year);
			budgetForecastVb.setPlanDataSource(dataSource);
			budgetForecastVb = getBudgetForecastDao().callProcTopopulateData(budgetForecastVb);
			if(budgetForecastVb == null || "1".equalsIgnoreCase(budgetForecastVb.getOucStatus())){
				//return error.
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				throw new RuntimeCustomException(exceptionCode);
			}
			List<BudgetForecastVb> lResult = getBudgetForecastDao().getBudgetForecastTree(budgetForecastVb);
			if(lResult != null && !lResult.isEmpty()){
				for(BudgetForecastVb budgetF:lResult){
					getBudgetForecastDao().fetchMakerVerifierNames(budgetF);
				}
			}
			int countOfNonMakerRecords = getBudgetForecastDao().countOfNonMakersRecords(budgetForecastVb);
			arrListLocal.add(createParentChildRelations(lResult, budgetForecastVb));
			arrListLocal.add(countOfNonMakerRecords);
			return arrListLocal ;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getPageLoadValues1(BudgetForecastVb vobVb){
		ExceptionCode exceptionCode = new ExceptionCode(); 
		List collTemp = null;
		List<AlphaSubTabVb> sbuList = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			sbuList = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			List<AccountOfficersVb> accountOfficers = getBudgetForecastDao().getAccountOfficersByOUC(vobVb);
			List<AlphaSubTabVb> tempList = new ArrayList<AlphaSubTabVb>();
			tempList = new ArrayList<AlphaSubTabVb>();
			for(int i=1; i<=12; i++){
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				if(i == 1 ){alphaSubTabVb.setAlphaSubTab("1");alphaSubTabVb.setDescription("Jan");}
				if(i == 2 ){alphaSubTabVb.setAlphaSubTab("2");alphaSubTabVb.setDescription("Feb");}
				if(i == 3 ){alphaSubTabVb.setAlphaSubTab("3");alphaSubTabVb.setDescription("Mar");}
				if(i == 4 ){alphaSubTabVb.setAlphaSubTab("4");alphaSubTabVb.setDescription("Apr");}
				if(i == 5 ){alphaSubTabVb.setAlphaSubTab("5");alphaSubTabVb.setDescription("May");}
				if(i == 6 ){alphaSubTabVb.setAlphaSubTab("6");alphaSubTabVb.setDescription("Jun");}
				if(i == 7 ){alphaSubTabVb.setAlphaSubTab("7");alphaSubTabVb.setDescription("Jul");}
				if(i == 8 ){alphaSubTabVb.setAlphaSubTab("8");alphaSubTabVb.setDescription("Aug");}
				if(i == 9 ){alphaSubTabVb.setAlphaSubTab("9");alphaSubTabVb.setDescription("Sep");}
				if(i == 10){alphaSubTabVb.setAlphaSubTab("10");alphaSubTabVb.setDescription("Oct");}
				if(i == 11){alphaSubTabVb.setAlphaSubTab("11");alphaSubTabVb.setDescription("Nov");}
				if(i == 12){alphaSubTabVb.setAlphaSubTab("12");alphaSubTabVb.setDescription("Dec");}
				tempList.add(alphaSubTabVb);
			}
			arrListLocal.add(tempList);
			String year = getVisionVariableValue("PLANNING_YEAR");
			String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE");
			String noOfDaysInYear = getVisionVariableValue("PLANNING_NO_OF_DAYS_IN_YEAR");
			String defaultCountry = getVisionVariableValue("DEFAULT_COUNTRY");
			String defaultLeBook = getVisionVariableValue("DEFAULT_LE_BOOK");
			String defaultVisionSbu = getVisionVariableValue("DEFAULT_SBU");
			String defaultAO = getVisionVariableValue("DEFAULT_SBU");
			vobVb.setSessionId("SC"+currentUserId);
			vobVb.setVisionId(""+currentUserId);
			vobVb.setPlanYear(year);
			vobVb.setPlanDataSource(dataSource);
			vobVb.setPlanOuc(vobVb.getField1());
			vobVb.setCountry(defaultCountry);
			vobVb.setLeBook(defaultLeBook);
			vobVb.setAccountOfficer(defaultAO);
			vobVb.setVisionSbu(defaultVisionSbu);
			getBudgetForecastDao().deletePlanningStgData(vobVb);
			BudgetForecastVb budgetForecastVb = getBudgetForecastDao().callProcToLoadData(vobVb);
			if(budgetForecastVb == null || "1".equalsIgnoreCase(budgetForecastVb.getProcStatus()) || "-1".equalsIgnoreCase(budgetForecastVb.getProcStatus())){
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorCode(Integer.parseInt(budgetForecastVb.getOucStatus()));
				exceptionCode.setErrorMsg(budgetForecastVb.getErrorDesc()); 
				return exceptionCode;
			}
			collTemp = getBudgetForecastDao().getStatEndMonthsLabels(vobVb);
			if(collTemp.size()==0){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				exceptionCode.setErrorCode(1);
				return exceptionCode;				
			}
			int size = collTemp.size();
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(203);
			arrListLocal.add(collTemp);
			List<VisionPlanningConfigurationVb> vObjconfigList = getBudgetForecastDao().getStartYearAndEndYear(vobVb);
			collTemp = getBudgetForecastDao().getDistinctOfPeriod(vobVb);
			arrListLocal.add(collTemp);
			List<VisionPlanningDataEntryVb> list = (List<VisionPlanningDataEntryVb>) getBudgetForecastDao().getQueryForTabs(vobVb);
			arrListLocal.add(list);
			List<Object> dataByTab = new ArrayList<Object>(list.size());
			for(VisionPlanningDataEntryVb vObj:list){
				if(vObj.getTemplateId() == 1 &&( vObj.isCustRateFlag() == true || vObj.isPoolRateFlag() == true || vObj.isSpreadFlag() == true)){
					VisionPlanningConfigurationVb vObjconfig = vObjconfigList.get(0);
					if(getBudgetForecastDao().validatePeriodContrlsData(Integer.parseInt(vObjconfig.getStartYear())) ==0 ){
						exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.YEAR_NOT_MAINTAIN, "Query", "");
						String msg = "Year ["+vObjconfig.getStartMonth()+"] does not exists in PERIOD_CONTROLS table.";
						exceptionCode.setErrorMsg(msg);
						exceptionCode.setErrorCode(1);
						return exceptionCode;
					}
					if(getBudgetForecastDao().validatePeriodContrlsData(Integer.parseInt(vObjconfig.getEndYear())) ==0 ){
						exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.YEAR_NOT_MAINTAIN, "Query", "");
						String msg = "Year ["+vObjconfig.getEndMonth()+"] does not exists in PERIOD_CONTROLS table.";
						exceptionCode.setErrorMsg(msg);
						exceptionCode.setErrorCode(1);
						return exceptionCode;
					}
				}
				boolean computeBalTypes = false;
				if(vObj.getTemplateId() == 1 &&( vObj.isCustRateFlag() == true || vObj.isPoolRateFlag() == true || vObj.isSpreadFlag() == true)){
					computeBalTypes = true;
				}
				vObj.setYear(vobVb.getPlanYear());
				vObj.setDataSource(vobVb.getPlanDataSource());
				vObj.setSessionId(vobVb.getSessionId());
				List<VisionPlanningDataEntryVb> listData = new ArrayList<VisionPlanningDataEntryVb>(0);
				vObj.setCountry(defaultCountry);
				vObj.setLeBook(defaultLeBook);
				vObj.setAccountOfficer(defaultAO);
				vObj.setVisionSbu(defaultVisionSbu);
				vObj.setVisionOuc(vobVb.getPlanOuc());
				//Get Data only for Default SBU and default Account Officer
				collTemp = getBudgetForecastDao().getPlanningStgData(vObj, computeBalTypes);
				if(collTemp != null && !collTemp.isEmpty()){
					List<VisionPlanningDataEntryVb> result = parseData(collTemp,size, vObj.getTemplateId(), noOfDaysInYear);
					if(vObj.getTemplateId() != 3)
						setMrlLinesDesc(result);
					dataByTab.add(result);
				}else{
					dataByTab.add(listData);
				}
			}
			arrListLocal.add(dataByTab);
			List<PlanningTabsVb> list1 = (List<PlanningTabsVb>) getBudgetForecastDao().getTabs(vobVb);
			List tempList1 = new ArrayList<NumSubTabVb>();
			for(PlanningTabsVb planVb:list1){
				NumSubTabVb vObj = new NumSubTabVb();
				vObj.setNumSubTab(Integer.parseInt(planVb.getTabSequence()));
				vObj.setDescription(planVb.getCaption());
				tempList1.add(vObj);
			}
			arrListLocal.add(tempList1);
			arrListLocal.add(noOfDaysInYear);
			arrListLocal.add(sbuList);
			arrListLocal.add(accountOfficers); 
			exceptionCode.setOtherInfo(arrListLocal);
			exceptionCode.setRequest(vobVb);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	private void setMrlLinesDesc(List<VisionPlanningDataEntryVb> listPlanningData){
		String prevDesc = "";
		for(VisionPlanningDataEntryVb planVb:listPlanningData){
			if(prevDesc.equalsIgnoreCase(planVb.getMrlDesc())){
				planVb.setMrlDesc("");
			}else{
				prevDesc = planVb.getMrlDesc();
			}
		}
	}
	private List<VisionPlanningDataEntryVb> parseData(List<VisionPlanningDataEntryVb> listPlanningData, int months, 
			int templateId,String noOfDaysInYear){
		List<VisionPlanningDataEntryVb> result = new ArrayList<VisionPlanningDataEntryVb>();
		if(listPlanningData == null || listPlanningData.isEmpty()) return listPlanningData;
		int size = listPlanningData.size()/months;
		DecimalFormat formatter = new DecimalFormat("###,###,###.00");
		if(templateId > 1){
			for(int i = 0; i<size; i++){
				VisionPlanningDataEntryVb planVb = listPlanningData.get(i);
				VisionPlanningDataEntryVb vObj = planVb;
				int year = Integer.parseInt(planVb.getPeriod().substring(0, 4));
				vObj.setStartMonth(1);
				vObj.setEndMonth(months);
				vObj.setLableYear(year);
				double total = 0d;
				for(int j =1; j<=months; j++){
					int idx = (i+(size*(j-1)));
					VisionPlanningDataEntryVb tempObj =listPlanningData.get(idx);
					String columnData = null;
					
					if(vObj.isEopFlag()){columnData = tempObj.getEop() == null ? "": tempObj.getEop();}
					else if(vObj.isAvgFlag()){columnData = tempObj.getAvg() == null ? "": tempObj.getAvg();}
					else if(vObj.isPnlFlag()){columnData = tempObj.getPnl() == null ? "": tempObj.getPnl();}
					else if(vObj.isPoolFlag()){columnData = tempObj.getPool() == null ? "": tempObj.getPool();}
					else if(vObj.isTransCountFlag()){columnData = tempObj.getTransCount() == null ? "": tempObj.getTransCount();}
					else if(vObj.isTvFlag()){columnData = tempObj.getTransValume() == null ? "": tempObj.getTransValume();}
					
					invokeMethod("setColumn"+j, vObj, columnData);
					invokeMethod("setSesColumn"+j, vObj, columnData);
					invokeMethod("setPeriod"+j, vObj, tempObj.getPeriod());
					vObj.setMrlType(tempObj.getMrlType());
					invokeMethod("setNumOfDaysFor"+j,vObj,tempObj.getNumOfDaysForMonth());
					total += ValidationUtil.isNumericDecimal(columnData) ? Double.parseDouble(columnData) : 0;
				}
				vObj.setYtd((total == 0)? "": formatter.format(total));
				vObj.setSesYtd(total == 0? "": String.valueOf(total));
				vObj.setNumOfColumn(months);
				result.add(vObj);
			}
		}else{
			for(int i = 0; i<size; i++){
				VisionPlanningDataEntryVb planVb = listPlanningData.get(i);
				VisionPlanningDataEntryVb vObj = planVb;
				int year = Integer.parseInt(planVb.getPeriod().substring(0, 4));
				vObj.setStartMonth(1);
				vObj.setEndMonth(months);
				vObj.setLableYear(year);
				double pnlTotal, avgTotal, eopTotal, poolTotal, tcountTotal, tvolumeTotal;
				eopTotal = avgTotal = pnlTotal = poolTotal= tcountTotal = tvolumeTotal = 0.00;
				double  spreadTotal, custRateTotal =  spreadTotal = 0.00;
				int daysPerMonth = 1;
				for(int j =1; j<=months; j++){
					int idx = (i+(size*(j-1)));
//					if(j!=1){
					VisionPlanningDataEntryVb tempObj = listPlanningData.get(idx);
					invokeMethod("setPeriod"+j,vObj,tempObj.getPeriod());
					vObj.setMrlType(tempObj.getMrlType());
					invokeMethod("setNumOfDaysFor"+j,vObj,tempObj.getNumOfDaysForMonth());

					daysPerMonth += tempObj.getNumOfDaysForMonth();
					
					String eop,  avg,  pnl,  pool,  tcount,  tvolume;
					String  custRate, poolRate, spread;
					eop=  avg=  pnl=  pool=  tcount=  tvolume = "";
					 custRate = poolRate = spread = "";

					if(vObj.isEopFlag() == true){
						eop = tempObj.getEop();
						invokeMethod("setSesEop"+j, vObj, eop);
						invokeMethod("setEop"+j, vObj, eop);
					}if(vObj.isAvgFlag() == true){
						avg = tempObj.getAvg();
						invokeMethod("setSesAvg"+j, vObj, avg);
						invokeMethod("setAvg"+j, vObj, avg);
					}if(vObj.isPnlFlag() == true){
						pnl = tempObj.getPnl();
						invokeMethod("setSesPnl"+j, vObj, pnl);
						invokeMethod("setPnl"+j, vObj, pnl);
					}if(vObj.isPoolFlag() == true){
						pool = tempObj.getPool();
						invokeMethod("setSesPool"+j, vObj, pool);
						invokeMethod("setPool"+j, vObj, pool);
					}if(vObj.isTransCountFlag() == true){
						tcount = tempObj.getTransCount();
						invokeMethod("setSesTcount"+j, vObj, tcount);
						invokeMethod("setTcount"+j, vObj, tcount);
					}if(vObj.isTvFlag() == true){
						tvolume = tempObj.getTransValume();
						invokeMethod("setSesTvolume"+j, vObj, tvolume);
						invokeMethod("setTvolume"+j, vObj, tvolume);
					}if(vObj.isCustRateFlag() == true){
						custRate = tempObj.getCustRate();
						invokeMethod("setCustRate"+j, vObj, custRate);
					}if(vObj.isPoolRateFlag() == true){
						poolRate = tempObj.getPoolRate();
						invokeMethod("setPoolRate"+j, vObj, poolRate);
					}if(vObj.isSpreadFlag() == true){
						spread = tempObj.getSpread();
						invokeMethod("setSpread"+j, vObj, spread);
					} 
					eopTotal += (ValidationUtil.isNumericDecimal(eop) ? Double.parseDouble(eop) : 0);
					avgTotal += (ValidationUtil.isNumericDecimal(avg) ? Double.parseDouble(avg) : 0);
					pnlTotal += (ValidationUtil.isNumericDecimal(pnl) ? Double.parseDouble(pnl) : 0);
					poolTotal += (ValidationUtil.isNumericDecimal(pool) ? Double.parseDouble(pool) : 0);
					tcountTotal += (ValidationUtil.isNumericDecimal(tcount) ? Double.parseDouble(tcount) : 0);
					tvolumeTotal += (ValidationUtil.isNumericDecimal(tvolume) ? Double.parseDouble(tvolume) : 0);
					custRateTotal += (ValidationUtil.isNumericDecimal(custRate) ? Double.parseDouble(custRate) : 0);
					spreadTotal += (ValidationUtil.isNumericDecimal(spread) ? Double.parseDouble(spread) : 0);
				}
				vObj.setEopYtd(eopTotal == 0? "": formatter.format(eopTotal));
				vObj.setSesEopYtd(eopTotal == 0? "": String.valueOf(eopTotal));
				if(avgTotal != 0)
					vObj.setAvgYtd((avgTotal/months) == 0 ? "": formatter.format((avgTotal/months)));
				vObj.setSesAvgYtd(String.valueOf(avgTotal/months));
				vObj.setPnlYtd((pnlTotal == 0)? "": formatter.format(pnlTotal));
				vObj.setSesPnlYtd(pnlTotal == 0? "": String.valueOf(pnlTotal));
				vObj.setPoolYtd(poolTotal == 0? "": formatter.format(poolTotal));
				vObj.setSesPoolYtd(poolTotal == 0? "": String.valueOf(poolTotal));
				vObj.setTcountYtd(tcountTotal == 0? "": formatter.format(tcountTotal));
				vObj.setSesTcountYtd(tcountTotal == 0? "": String.valueOf(tcountTotal));
				vObj.setTvolumeYtd(tvolumeTotal == 0? "": formatter.format(tvolumeTotal));
				vObj.setSesTvolumeYtd(tvolumeTotal == 0? "": String.valueOf(tvolumeTotal));
				
				double poolRate = 0.00;
				String avgYtd = vObj.getSesAvgYtd();
				if(ValidationUtil.isValid(avgYtd) && avgYtd.indexOf("-") == 0){
					poolRate = ((poolTotal/Double.parseDouble(avgYtd))*(360/daysPerMonth));
					vObj.setPoolRateYtd(formatter.format(poolRate));
				}else{
					poolRate = (poolTotal/Double.parseDouble(avgYtd))*(360/daysPerMonth);
					vObj.setPoolRateYtd(formatter.format(poolRate));
				}			
				vObj.setNumOfColumn(months);
				vObj.setNoOfDaysInYear(noOfDaysInYear);
				result.add(vObj);
			}
		}
		return result;
	}
	private void invokeMethod(String methodName,Object object, String value){
		Class[] paramString = new Class[1];	
		paramString[0] = String.class;
		try {
			Method m = VisionPlanningDataEntryVb.class.getMethod(methodName, paramString);
			m.setAccessible(true);
			m.invoke(object, value);
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	private void invokeMethod(String methodName,Object object, int value){
		Class[] paramString = new Class[1];	
		paramString[0] = int.class;
		try {
			Method m = VisionPlanningDataEntryVb.class.getMethod(methodName, paramString);
			m.setAccessible(true);
			m.invoke(object, value);
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	private Object invokeGetMethod(String methodName,Object object){
		Class[] paramString = new Class[1];	
		paramString[0] = String.class;
		try {
			Method m = VisionPlanningDataEntryVb.class.getMethod(methodName, paramString);
			m.setAccessible(true);
			return m.invoke(object);
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
		return null;
	}
	private void parseMonthsData(int month, VisionPlanningDataEntryVb planVb){
		planVb.setProducts(planVb.getProducts()==null ? "": planVb.getProducts());
		planVb.setColumnNames(planVb.getColumnNames()==null ? "": planVb.getColumnNames());
		if(month > 18){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.YEAR_NOT_MAINTAIN, "Query", "");
			String msg = "Month ["+month+"] not supported";
			exceptionCode.setErrorMsg(msg);
			exceptionCode.setErrorCode(1);
			throw new RuntimeCustomException(exceptionCode);
		}
		if(planVb.getTemplateId() != 1){
			if(planVb.isEopFlag()){invokeMethod("setColumn"+month, planVb, planVb.getEop()==null ? "": planVb.getEop());}
			else if(planVb.isAvgFlag()){invokeMethod("setColumn"+month, planVb, planVb.getAvg()==null ? "": planVb.getAvg());}
			else if(planVb.isPnlFlag()){invokeMethod("setColumn"+month, planVb, planVb.getPnl()==null ? "": planVb.getPnl());}
			else if(planVb.isPoolFlag()){invokeMethod("setColumn"+month, planVb, planVb.getPool()==null ? "": planVb.getPool());}
			else if(planVb.isTransCountFlag()){invokeMethod("setColumn"+month, planVb, planVb.getTransCount()==null ? "": planVb.getTransCount());}
			else if(planVb.isTvFlag()){invokeMethod("setColumn"+month, planVb, planVb.getTransValume()==null ? "": planVb.getTransValume());}
		}else{
			if(planVb.isEopFlag())invokeMethod("setEop"+month, planVb, planVb.getEop()==null ? "": planVb.getEop());
			if(planVb.isAvgFlag())invokeMethod("setAvg"+month, planVb, planVb.getAvg()==null ? "": planVb.getAvg());
			if(planVb.isPnlFlag())invokeMethod("setPnl"+month, planVb, planVb.getPnl()==null ? "": planVb.getPnl());
			if(planVb.isPoolFlag())invokeMethod("setPoolRate"+month, planVb, planVb.getPoolRate()==null ? "": planVb.getPoolRate());
			if(planVb.isTransCountFlag())invokeMethod("setTcount"+month, planVb, planVb.getTransCount()==null ? "": planVb.getTransCount());
			if(planVb.isTvFlag())invokeMethod("setTvolume"+month, planVb, planVb.getTransValume()==null ? "": planVb.getTransValume());
		}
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
    public ExceptionCode saveAndRetrive(List<BudgetForecastVb> vObjects, BudgetForecastVb vobVb, 
    		 List<VisionPlanningDataEntryVb> list, int months, String noOfDaysInYear){
    	ExceptionCode exceptionCode  = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		try{
			if(vObjects != null && !vObjects.isEmpty()){
				formateData(vObjects,"SC"+currentUserId);
				exceptionCode = getScreenDao().doUpdateApprRecord(vObjects);
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
			}
			vobVb.setSessionId("SC"+currentUserId);
			BudgetForecastVb budgetForecastVb = getBudgetForecastDao().callProcToLoadData(vobVb);
			if(budgetForecastVb == null || "1".equalsIgnoreCase(budgetForecastVb.getProcStatus()) || "-1".equalsIgnoreCase(budgetForecastVb.getProcStatus())){
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorCode(Integer.parseInt(budgetForecastVb.getOucStatus()));
				exceptionCode.setErrorMsg(budgetForecastVb.getErrorDesc()); 
				return exceptionCode;
			}
			List<Object> dataByTab = new ArrayList<Object>(list.size());
			for(VisionPlanningDataEntryVb vObj:list){
				boolean computeBalTypes = false;
				if(vObj.getTemplateId() == 1 &&( vObj.isCustRateFlag() == true || vObj.isPoolRateFlag() == true || vObj.isSpreadFlag() == true)){
					computeBalTypes = true;
				}
				List<VisionPlanningDataEntryVb> listData = new ArrayList<VisionPlanningDataEntryVb>(0);
				vObj.setVisionSbu(vobVb.getVisionSbu());
				vObj.setAccountOfficer(vobVb.getAccountOfficer());
				vObj.setCountry(vobVb.getCountry());
				vObj.setLeBook(vobVb.getLeBook());
				//Get Data only for Default SBU and default Account Officer
				List<VisionPlanningDataEntryVb> collTemp = getBudgetForecastDao().getPlanningStgData(vObj, computeBalTypes);
				if(collTemp != null && !collTemp.isEmpty()){
					List<VisionPlanningDataEntryVb> result = parseData(collTemp, months, vObj.getTemplateId(), noOfDaysInYear);
					if(vObj.getTemplateId() != 3)
						setMrlLinesDesc(result);
					dataByTab.add(result);
				}else{
					dataByTab.add(listData);
				}
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setResponse(dataByTab);
			exceptionCode.setRequest(vobVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Save Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
    }
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(ExceptionCode ecode, List<BudgetForecastVb> vObjects){
		ExceptionCode exceptionCode  = null;
		BudgetForecastVb vObject = (BudgetForecastVb) ecode.getOtherInfo();
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		String year = getVisionVariableValue("PLANNING_YEAR");
		String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE"); 		
		vObject.setSessionId("SC"+currentUserId);
		vObject.setVisionId(""+currentUserId);
		vObject.setPlanYear(year);
		vObject.setPlanDataSource(dataSource);
		vObject.setPlanOuc(vObject.getField1());
		try{
			if(getBudgetForecastDao().validateVisionOucsData(vObject) == 0){
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				exceptionCode.setErrorMsg("Year["+vObject.getPlanYear()+"], Data Source ["+vObject.getPlanDataSource()+"] OUC["+vObject.getPlanOuc()+"] not configured in Planning Congfiguration");
			}
			formateData(vObjects,vObject.getSessionId());
			exceptionCode = getScreenDao().doUpdateApprRecord(vObjects);
			vObject = getBudgetForecastDao().callProcToSaveData(vObject);
			if(vObject == null || "1".equalsIgnoreCase(vObject.getOucStatus()) || "-1".equalsIgnoreCase(vObject.getOucStatus())){
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				exceptionCode.setErrorMsg(vObject.getErrorDesc()); 
				return exceptionCode;
			}
			vObject.setPlanOucStatus(20);
			exceptionCode = getBudgetForecastDao().updateVisionPlanningOucStatus(vObject);
			if(ValidationUtil.isValid(exceptionCode.getErrorMsg()) && exceptionCode.getErrorMsg().contains("Modify"))
				exceptionCode.setErrorMsg(exceptionCode.getErrorMsg().replaceAll("Modify", "Save"));

			ArrayList<BudgetForecastVb> coll =  (ArrayList<BudgetForecastVb>) getBudgetForecastDao().getMakerVerfierStatusDateLostModified(vObject);
			vObject.setPlanOucStatus(coll.get(0).getPlanOucStatus());
			vObject.setMaker(coll.get(0).getPlanningMaker());
			vObject.setVerifier(coll.get(0).getPlanningVerifier());
			vObject.setDateLastModified(coll.get(0).getPlanDateLastModified());			
			
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
	}
	public ExceptionCode submitRecord(BudgetForecastVb vObject){
		ExceptionCode exceptionCode  = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		String year = getVisionVariableValue("PLANNING_YEAR");
		String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE"); 		
		vObject.setSessionId("SC"+currentUserId);
		vObject.setVisionId(""+currentUserId);
		vObject.setMaker(currentUserId);
		vObject.setPlanYear(year);
		vObject.setPlanDataSource(dataSource);
		vObject.setPlanOuc(vObject.getField1());
		try{
			vObject.setPlanOucStatus(30);
			exceptionCode = getBudgetForecastDao().updateVisionPlanningOucStatus(vObject);
			if(ValidationUtil.isValid(exceptionCode.getErrorMsg()) && exceptionCode.getErrorMsg().contains("Modify"))
				exceptionCode.setErrorMsg(exceptionCode.getErrorMsg().replaceAll("Modify", "Submit"));
			ArrayList<BudgetForecastVb> coll =  (ArrayList<BudgetForecastVb>) getBudgetForecastDao().getMakerVerfierStatusDateLostModified(vObject);
			vObject.setPlanOucStatus(coll.get(0).getPlanOucStatus());
			vObject.setMaker(coll.get(0).getPlanningMaker());
			vObject.setVerifier(coll.get(0).getPlanningVerifier());
			vObject.setDateLastModified(coll.get(0).getPlanDateLastModified());			
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
	}	
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(BudgetForecastVb vObject){
		ExceptionCode exceptionCode  = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		String year = getVisionVariableValue("PLANNING_YEAR");
		String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE"); 		
		vObject.setSessionId("SC"+currentUserId);
		vObject.setVisionId(""+currentUserId);
		vObject.setMaker(currentUserId); 
		vObject.setPlanYear(year);
		vObject.setPlanDataSource(dataSource);
		vObject.setPlanOuc(vObject.getField1());
		try{
			vObject.setPlanOucStatus(20);
			exceptionCode = getBudgetForecastDao().updateVisionPlanningOucStatus(vObject);
			if(ValidationUtil.isValid(exceptionCode.getErrorMsg()) && exceptionCode.getErrorMsg().contains("Modify"))
				exceptionCode.setErrorMsg(exceptionCode.getErrorMsg().replaceAll("Modify", "Reject"));
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(BudgetForecastVb vObject){
		ExceptionCode exceptionCode  = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		String year = getVisionVariableValue("PLANNING_YEAR");
		String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE"); 		
		vObject.setSessionId("SC"+currentUserId);
		vObject.setVisionId(""+currentUserId);
		vObject.setMaker(vObject.getPlanningMaker());
		vObject.setVerifier(currentUserId);		
		vObject.setPlanYear(year);
		vObject.setPlanDataSource(dataSource);
		vObject.setPlanOuc(vObject.getField1());
		vObject.setVerifier(currentUserId);
		try{
			vObject.setPlanOucStatus(40);
			exceptionCode = getBudgetForecastDao().updateForecastHeadersStatus(vObject);
			if(ValidationUtil.isValid(exceptionCode.getErrorMsg()) && exceptionCode.getErrorMsg().contains("Modify"))
				exceptionCode.setErrorMsg(exceptionCode.getErrorMsg().replaceAll("Modify", "Approve"));
			
			ArrayList<BudgetForecastVb> coll =  (ArrayList<BudgetForecastVb>) getBudgetForecastDao().getMakerVerfierStatusDateLostModified(vObject);
			vObject.setPlanOucStatus(coll.get(0).getPlanOucStatus());
			vObject.setMaker(coll.get(0).getPlanningMaker());
			vObject.setVerifier(coll.get(0).getPlanningVerifier());
			vObject.setDateLastModified(coll.get(0).getPlanDateLastModified());
			
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
	}	
	private void formateData(List<BudgetForecastVb> vObjects, String sessionId){
		for(BudgetForecastVb vObj:vObjects){
			vObj.setSessionId(sessionId);
			boolean isChecked = false;
			if(vObj.getTeplateId() == 2){
				vObj.setTeplateId(2);
			}
			if(ValidationUtil.isValid(vObj.getEop())){
				vObj.setEop(vObj.getEop().replaceAll(",", ""));
				vObj.setEop("NaN.00".equalsIgnoreCase(vObj.getEop()) ? "" : vObj.getEop());
				vObj.setEopFlag("Y");
				isChecked = true;
			}else{
				vObj.setEopFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getAvg())){
				vObj.setAvg(vObj.getAvg().replaceAll(",", ""));
				vObj.setAvg("NaN.00".equalsIgnoreCase(vObj.getAvg()) ? "" : vObj.getAvg());
				vObj.setAvgFlag("Y");
				isChecked = true;
			}else{
				vObj.setAvgFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getPnl())){
				vObj.setPnl(vObj.getPnl().replaceAll(",", ""));
				vObj.setPnl("NaN.00".equalsIgnoreCase(vObj.getPnl()) ? "" : vObj.getPnl());
				vObj.setPnlFlag("Y");
				isChecked = true;
			}else{
				vObj.setPnlFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getPool())){
				vObj.setPool(vObj.getPool().replaceAll(",", ""));
				vObj.setPool("NaN.00".equalsIgnoreCase(vObj.getPool()) ? "" : vObj.getPool());
				vObj.setPoolFlag("Y");
				isChecked = true;
			}else{
				vObj.setPoolFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getTcount())){
				vObj.setTcount(vObj.getTcount().replaceAll(",", ""));
				vObj.setTcount("NaN.00".equalsIgnoreCase(vObj.getTcount()) ? "" : vObj.getTcount());
				vObj.setTcountFlag("Y");
				isChecked = true;
			}else{
				vObj.setTcountFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getTvolume())){
				vObj.setTvolume(vObj.getTvolume().replaceAll(",", ""));
				vObj.setTvolume("NaN.00".equalsIgnoreCase(vObj.getTvolume()) ? "" : vObj.getTvolume());
				vObj.setTvolumeFlag("Y");
				isChecked = true;
			}else{
				vObj.setTvolumeFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getCustRate())){
				vObj.setCustRate(vObj.getCustRate().replaceAll(",", ""));
				vObj.setCustRate("NaN.00".equalsIgnoreCase(vObj.getCustRate()) || "Infinity.00".equalsIgnoreCase(vObj.getCustRate()) ? "" : vObj.getCustRate());
				vObj.setCustRateFlag("Y");
				isChecked = true;
			}else{
				vObj.setCustRateFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getPoolRate())){
				vObj.setPoolRate(vObj.getPoolRate().replaceAll(",", ""));
				vObj.setPoolRate("NaN.00".equalsIgnoreCase(vObj.getPoolRate()) || "Infinity.00".equalsIgnoreCase(vObj.getPoolRate()) ? "" : vObj.getPoolRate());
				vObj.setPoolRateFlag("Y");
				isChecked = true;
			}else{
				vObj.setPoolRateFlag("N");
			}
			if(ValidationUtil.isValid(vObj.getSpread())){
				vObj.setSpread(vObj.getSpread().replaceAll(",", ""));
				vObj.setSpread("NaN.00".equalsIgnoreCase(vObj.getSpread()) || "Infinity.00".equalsIgnoreCase(vObj.getSpread()) ? "" : vObj.getSpread());				
				vObj.setSpreadFlag("Y");
				isChecked = true;
			}else{
				vObj.setSpreadFlag("N");
			}
			vObj.setChecked(isChecked);
		}
	}
	@Override
	protected AbstractDao<BudgetForecastVb>  getScreenDao() {
		return budgetForecastDao;
	}

	@Override
	protected void setAtNtValues(BudgetForecastVb object) {
	}

	@Override
	protected void setVerifReqDeleteType(BudgetForecastVb object) {
	}

	public BudgetForecastDao getBudgetForecastDao() {
		return budgetForecastDao;
	}

	public void setBudgetForecastDao(BudgetForecastDao budgetForecastDao) {
		this.budgetForecastDao = budgetForecastDao;
	}
	
}
