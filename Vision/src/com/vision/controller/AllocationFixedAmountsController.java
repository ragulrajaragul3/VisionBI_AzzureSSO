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
import com.vision.util.ValidationUtil;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationFAChangeVb;
import com.vision.vb.AllocationFixedAmountsVb;
import com.vision.vb.AllocationVariableKeysVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AllocationFixedAmountsWb;

public class AllocationFixedAmountsController extends MultiActionController{
	private AllocationFixedAmountsWb allocationFixedAmountsWb;
	
	public ModelAndView allocationFixedAmount(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationFixedAmountsVb> arrayListFixedAmounts = new ArrayList<AllocationFixedAmountsVb>();
		ArrayList<AllocationFAChangeVb> arrayListFAChanges = new ArrayList<AllocationFAChangeVb>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationFixedAmountMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListFixedAmounts.add(new AllocationFixedAmountsVb());
			arrayListFAChanges.add(new AllocationFAChangeVb());
			allocationControlsVb.setAllocationFixedAmountList(arrayListFixedAmounts);
			allocationControlsVb.setAllocationFAChangesList(arrayListFAChanges);
			ExceptionCode exceptionCode = getAllocationFixedAmountsWb().getQueryResults(allocationControlsVb);
			session.setAttribute("AllFixedAmountTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in queryResults method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView queryAllocationFixedAmountChanges(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationFixedAmountsVb> arrayListFixedAmounts = new ArrayList<AllocationFixedAmountsVb>();
		ArrayList<AllocationFAChangeVb> arrayListFAChanges = new ArrayList<AllocationFAChangeVb>();
		AllocationFixedAmountsVb allocationKeysVb= new AllocationFixedAmountsVb();
		AllocationFAChangeVb allocationKeyChangesVb = new AllocationFAChangeVb();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationFixedAmountMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeysVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, allocationKeyChangesVb);
			binder2.bind(request);
			arrayListFixedAmounts.add(allocationKeysVb);
			arrayListFAChanges.add(allocationKeyChangesVb);
			allocationControlsVb.setAllocationFixedAmountList(arrayListFixedAmounts);
			allocationControlsVb.setAllocationFAChangesList(arrayListFAChanges);
			ExceptionCode exceptionCode = getAllocationFixedAmountsWb().getQueryResultsForChanges(allocationControlsVb);
			session.setAttribute("AllFixedAmountTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in queryResults method.", e);			
			return modelAndView;
		}
	}	
	public ModelAndView fixeAmountPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationFixedAmountsVb> arrayListFixedAmounts = new ArrayList<AllocationFixedAmountsVb>();
		ArrayList<AllocationFAChangeVb> arrayListFAChanges = new ArrayList<AllocationFAChangeVb>();
		ArrayList sessionListData = null;
		AllocationFAChangeVb allocationKeyChangesVb = new AllocationFAChangeVb();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationFixedAmountMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListFixedAmounts.add(new AllocationFixedAmountsVb());
			ServletRequestDataBinder binder2 = createBinder(request, allocationKeyChangesVb);
			binder2.bind(request);			
			arrayListFAChanges.add(allocationKeyChangesVb);

			allocationControlsVb.setAllocationFixedAmountList(arrayListFixedAmounts);
			allocationControlsVb.setAllocationFAChangesList(arrayListFAChanges);
			
			arrayListFixedAmounts = (ArrayList<AllocationFixedAmountsVb>) creatFixedAmountListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationFixedAmountList(arrayListFixedAmounts);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllFixedAmountTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllFixedAmountTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationVarKeyLineList((List<AllocationVariableKeysVb>) sessionListData.get(1));
			}
			exceptionCodeTemp.setRequest(arrayListFixedAmounts);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationFixedAmountsWb().getOucPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllFixedAmountTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in oucPgnQueryResults method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView fixedAmountChangPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationFixedAmountsVb> arrayListFixedAmounts = new ArrayList<AllocationFixedAmountsVb>();
		ArrayList<AllocationFAChangeVb> arrayListFAChanges = new ArrayList<AllocationFAChangeVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationFixedAmountMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListFixedAmounts.add(new AllocationFixedAmountsVb());
			
			AllocationFAChangeVb allocationKeyChangesVb = new AllocationFAChangeVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			
			arrayListFAChanges.add(allocationKeyChangesVb);
			allocationControlsVb.setAllocationFixedAmountList(arrayListFixedAmounts);
			allocationControlsVb.setAllocationFAChangesList(arrayListFAChanges);
			
			arrayListFAChanges = (ArrayList<AllocationFAChangeVb>) creatFAChangesListData(request, allocationKeyChangesVb);
			allocationControlsVb.setAllocationFAChangesList(arrayListFAChanges);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllFixedAmountTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllFixedAmountTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationFixedAmountList((List<AllocationFixedAmountsVb>) sessionListData.get(0));
			}
			exceptionCodeTemp.setRequest(arrayListFAChanges);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationFixedAmountsWb().getLinePaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllFixedAmountTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in oucPgnQueryResults method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationFixedAmountsVb> arrayListFixedAmounts = new ArrayList<AllocationFixedAmountsVb>();
		ArrayList<AllocationFAChangeVb> arrayListFAChanges = new ArrayList<AllocationFAChangeVb>();
		try{
			ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationFixedAmountsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationFixedAmountMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			
			AllocationFAChangeVb allocationKeyChangesVb = new AllocationFAChangeVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			
			arrayListFixedAmounts = (ArrayList<AllocationFixedAmountsVb>) creatFixedAmountListData(request, allocationControlsVb);
			arrayListFAChanges = (ArrayList<AllocationFAChangeVb>) creatFAChangesListData(request, allocationKeyChangesVb);
			
			allocationControlsVb.setAllocationFixedAmountList(arrayListFixedAmounts);
			allocationControlsVb.setAllocationFAChangesList(arrayListFAChanges);
			setPaginationValues(request, allocationControlsVb);
			exceptionCode = getAllocationFixedAmountsWb().modifyRecord(allocationControlsVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationFixedAmountsVb> arrayListFixedAmounts = new ArrayList<AllocationFixedAmountsVb>();
		ArrayList<AllocationFAChangeVb> arrayListFAChanges = new ArrayList<AllocationFAChangeVb>();
		try{
			modelAndView = new ModelAndView("AllocationFixedAmountMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);

			AllocationFAChangeVb allocationKeyChangesVb = new AllocationFAChangeVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			
			arrayListFixedAmounts = (ArrayList<AllocationFixedAmountsVb>) creatFixedAmountListData(request, allocationControlsVb);
			arrayListFAChanges = (ArrayList<AllocationFAChangeVb>) creatFAChangesListData(request, allocationKeyChangesVb);
			allocationControlsVb.setAllocationFixedAmountList(arrayListFixedAmounts);
			allocationControlsVb.setAllocationFAChangesList(arrayListFAChanges);
			setPaginationValues(request, allocationControlsVb);			
			exceptionCode = getAllocationFixedAmountsWb().deleteRecord(allocationControlsVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewFixedAmount(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationFixedAmountsVb allocationKeysVb = new AllocationFixedAmountsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationKeysVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationFixedAmountsWb().reviewRecordFA(allocationKeysVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewFixedAmountChange(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationFAChangeVb allocationProdcutsVb = new AllocationFAChangeVb();
			ServletRequestDataBinder binder = createBinder(request, allocationProdcutsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationFixedAmountsWb().reviewRecordFAChange(allocationProdcutsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	private void setPaginationValues(HttpServletRequest request, AllocationControlsVb allocationControlsVb){
		AllocationFixedAmountsVb keysPngVb =  allocationControlsVb.getAllocationFixedAmountList().get(0);
		AllocationFAChangeVb keyChangePngVb =  allocationControlsVb.getAllocationFAChangesList().get(0);
		
		if(request.getParameter("FixedAmtInternalStatus")!=null)
			keysPngVb.setInternalStatus(Integer.parseInt(request.getParameter("FixedAmtInternalStatus")));
		
		if(request.getParameter("FixedAmtCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("FixedAmtCurrentPage"))!=0)
				keysPngVb.setCurrentPage(Integer.parseInt(request.getParameter("FixedAmtCurrentPage")));
		
		if(request.getParameter("FixedAmtTotalRows") != null)
			keysPngVb.setTotalRows(Long.parseLong(request.getParameter("FixedAmtTotalRows")));

		if(request.getParameter("FixedAmtChngInternalStatus")!=null)
			keyChangePngVb.setInternalStatus(Integer.parseInt(request.getParameter("FixedAmtChngInternalStatus")));
		
		if(request.getParameter("FixedAmtChngCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("FixedAmtChngCurrentPage"))!=0)
				keyChangePngVb.setCurrentPage(Integer.parseInt(request.getParameter("FixedAmtChngCurrentPage")));
		
		if(request.getParameter("FixedAmtChngTotalRows") != null)
			keyChangePngVb.setTotalRows(Long.parseLong(request.getParameter("FixedAmtChngTotalRows")));
	}
	public List<AllocationFixedAmountsVb> creatFixedAmountListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationFixedAmountsVb> list = new ArrayList<AllocationFixedAmountsVb>();
		AllocationFixedAmountsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationFixedAmt"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationFixedAmountsVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstFixedAmtRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFixedAmtRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstFixedAmtRecordIndicator"+i)));

			if(request.getParameter("lstAllocationFixedAmtStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationFixedAmtStatus"+i)))
					vObject.setFixedAmountStatus(Integer.parseInt(request.getParameter("lstAllocationFixedAmtStatus"+i)));

			if(request.getParameter("txtFixedAmtSequence"+i) != null)
				vObject.setFaSequence(request.getParameter("txtFixedAmtSequence"+i));
			
			if(request.getParameter("txtFixedAmount"+i) != null)
				vObject.setFixedAmount(request.getParameter("txtFixedAmount"+i));			

			if(request.getParameter("txtFACurrency"+i) != null)
				vObject.setFaCurrency(request.getParameter("txtFACurrency"+i));			
			
			if(request.getParameter("lstReceiveSbu"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstReceiveSbu"+i)))
					vObject.setVisionSbu(request.getParameter("lstReceiveSbu"+i));

			if(request.getParameter("txtReceiveOuc"+i) != null)
				vObject.setReceiveOuc(request.getParameter("txtReceiveOuc"+i));

			if(request.getParameter("txtReceiveProduct"+i) != null)
				vObject.setReceiveProduct(request.getParameter("txtReceiveProduct"+i));
			
			if(request.getParameter("htxtFixedAmtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtFixedAmtDateCreated"+i));
			
			if(request.getParameter("chkFixedAmt"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkFixedAmt"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtFixedAmtNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtFixedAmtNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtFixedAmtMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtFixedAmtMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtFixedAmtVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtFixedAmtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationFAChangeVb> creatFAChangesListData(HttpServletRequest request, AllocationFAChangeVb vObjMain){
		List<AllocationFAChangeVb> list = new ArrayList<AllocationFAChangeVb>();
		AllocationFAChangeVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationFixedAmtChng"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationFAChangeVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			vObject.setStartMonth(vObjMain.getStartMonth());
			vObject.setDataSource(vObjMain.getDataSource());
			if(request.getParameter("lstFixedAmtChngRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFixedAmtChngRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstFixedAmtChngRecordIndicator"+i)));

			if(request.getParameter("lstAllocationFixedAmtChngStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationFixedAmtChngStatus"+i)))
					vObject.setFaChangeStatus(Integer.parseInt(request.getParameter("lstAllocationFixedAmtChngStatus"+i)));

			if(request.getParameter("txtFixedAmtChngSequence"+i) != null)
				vObject.setFaSequence(request.getParameter("txtFixedAmtChngSequence"+i));
			
			if(request.getParameter("txtChngApporationValue"+i) != null)
				vObject.setFixedAmount(request.getParameter("txtChngApporationValue"+i));			
			
			if(request.getParameter("lstChngReceiveSbu"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstChngReceiveSbu"+i)))
					vObject.setVisionSbu(request.getParameter("lstChngReceiveSbu"+i));

			if(request.getParameter("txtChngReceiveOuc"+i) != null)
				vObject.setReceiveOuc(request.getParameter("txtChngReceiveOuc"+i));

			if(request.getParameter("txtChngReceiveProduct"+i) != null)
				vObject.setReceiveProduct(request.getParameter("txtChngReceiveProduct"+i));
			
			if(request.getParameter("txtFAChngCurrency"+i) != null)
				vObject.setFaCurrency(request.getParameter("txtFAChngCurrency"+i));			

			if(request.getParameter("htxtFixedAmtChngDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtFixedAmtChngDateCreated"+i));
			
			if(request.getParameter("chkFixedAmtChng"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkFixedAmtChng"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtFixedAmtChngNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtFixedAmtChngNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtFixedAmtChngMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtFixedAmtChngMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtFixedAmtChngVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtFixedAmtChngVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public AllocationFixedAmountsWb getAllocationFixedAmountsWb() {
		return allocationFixedAmountsWb;
	}
	public void setAllocationFixedAmountsWb(
			AllocationFixedAmountsWb allocationFixedAmountsWb) {
		this.allocationFixedAmountsWb = allocationFixedAmountsWb;
	}}
