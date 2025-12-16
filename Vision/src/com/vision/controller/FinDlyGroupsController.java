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
import com.vision.vb.FinDlyGroupsVb;
import com.vision.vb.FinDlyGroupSelectionVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FinDlyGroupsWb;
import com.vision.wb.FinDlyGroupsWb;

public class FinDlyGroupsController extends MultiActionController{
	private FinDlyGroupsWb finDlyGroupsWb;
	
	List<FinDlyGroupSelectionVb> finDlyGroupsList = new ArrayList<FinDlyGroupSelectionVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FinDlyGroups");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			finDlyGroupsList = genrateLiist(request, finDlyGroupsVb);
			finDlyGroupsVb.setFinDlyGrpSelection(finDlyGroupsList);
			exceptionCode = getFinDlyGroupsWb().insertRecord(finDlyGroupsVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FinDlyGroups");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			finDlyGroupsList = genrateLiist(request, finDlyGroupsVb);
			finDlyGroupsVb.setFinDlyGrpSelection(finDlyGroupsList);
			exceptionCode = getFinDlyGroupsWb().modifyRecord(finDlyGroupsVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FinDlyGroups");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			finDlyGroupsList = genrateLiist(request, finDlyGroupsVb);
			finDlyGroupsVb.setFinDlyGrpSelection(finDlyGroupsList);
			exceptionCode = getFinDlyGroupsWb().deleteRecord(finDlyGroupsVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("FinDlyGroups");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			finDlyGroupsList = genrateLiist(request, finDlyGroupsVb);
			finDlyGroupsVb.setFinDlyGrpSelection(finDlyGroupsList);
			ExceptionCode exceptionCode = getFinDlyGroupsWb().reject(finDlyGroupsVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FinDlyGroups");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			finDlyGroupsList = genrateLiist(request, finDlyGroupsVb);
			finDlyGroupsVb.setFinDlyGrpSelection(finDlyGroupsList);
			ExceptionCode exceptionCode = getFinDlyGroupsWb().approve(finDlyGroupsVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyGroupsPop1");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			List<FinDlyGroupsVb> queryList = getFinDlyGroupsWb().getQueryPopupResults(finDlyGroupsVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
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
			modelAndView = new ModelAndView("FinDlyGroups");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				finDlyGroupsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					finDlyGroupsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				finDlyGroupsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getFinDlyGroupsWb().getQueryResults(finDlyGroupsVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyGroups");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FinDlyGroupsVb finDlyGroupsVb=new FinDlyGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyGroupsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFinDlyGroupsWb().reviewRecord(finDlyGroupsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FinDlyGroupSelectionVb offsetVb=new FinDlyGroupSelectionVb();
			ServletRequestDataBinder binder = createBinder(request, offsetVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFinDlyGroupsWb().reviewRecordChild(offsetVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyGroups");
			ArrayList arrayList = getFinDlyGroupsWb().getPageLoadValues();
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
	public List<FinDlyGroupSelectionVb> genrateLiist(HttpServletRequest request, FinDlyGroupsVb vObjMain){
		List<FinDlyGroupSelectionVb> list = new ArrayList<FinDlyGroupSelectionVb>();
		FinDlyGroupSelectionVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FinDlyGroupSelectionVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setGroupReference(vObjMain.getGroupReference());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstFinDlyGroupSelectionStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFinDlyGroupSelectionStatus"+i)))
					vObject.setFinDlyGroupSelectionStatus(Integer.parseInt(request.getParameter("lstFinDlyGroupSelectionStatus"+i)));

			if(ValidationUtil.isValid(request.getParameter("txtSelectionSequence"+i)))
				vObject.setSelectionSequence(Integer.parseInt(request.getParameter("txtSelectionSequence"+i)));
			
			if(request.getParameter("txtContractId"+i) != null)
				vObject.setContractId(request.getParameter("txtContractId"+i));

			if(request.getParameter("txtCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtCustomerId"+i));

			if(request.getParameter("txtBsGl"+i) != null)
				vObject.setBsGl(request.getParameter("txtBsGl"+i));

			if(request.getParameter("txtGlEnrichId"+i) != null)
				vObject.setGlEnrichId(request.getParameter("txtGlEnrichId"+i));

			if(request.getParameter("txtVisionOuc"+i) != null)
				vObject.setVisionOuc(request.getParameter("txtVisionOuc"+i));

			if(request.getParameter("txtCurrency"+i) != null)
				vObject.setCurrency(request.getParameter("txtCurrency"+i));
			
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public FinDlyGroupsWb getFinDlyGroupsWb() {
		return finDlyGroupsWb;
	}
	public void setFinDlyGroupsWb(FinDlyGroupsWb finDlyGroupsWb) {
		this.finDlyGroupsWb = finDlyGroupsWb;
	}

}
