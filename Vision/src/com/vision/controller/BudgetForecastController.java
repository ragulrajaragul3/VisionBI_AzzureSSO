package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.vb.BudgetForecastVb;
import com.vision.vb.VisionPlanningDataEntryVb;
import com.vision.wb.BudgetForecastWb;
public class BudgetForecastController extends MultiActionController {

	private BudgetForecastWb budgetForecastWb; 
	
	public BudgetForecastWb getBudgetForecastWb() {
		return budgetForecastWb;
	}
	public void setBudgetForecastWb(BudgetForecastWb budgetForecastWb) {
		this.budgetForecastWb = budgetForecastWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BudgetForecast");
			ArrayList arrayList = getBudgetForecastWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView budgetForecastPlanningModule(HttpServletRequest request,HttpServletResponse response)  {
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BudgetForecastPlanningModule");
			BudgetForecastVb budgetForecastVb=new BudgetForecastVb();
			ServletRequestDataBinder binder = createBinder(request, budgetForecastVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetForecastWb().getPageLoadValues1(budgetForecastVb);
			if(exceptionCode.getErrorCode()==0){
				exceptionCode.setErrorCode(1);
				exceptionCode.setErrorMsg("Success");
				exceptionCode.setActionType("Success");
			}
			arrListLocal.add(exceptionCode);
			session.setAttribute("pageLoadValues", arrListLocal);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BudgetForecastPlanningModule");
			BudgetForecastVb budgetForecastVb=new BudgetForecastVb();
			ServletRequestDataBinder binder = createBinder(request, budgetForecastVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetForecastWb().reject(budgetForecastVb);
			exceptionCode.setActionType("REJECT");
			arrListLocal.add(exceptionCode);
			session.setAttribute("pageLoadValues", arrListLocal);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BudgetForecastPlanningModule");
			BudgetForecastVb budgetForecastVb=new BudgetForecastVb();
			ServletRequestDataBinder binder = createBinder(request, budgetForecastVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetForecastWb().approve(budgetForecastVb);
			exceptionCode.setActionType("APPROVE");
			arrListLocal.add(exceptionCode);
			session.setAttribute("pageLoadValues", arrListLocal);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView saveRetrive(HttpServletRequest request,HttpServletResponse response)  {
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		
		ModelAndView modelAndView = null;
		List<BudgetForecastVb> budgetForecastVbList = new ArrayList<BudgetForecastVb>();
		List<VisionPlanningDataEntryVb> visionPlanningDataEntryList = new ArrayList<VisionPlanningDataEntryVb>();
		ExceptionCode exceptionCode = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BudgetForecastPlanningModule");
			VisionPlanningDataEntryVb visionPlanningDataEntryVb=new VisionPlanningDataEntryVb();
			BudgetForecastVb budgetForecastVb=new BudgetForecastVb();
			ServletRequestDataBinder binder = createBinder(request, budgetForecastVb);
			binder.bind(request);
			
			exceptionCode = new ExceptionCode();
			exceptionCode.setOtherInfo(budgetForecastVb);
			String noOfDaysInYear="0";
			int months=0;
			if(request.getParameter("noOfDaysInYear") != null)
				noOfDaysInYear=request.getParameter("noOfDaysInYear");
			if(request.getParameter("months") != null)
				months=Integer.parseInt(request.getParameter("months"));
			if(request.getParameter("planDataSourceVal") != null)
				budgetForecastVb.setPlanDataSource(request.getParameter("planDataSourceVal"));
			
			visionPlanningDataEntryList = generateDataList(request, visionPlanningDataEntryVb);
			budgetForecastVbList = generateList(request, budgetForecastVb);
			ExceptionCode exceptionCode1 = getBudgetForecastWb().saveAndRetrive(budgetForecastVbList,budgetForecastVb,visionPlanningDataEntryList,months,noOfDaysInYear);
			
		  	ArrayList arrListMain  = null;
			ArrayList<VisionPlanningDataEntryVb> accountOfficersAC = new ArrayList();
	
			if(session.getAttribute("pageLoadValues") != null){
					List queryList = (ArrayList)session.getAttribute("pageLoadValues");
						exceptionCode = (ExceptionCode)queryList.get(0);
							arrListMain = (ArrayList)exceptionCode.getOtherInfo();
							arrListMain.set(6, exceptionCode1.getResponse());
							exceptionCode.setRequest(exceptionCode1.getRequest());
							exceptionCode.setErrorCode(exceptionCode1.getErrorCode());
							exceptionCode.setErrorMsg(exceptionCode1.getErrorMsg());
			}
			exceptionCode.setActionType("SAVERETRIEVE");
			arrListLocal.add(exceptionCode);
			session.setAttribute("pageLoadValues", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView submit(HttpServletRequest request,HttpServletResponse response)  {
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BudgetForecastPlanningModule");
			BudgetForecastVb budgetForecastVb=new BudgetForecastVb();
			ServletRequestDataBinder binder = createBinder(request, budgetForecastVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetForecastWb().submitRecord(budgetForecastVb);
			exceptionCode.setActionType("Submit");
			arrListLocal.add(exceptionCode);
			session.setAttribute("pageLoadValues", arrListLocal);
			modelAndView.addObject("QueryResults", arrListLocal);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
		
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ModelAndView modelAndView = null;
		List<BudgetForecastVb> budgetForecastVbList = new ArrayList<BudgetForecastVb>();
		ExceptionCode exceptionCode = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BudgetForecastPlanningModule");
			BudgetForecastVb budgetForecastVb=new BudgetForecastVb();
			ServletRequestDataBinder binder = createBinder(request, budgetForecastVb);
			binder.bind(request);
			exceptionCode = new ExceptionCode();
			exceptionCode.setOtherInfo(budgetForecastVb);
			budgetForecastVbList = generateList(request, budgetForecastVb);
			ExceptionCode exceptionCode1 = getBudgetForecastWb().modifyRecord(exceptionCode, budgetForecastVbList);
			exceptionCode1.setActionType("MODIFY");
			arrListLocal.add(exceptionCode1);
			session.setAttribute("pageLoadValues", arrListLocal);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<VisionPlanningDataEntryVb> generateDataList(HttpServletRequest request, VisionPlanningDataEntryVb vObjMain){
		List<VisionPlanningDataEntryVb> list = new ArrayList<VisionPlanningDataEntryVb>();
		VisionPlanningDataEntryVb vObject;
		int tabsArrayC = Integer.parseInt(request.getParameter("tabsArrayC"));
		for(int i = 0; i<tabsArrayC; i++){
			vObject = new VisionPlanningDataEntryVb();

			if(request.getParameter("tabtemplateId"+i) != null)
				vObject.setTemplateId(Integer.parseInt(request.getParameter("tabtemplateId"+i)));

			if(request.getParameter("tabisCustRateFlag"+i) != null)
				vObject.setCustRateFlag(Boolean.parseBoolean(request.getParameter("tabisCustRateFlag"+i)));

			if(request.getParameter("tabisPoolRateFlag"+i) != null)
				vObject.setPoolRateFlag(Boolean.parseBoolean(request.getParameter("tabisPoolRateFlag"+i)));

			if(request.getParameter("tabisSpreadFlag"+i) != null)
				vObject.setSpreadFlag(Boolean.parseBoolean(request.getParameter("tabisSpreadFlag"+i)));

			if(request.getParameter("tabyear"+i) != null)
				vObject.setYear(request.getParameter("tabyear"+i));

			if(request.getParameter("tabdataSource"+i) != null)
				vObject.setDataSource(request.getParameter("tabdataSource"+i));

			if(request.getParameter("tabtabId"+i) != null)
				vObject.setTabId(Integer.parseInt(request.getParameter("tabtabId"+i)));

			if(request.getParameter("tabVisionSbu"+i) != null)
				vObject.setVisionSbuDesc(request.getParameter("visionSbu"));
			
			if(request.getParameter("tabVisionSbu"+i) != null)
				  vObject.setVisionSbu(request.getParameter("visionSbu"));
		
			if(request.getParameter("tabAccountOfficer"+i) != null)
				  vObject.setAccountOfficer(request.getParameter("accountOfficer"));

			if(request.getParameter("tabCountry"+i) != null)
				vObject.setCountry(request.getParameter("tabCountry"+i));

			if(request.getParameter("tabLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("tabLeBook"+i));

			if(request.getParameter("tabVisionOuc"+i) != null)
				vObject.setVisionOuc(request.getParameter("tabVisionOuc"+i));

			if(request.getParameter("tabSessionId"+i) != null)
				vObject.setSessionId(request.getParameter("tabSessionId"+i));
			list.add(vObject);
		}			
		return list;
	}
	
	public List<BudgetForecastVb> generateList(HttpServletRequest request, BudgetForecastVb vObjMain){
			List<BudgetForecastVb> list = new ArrayList<BudgetForecastVb>();
			BudgetForecastVb vObject;
			List<BudgetForecastVb> listTEMP = new ArrayList<BudgetForecastVb>();

			int tabsArrayC = Integer.parseInt(request.getParameter("tabsArrayC"));
			for(int i = 0; i<tabsArrayC; i++){
				vObject = new BudgetForecastVb();
	
				if(request.getParameter("tabtemplateId"+i) != null)
					vObject.setTeplateId(Integer.parseInt(request.getParameter("tabtemplateId"+i)));
				
					if(vObject.getTeplateId() == 3 || vObject.getTeplateId() == 2){
					
						boolean eopFlag = false;
						if(request.getParameter("eopFlag"+i) != null)
							 eopFlag = Boolean.parseBoolean(request.getParameter("eopFlag"+i));
	
						boolean avgFlag = false;
						if(request.getParameter("avgFlag"+i) != null)
							avgFlag = Boolean.parseBoolean(request.getParameter("avgFlag"+i));
	
						boolean pnlFlag = false;
						if(request.getParameter("pnlFlag"+i) != null)
							pnlFlag = Boolean.parseBoolean(request.getParameter("pnlFlag"+i));
	
						boolean poolFlag = false;
						if(request.getParameter("poolFlag"+i) != null)
							poolFlag = Boolean.parseBoolean(request.getParameter("poolFlag"+i));
	
						boolean transCountFlag = false;
						if(request.getParameter("transCountFlag"+i) != null)
							transCountFlag = Boolean.parseBoolean(request.getParameter("transCountFlag"+i));
	
						boolean tvFlag = false;
						if(request.getParameter("tvFlag"+i) != null)
							tvFlag = Boolean.parseBoolean(request.getParameter("tvFlag"+i));
	
						boolean custRateFlag = false;
						if(request.getParameter("custRateFlag"+i) != null)
							custRateFlag = Boolean.parseBoolean(request.getParameter("custRateFlag"+i));
	
						boolean spreadFlag = false;
						if(request.getParameter("spreadFlag"+i) != null)
							spreadFlag = Boolean.parseBoolean(request.getParameter("spreadFlag"+i));
	
						if(request.getParameter("tabtabId"+i) != null)
							vObject.setTabId(Integer.parseInt(request.getParameter("tabtabId"+i)));

						if(request.getParameter("tabtemplateId"+i) != null)
							vObject.setTeplateId(Integer.parseInt(request.getParameter("tabtemplateId"+i)));
						
								int monthCount = Integer.parseInt(request.getParameter("monthCount"));
								int mrlCount = Integer.parseInt(request.getParameter("tabmrlCount"+vObject.getTabId()));
								
								for(int j = 0; j<mrlCount; j++){
			
									for(int k= 0; k< monthCount; k ++){
										vObject = new BudgetForecastVb();
			
										if(request.getParameter("tabAccountOfficer"+i) != null)
											vObject.setAccountOfficer(request.getParameter("tabAccountOfficer"+i));
										
										if(request.getParameter("tabCountry"+i) != null)
											vObject.setCountry(request.getParameter("tabCountry"+i));
			
										if(request.getParameter("tabLeBook"+i) != null)
											vObject.setLeBook(request.getParameter("tabLeBook"+i));
			
										if(request.getParameter("tabyear"+i) != null)
											vObject.setPlanYear(request.getParameter("tabyear"+i));
			
										if(request.getParameter("tabdataSource"+i) != null)
											vObject.setPlanDataSource(request.getParameter("tabdataSource"+i));
									
										if(request.getParameter("tabVisionOuc"+i) != null)
											vObject.setPlanOuc(request.getParameter("tabVisionOuc"+i));
			
										if(request.getParameter("tabtabId"+i) != null)
											vObject.setTabId(Integer.parseInt(request.getParameter("tabtabId"+i)));
			
										if(request.getParameter("tabtemplateId"+i) != null)
											vObject.setTeplateId(Integer.parseInt(request.getParameter("tabtemplateId"+i)));
										
										if(request.getParameter("tabVisionSbu"+i) != null)
											vObject.setVisionSbu(request.getParameter("tabVisionSbu"+i));
										
										int tabIdx=i+1;
										if(request.getParameter("mrlLineTemp"+vObject.getTabId()+j) != null)
											vObject.setMrlLine(request.getParameter("mrlLineTemp"+vObject.getTabId()+j));
										if(request.getParameter("pdtLineTemp"+vObject.getTabId()+j) != null)
												vObject.setProduct(request.getParameter("pdtLineTemp"+vObject.getTabId()+j));
										
										if(request.getParameter("period"+k) != null)
											vObject.setPeriod(request.getParameter("period"+k));
									
										vObject.setOucStatus(vObjMain.getOucStatus());
										vObject.setNewRecord(vObjMain.isNewRecord());
										vObject.setChecked(true);
										vObject.setVerificationRequired(vObjMain.isVerificationRequired());
											if(eopFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setEop(request.getParameter("Month"+tabIdx+k+j));
											}else if(avgFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setAvg(request.getParameter("Month"+tabIdx+k+j));
											}else if(pnlFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setPnl(request.getParameter("Month"+tabIdx+k+j));
											}else if(poolFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setPool(request.getParameter("Month"+tabIdx+k+j));
											}else if(transCountFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setTcount(request.getParameter("Month"+tabIdx+k+j));
											}else if(tvFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setTvolume(request.getParameter("Month"+tabIdx+k+j));
											}else if(custRateFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setCustRate(request.getParameter("Month"+tabIdx+k+j));
											}else if(spreadFlag){
												if(request.getParameter("Month"+tabIdx+k+j) != null)
													vObject.setSpread(request.getParameter("Month"+tabIdx+k+j));
											}
											if(vObject.getTabId()==7){
												listTEMP.add(vObject);
											}
												
											list.add(vObject);
									}
								}
						
					}else{
						
						if(request.getParameter("tabtabId"+i) != null)
							vObject.setTabId(Integer.parseInt(request.getParameter("tabtabId"+i)));

						if(request.getParameter("tabtemplateId"+i) != null)
							vObject.setTeplateId(Integer.parseInt(request.getParameter("tabtemplateId"+i)));
						
						
						int monthCount = Integer.parseInt(request.getParameter("monthCount"));
						int mrlCount = Integer.parseInt(request.getParameter("tabmrlCount"+vObject.getTabId()));
						
						for(int j = 0; j<mrlCount; j++){
	
							for(int k= 0; k< monthCount; k ++){
								vObject = new BudgetForecastVb();
	
								if(request.getParameter("tabAccountOfficer"+i) != null)
									vObject.setAccountOfficer(request.getParameter("tabAccountOfficer"+i));
								
								if(request.getParameter("tabCountry"+i) != null)
									vObject.setCountry(request.getParameter("tabCountry"+i));
	
								if(request.getParameter("tabLeBook"+i) != null)
									vObject.setLeBook(request.getParameter("tabLeBook"+i));
	
								if(request.getParameter("tabyear"+i) != null)
									vObject.setPlanYear(request.getParameter("tabyear"+i));
	
								if(request.getParameter("tabdataSource"+i) != null)
									vObject.setPlanDataSource(request.getParameter("tabdataSource"+i));
							
								if(request.getParameter("tabVisionOuc"+i) != null)
									vObject.setPlanOuc(request.getParameter("tabVisionOuc"+i));
	
								if(request.getParameter("tabtabId"+i) != null)
									vObject.setTabId(Integer.parseInt(request.getParameter("tabtabId"+i)));
	
								if(request.getParameter("tabtemplateId"+i) != null)
									vObject.setTeplateId(Integer.parseInt(request.getParameter("tabtemplateId"+i)));
								
								if(request.getParameter("tabVisionSbu"+i) != null)
									vObject.setVisionSbu(request.getParameter("tabVisionSbu"+i));
								
								
								vObject.setOucStatus(vObjMain.getOucStatus());
								vObject.setNewRecord(vObjMain.isNewRecord());
								vObject.setChecked(true);
								vObject.setVerificationRequired(vObjMain.isVerificationRequired());
						
								
								int tabIdx=i+1;
								
								if(request.getParameter("period"+tabIdx+j) != null)
									vObject.setPeriod(request.getParameter("period"+tabIdx+j));
								
								boolean eopFlag = false;
								if(request.getParameter("eopFlag"+tabIdx+i) != null)
									 eopFlag = Boolean.parseBoolean(request.getParameter("eopFlag"+tabIdx+i));
	
								boolean avgFlag = false;
								if(request.getParameter("avgFlag"+tabIdx+i) != null)
									avgFlag = Boolean.parseBoolean(request.getParameter("avgFlag"+tabIdx+i));
	
								boolean pnlFlag = false;
								if(request.getParameter("pnlFlag"+tabIdx+i) != null)
									pnlFlag = Boolean.parseBoolean(request.getParameter("pnlFlag"+tabIdx+i));
	
								boolean poolFlag = false;
								if(request.getParameter("poolFlag"+tabIdx+i) != null)
									poolFlag = Boolean.parseBoolean(request.getParameter("poolFlag"+tabIdx+i));
	
								boolean transCountFlag = false;
								if(request.getParameter("transCountFlag"+tabIdx+i) != null)
									transCountFlag = Boolean.parseBoolean(request.getParameter("transCountFlag"+tabIdx+i));
	
								boolean tvFlag = false;
								if(request.getParameter("tvFlag"+tabIdx+i) != null)
									tvFlag = Boolean.parseBoolean(request.getParameter("tvFlag"+tabIdx+i));
	
								boolean custRateFlag = false;
								if(request.getParameter("custRateFlag"+tabIdx+i) != null)
									custRateFlag = Boolean.parseBoolean(request.getParameter("custRateFlag"+tabIdx+i));
	
								boolean spreadFlag = false;
								if(request.getParameter("spreadFlag"+tabIdx+i) != null)
									spreadFlag = Boolean.parseBoolean(request.getParameter("spreadFlag"+tabIdx+i));
								
								if(request.getParameter("mrlLine"+vObject.getTabId()+k) != null)
									vObject.setMrlLine(request.getParameter("mrlLine"+vObject.getTabId()+k));
								if(request.getParameter("pdtLine"+vObject.getTabId()+k) != null)
										vObject.setProduct(request.getParameter("pdtLine"+vObject.getTabId()+k));
								
									if(eopFlag){
										if(request.getParameter("MonthEop"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setEop(request.getParameter("MonthEop"+tabIdx+appendZero(j)+appendZero(k)));
									}
									if(avgFlag){
										if(request.getParameter("MonthAverage"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setAvg(request.getParameter("MonthAverage"+tabIdx+appendZero(j)+appendZero(k)));
									}
									if(pnlFlag){
										if(request.getParameter("MonthPL"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setPnl(request.getParameter("MonthPL"+tabIdx+appendZero(j)+appendZero(k)));
									}
									if(poolFlag){
										if(request.getParameter("MonthPool"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setPool(request.getParameter("MonthPool"+tabIdx+appendZero(j)+appendZero(k)));
									}
									if(transCountFlag){
										if(request.getParameter("MonthTranCnt"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setTcount(request.getParameter("MonthTranCnt"+tabIdx+appendZero(j)+appendZero(k)));
									}
									if(tvFlag){
										if(request.getParameter("MonthTranVol"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setTvolume(request.getParameter("MonthTranVol"+tabIdx+appendZero(j)+appendZero(k)));
									}
									if(custRateFlag){
										if(request.getParameter("MonthcustRate"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setCustRate(request.getParameter("MonthcustRate"+tabIdx+appendZero(j)+appendZero(k)));
									}
								/*	if(custRateFlag){
										if(request.getParameter("MonthPoolRate"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setPoolRate(request.getParameter("MonthPoolRate"+tabIdx+appendZero(j)+appendZero(k)));
									}*/
									if(spreadFlag){
										if(request.getParameter("Monthspread"+tabIdx+appendZero(j)+appendZero(k)) != null)
											vObject.setSpread(request.getParameter("Monthspread"+tabIdx+appendZero(j)+appendZero(k)));
									}
									list.add(vObject);
							}
	
						}
					}
			}
			
		return list;
	}
	
	private String appendZero(int i){
		return (i<=9) ? "0"+i:""+i; 
	}
}