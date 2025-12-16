package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.ContractExtrasVb;
import com.vision.vb.ContractLegsVb;
import com.vision.vb.ContractLoansVb;
import com.vision.vb.ContractOdsVb;
import com.vision.vb.ContractTreasuryVb;
import com.vision.vb.ContractsDpdVb;
import com.vision.vb.FinAdjPostingsVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.ContractsVb;
import com.vision.vb.SurveyDefinitionVb;
import com.vision.wb.ContractsWb;
import com.vision.wb.MagnifierWb;
import com.vision.vb.ContractIssuesVb;
import com.vision.vb.ContractSchedulesVb;


public class ContractsController extends MultiActionController {
	private ContractsWb contractsWb; 
	public ContractsWb getContractsWb() {
		return contractsWb;
	}
	public void setContractsWb(ContractsWb contractsWb) {
		this.contractsWb = contractsWb;
	}
	
	MagnifierWb magnifierWb;
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}
	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Contracts");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			contractsVb.setCostOfFundsRate(contractsVb.getCostOfFundsRate().replaceAll(",", ""));
			ExceptionCode exceptionCode = getContractsWb().insertRecord(contractsVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Contracts");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			contractsVb.setCostOfFundsRate(contractsVb.getCostOfFundsRate().replaceAll(",", ""));
			ExceptionCode exceptionCode = getContractsWb().modifyRecord(contractsVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Contracts");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			contractsVb.setCostOfFundsRate(contractsVb.getCostOfFundsRate().replaceAll(",", ""));
			ExceptionCode exceptionCode = getContractsWb().deleteRecord(contractsVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Contracts");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			contractsVb.setCostOfFundsRate(contractsVb.getCostOfFundsRate().replaceAll(",", ""));
			ExceptionCode exceptionCode = getContractsWb().reject(contractsVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Contracts");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			contractsVb.setCostOfFundsRate(contractsVb.getCostOfFundsRate().replaceAll(",", ""));
			ExceptionCode exceptionCode = getContractsWb().approve(contractsVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ContractsPop1");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			List<ContractsVb> queryList = getContractsWb().getQueryPopupResults(contractsVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("Contracts");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getContractsWb().getQueryResults(contractsVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getContractsWb().reviewRecord(contractsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ContractsVb> list = null;
		try{
			modelAndView = new ModelAndView("ContractsPop1");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getContractsWb().bulkReject(genrateLiist(request), contractsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ContractsVb> list = null;
		try{
			modelAndView = new ModelAndView("ContractsPop1");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getContractsWb().bulkApprove(genrateLiist(request), contractsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<ContractsVb> genrateLiist(HttpServletRequest request){
		List<ContractsVb> list = new ArrayList<ContractsVb>();
		ContractsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ContractsVb();
			if(request.getParameter("txtContractSequenceNo"+i) != null)
				vObject.setContractSequenceNumber(request.getParameter("txtContractSequenceNo"+i));
			
				if(request.getParameter("txtCountry"+i) != null)
					vObject.setCountry(request.getParameter("txtCountry"+i));
				
				if(request.getParameter("txtLeBook"+i) != null)
					vObject.setLeBook(request.getParameter("txtLeBook"+i));
				
				if(request.getParameter("txtContractId"+i) != null)
					vObject.setContractId(request.getParameter("txtContractId"+i));
				
				if(request.getParameter("txtCustomerId"+i) != null)
					vObject.setCustomerId(request.getParameter("txtCustomerId"+i));
				
				if(request.getParameter("txtSourceId"+i) != null)
					vObject.setSourceId (Integer.parseInt(request.getParameter("txtSourceId"+i)));
			
				if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			
				if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("Contracts");
			ArrayList arrayList = getContractsWb().getPageLoadValues();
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("Contracts");
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ContractsVb contractsVb=new ContractsVb();
			ServletRequestDataBinder binder = createBinder(request, contractsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("Contracts");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
	public ModelAndView contractSchedules(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("ContractSchedulesPop1");
			ContractSchedulesVb contractSchedulesVb=new ContractSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, contractSchedulesVb);
			binder.bind(request);
			exceptionCode = getContractsWb().getQueryResultsForContractSchedules(contractSchedulesVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView contractsIssues(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ContractsIssuesPop1");
			ContractIssuesVb contractIssuesVb=new ContractIssuesVb();
			ServletRequestDataBinder binder = createBinder(request, contractIssuesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = new ExceptionCode();
			exceptionCode.setRequest(contractIssuesVb.getIssueId());
			List<ContractIssuesVb> contractIssueList = getContractsWb().getContractIssuePageLoadValues(contractIssuesVb);
			modelAndView.addObject("contractIssueResult", contractIssueList);
			modelAndView.addObject("exceptionIssueId", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView contractsExtras(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ContractsExtrasPop1");
			ContractExtrasVb contractExtrasVb=new ContractExtrasVb();
			ServletRequestDataBinder binder = createBinder(request, contractExtrasVb);
			binder.bind(request);
			ExceptionCode exceptionCode = new ExceptionCode();
			exceptionCode.setRequest(contractExtrasVb.getContractSequenceNumber());
			List<ContractExtrasVb> contractExtrasList = getContractsWb().getContractExtrasPageLoadValues(contractExtrasVb);
			modelAndView.addObject("contractExtrasResult", contractExtrasList);
			modelAndView.addObject("exceptionSequenceNumber", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView contractTreasury(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("ContractTreasury");
			ContractTreasuryVb contractTreasuryVb=new ContractTreasuryVb();
			ServletRequestDataBinder binder = createBinder(request, contractTreasuryVb);
			binder.bind(request);
			exceptionCode = getContractsWb().getQueryResultsForContractTreasury(contractTreasuryVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView contractLoans(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("ContractLoans");
			ContractLoansVb contractLoansVb=new ContractLoansVb();
			ServletRequestDataBinder binder = createBinder(request, contractLoansVb);
			binder.bind(request);
			exceptionCode = getContractsWb().getQueryResultsForContractLoans(contractLoansVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
	
	
	
	
	
	
	
	public ModelAndView contractsLegs(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ContractLegs");
			ContractLegsVb contractLegsVb=new ContractLegsVb();
			ServletRequestDataBinder binder = createBinder(request, contractLegsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = new ExceptionCode();
			exceptionCode.setRequest(contractLegsVb.getContractSequenceNumber());
			List<ContractIssuesVb> contractLegsList = getContractsWb().getContractLegsPageLoadValues(contractLegsVb);
			modelAndView.addObject("contractLegsResult", contractLegsList);
			modelAndView.addObject("exceptionSequenceNumber", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView contractOds(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("ContractOds");
			ContractOdsVb contractOdsVb=new ContractOdsVb();
			ServletRequestDataBinder binder = createBinder(request, contractOdsVb);
			binder.bind(request);
			exceptionCode = getContractsWb().getQueryResultsForContractOds(contractOdsVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView contractDpd(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("ContractDpd");
			ContractsDpdVb contractsDpdVb=new ContractsDpdVb();
			ServletRequestDataBinder binder = createBinder(request, contractsDpdVb);
			binder.bind(request);
			exceptionCode = getContractsWb().getQueryResultsForContractsDpd(contractsDpdVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
}
