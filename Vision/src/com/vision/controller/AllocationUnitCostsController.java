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
import com.vision.vb.AllocationUnitCostChangesVb;
import com.vision.vb.AllocationUnitCostsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AllocationUnitCostsWb;

public class AllocationUnitCostsController extends MultiActionController{
	private AllocationUnitCostsWb allocationUnitCostsWb;
	
	public ModelAndView allocationUnitCosts(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationUnitCostChangesVb> arrayListUcChanges = new ArrayList<AllocationUnitCostChangesVb>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationUnitCosts");
			AllocationUnitCostsVb allocationUnitCostsVb = new AllocationUnitCostsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationUnitCostsVb);
			binder.bind(request);
			
			if(request.getParameter("ucYear")!=null)
				allocationUnitCostsVb.setYear(request.getParameter("ucYear"));
			
			if(request.getParameter("ucAllocationSequence")!=null)
				allocationUnitCostsVb.setAllocationSequence(request.getParameter("ucAllocationSequence"));			
			
			arrayListUcChanges.add(new AllocationUnitCostChangesVb());
			allocationUnitCostsVb.setUnitCostChangesList(arrayListUcChanges);
			ExceptionCode exceptionCode = getAllocationUnitCostsWb().getQueryResults(allocationUnitCostsVb);
			session.setAttribute("AllUnitCostsTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView unitCostsChangPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationUnitCostChangesVb> arrayListUcChanges = new ArrayList<AllocationUnitCostChangesVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationUnitCosts");
			AllocationUnitCostsVb allocationUnitCostsVb = new AllocationUnitCostsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationUnitCostsVb);
			binder.bind(request);

			AllocationUnitCostChangesVb allocationKeyChangesVb = new AllocationUnitCostChangesVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			arrayListUcChanges.add(allocationKeyChangesVb);
			allocationUnitCostsVb.setUnitCostChangesList(arrayListUcChanges);
			
			if(request.getParameter("ucYear")!=null)
				allocationUnitCostsVb.setYear(request.getParameter("ucYear"));
			
			if(request.getParameter("ucAllocationSequence")!=null)
				allocationUnitCostsVb.setAllocationSequence(request.getParameter("ucAllocationSequence"));
			
			arrayListUcChanges = (ArrayList<AllocationUnitCostChangesVb>) creatUCChangesListData(request, allocationKeyChangesVb);
			allocationUnitCostsVb.setUnitCostChangesList(arrayListUcChanges);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationUnitCostsVb);
			if(session.getAttribute("AllUnitCostsTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllUnitCostsTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
			}
			exceptionCodeTemp.setRequest(arrayListUcChanges);
			setPaginationValues(request, allocationUnitCostsVb);
			ExceptionCode exceptionCode = getAllocationUnitCostsWb().getPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllUnitCostsTabsQueryResult", exceptionCode.getResponse());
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
		
		ArrayList<AllocationUnitCostChangesVb> arrayListUcChanges = new ArrayList<AllocationUnitCostChangesVb>();
		try{
			modelAndView = new ModelAndView("AllocationUnitCosts");
			AllocationUnitCostsVb allocationUnitCostsVb = new AllocationUnitCostsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationUnitCostsVb);
			binder.bind(request);
			
			AllocationUnitCostChangesVb allocationKeyChangesVb = new AllocationUnitCostChangesVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			
			arrayListUcChanges = (ArrayList<AllocationUnitCostChangesVb>) creatUCChangesListData(request, allocationKeyChangesVb);
			
			allocationUnitCostsVb.setUnitCostChangesList(arrayListUcChanges);
			setPaginationValues(request, allocationUnitCostsVb);
			
			if(!allocationUnitCostsVb.isNewRecord())
				exceptionCode = getAllocationUnitCostsWb().modifyRecord(allocationUnitCostsVb);
			else
				exceptionCode = getAllocationUnitCostsWb().insertRecord(allocationUnitCostsVb);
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
		
		ArrayList<AllocationUnitCostChangesVb> arrayListUcChanges = new ArrayList<AllocationUnitCostChangesVb>();
		try{
			modelAndView = new ModelAndView("AllocationUnitCosts");
			AllocationUnitCostsVb allocationUnitCostsVb = new AllocationUnitCostsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationUnitCostsVb);
			binder.bind(request);

			AllocationUnitCostChangesVb allocationKeyChangesVb = new AllocationUnitCostChangesVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			arrayListUcChanges = (ArrayList<AllocationUnitCostChangesVb>) creatUCChangesListData(request, allocationKeyChangesVb);
			allocationUnitCostsVb.setUnitCostChangesList(arrayListUcChanges);
			setPaginationValues(request, allocationUnitCostsVb);			
			exceptionCode = getAllocationUnitCostsWb().deleteRecord(allocationUnitCostsVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewUnitCostChange(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationUnitCostChangesVb allocationUnitCostChangesVb = new AllocationUnitCostChangesVb();
			ServletRequestDataBinder binder = createBinder(request, allocationUnitCostChangesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationUnitCostsWb().reviewRecordUcChange(allocationUnitCostChangesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	private void setPaginationValues(HttpServletRequest request, AllocationUnitCostsVb allocationUnitCostsVb){
		AllocationUnitCostChangesVb keyChangePngVb =  allocationUnitCostsVb.getUnitCostChangesList().get(0);
		
		if(request.getParameter("UcChngInternalStatus")!=null)
			keyChangePngVb.setInternalStatus(Integer.parseInt(request.getParameter("UcChngInternalStatus")));
		
		if(request.getParameter("UcChngCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("UcChngCurrentPage"))!=0)
				keyChangePngVb.setCurrentPage(Integer.parseInt(request.getParameter("UcChngCurrentPage")));
		
		if(request.getParameter("UcChngTotalRows") != null)
			keyChangePngVb.setTotalRows(Long.parseLong(request.getParameter("UcChngTotalRows")));
		
		if(request.getParameter("ucYear")!=null)
			allocationUnitCostsVb.setYear(request.getParameter("ucYear"));
		
		if(request.getParameter("ucAllocationSequence")!=null)
			allocationUnitCostsVb.setAllocationSequence(request.getParameter("ucAllocationSequence"));
	}

	public List<AllocationUnitCostChangesVb> creatUCChangesListData(HttpServletRequest request, AllocationUnitCostChangesVb vObjMain){
		List<AllocationUnitCostChangesVb> list = new ArrayList<AllocationUnitCostChangesVb>();
		AllocationUnitCostChangesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationUcChng"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationUnitCostChangesVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstUcChngRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstUcChngRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstUcChngRecordIndicator"+i)));

			if(request.getParameter("lstAllocationUcChngStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationUcChngStatus"+i)))
					vObject.setUcChangesStatus(Integer.parseInt(request.getParameter("lstAllocationUcChngStatus"+i)));
			
			if(request.getParameter("lstUcChngDataSource"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstUcChngDataSource"+i)))
					vObject.setDataSource(request.getParameter("lstUcChngDataSource"+i));

			if(request.getParameter("lstStartMonth"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstStartMonth"+i)))
					vObject.setStartMonth(request.getParameter("lstStartMonth"+i));
			
			if(request.getParameter("txtUcChngCharge"+i) != null)
				vObject.setUcCharge(request.getParameter("txtUcChngCharge"+i));			
			
			if(request.getParameter("txtUcChngCurrency"+i) != null)
				vObject.setUcChangeCurrency(request.getParameter("txtUcChngCurrency"+i).toUpperCase());			

			if(request.getParameter("htxtUcChngDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtUcChngDateCreated"+i));
			
			if(request.getParameter("chkUCChng"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkUCChng"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtUcChngNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtUcChngNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtUcChngMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtUcChngMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtUcChngVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtUcChngVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public AllocationUnitCostsWb getAllocationUnitCostsWb() {
		return allocationUnitCostsWb;
	}
	public void setAllocationUnitCostsWb(AllocationUnitCostsWb allocationUnitCostsWb) {
		this.allocationUnitCostsWb = allocationUnitCostsWb;
	}
}
