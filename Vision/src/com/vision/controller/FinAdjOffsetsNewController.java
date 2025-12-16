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
import com.vision.vb.FinAdjOffsetsVb;
import com.vision.vb.FinAdjOffsetsNewVb;
import com.vision.vb.FrlMemoMappingsNewVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FinAdjOffsetsWb;
import com.vision.wb.FinAdjOffsetsNewWb;
import com.vision.wb.MrlAttributeLevelsWb;
import com.vision.wb.FrlAttributeLevelsWb;

public class FinAdjOffsetsNewController extends MultiActionController {
	private FinAdjOffsetsNewWb finAdjRemapsWb ; 
	List<FrlMemoMappingsNewVb> finAdjFilterRemapsList = new ArrayList<FrlMemoMappingsNewVb>();
	
	public FinAdjOffsetsNewWb getFinAdjOffsetsNewWb() {
		return finAdjRemapsWb;
	}
	public void setFinAdjOffsetsNewWb(FinAdjOffsetsNewWb finAdjRemapsWb) {
		this.finAdjRemapsWb = finAdjRemapsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getFinancialDly())){
				finAdjOffsetsNewVb.setFinancialDly("N");
			}else{
				finAdjOffsetsNewVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getElemintationAdj())){
				finAdjOffsetsNewVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsNewVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getMinorityInterestFlag())){
				finAdjOffsetsNewVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsNewVb.setMinorityInterestFlag("Y");
			}
			if(Integer.parseInt(request.getParameter("finFrmFilterStatus"))!= -1 )
				finAdjOffsetsNewVb.setFinFrmFilterStatus(Integer.parseInt(request.getParameter("finFrmFilterStatus")));
			/*if(request.getParameter("hintRecordIndicator")!=null)
				finAdjOffsetsNewVb.setRecordIndicator(Integer.parseInt(request.getParameter("hintRecordIndicator")));*/
			finAdjFilterRemapsList = genrateLiist(request, finAdjOffsetsNewVb);
			finAdjOffsetsNewVb.setFrlMemoMappingsNewList(finAdjFilterRemapsList);
			ExceptionCode exceptionCode = getFinAdjOffsetsNewWb().insertRecord(finAdjOffsetsNewVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		
		try{
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			HttpSession session = request.getSession();
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getFinancialDly())){
				finAdjOffsetsNewVb.setFinancialDly("N");
			}else{
				finAdjOffsetsNewVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getElemintationAdj())){
				finAdjOffsetsNewVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsNewVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getMinorityInterestFlag())){
				finAdjOffsetsNewVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsNewVb.setMinorityInterestFlag("Y");
			}
			finAdjFilterRemapsList = genrateLiist(request, finAdjOffsetsNewVb);
			finAdjOffsetsNewVb.setFrlMemoMappingsNewList(finAdjFilterRemapsList);
			ExceptionCode exceptionCode = getFinAdjOffsetsNewWb().modifyRecord(finAdjOffsetsNewVb);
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
		
		try{
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getFinancialDly())){
				finAdjOffsetsNewVb.setFinancialDly("N");
			}else{
				finAdjOffsetsNewVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getElemintationAdj())){
				finAdjOffsetsNewVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsNewVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getMinorityInterestFlag())){
				finAdjOffsetsNewVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsNewVb.setMinorityInterestFlag("Y");
			}
			finAdjFilterRemapsList = genrateLiist(request, finAdjOffsetsNewVb);
			finAdjOffsetsNewVb.setFrlMemoMappingsNewList(finAdjFilterRemapsList);
			ExceptionCode exceptionCode = getFinAdjOffsetsNewWb().deleteRecord(finAdjOffsetsNewVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView validate(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb = new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getFinancialDly())){
				finAdjOffsetsNewVb.setFinancialDly("N");
			}else{
				finAdjOffsetsNewVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getElemintationAdj())){
				finAdjOffsetsNewVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsNewVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsNewVb.getMinorityInterestFlag())){
				finAdjOffsetsNewVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsNewVb.setMinorityInterestFlag("Y");
			}
			finAdjFilterRemapsList = genrateLiist(request, finAdjOffsetsNewVb);
			finAdjOffsetsNewVb.setFrlMemoMappingsNewList(finAdjFilterRemapsList);
			ExceptionCode exceptionCode = getFinAdjOffsetsNewWb().validate(finAdjOffsetsNewVb);
			exceptionCode.setActionType("Validate");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsetsNewPop1");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			List<FinAdjOffsetsNewVb> queryList = getFinAdjOffsetsNewWb().getQueryPopupResults(finAdjOffsetsNewVb);
			arrListLocal.add(getFinAdjOffsetsNewWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(32));
			arrListLocal.add(queryList);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				finAdjOffsetsNewVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					finAdjOffsetsNewVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				finAdjOffsetsNewVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));	
			ExceptionCode exceptionCode = getFinAdjOffsetsNewWb().getQueryResults(finAdjOffsetsNewVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			session.setAttribute("QueryResultSelection", exceptionCode);
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFinAdjOffsetsNewWb().reviewRecord(finAdjOffsetsNewVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFinAdjOffsetsNewWb().reviewRecordChild(frlMemoMappingsNewVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			ArrayList arrayList = getFinAdjOffsetsNewWb().getPageLoadValues();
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
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView error(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsetsNewValidationErrors");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			List<FinAdjOffsetsNewVb> queryList = getFinAdjOffsetsNewWb().getErrorPageLoadValues(finAdjOffsetsNewVb);
			int length = queryList.size();
			modelAndView.addObject("errorList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			FinAdjOffsetsNewVb finAdjOffsetsNewVb=new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}		
	}
	
	public List<FrlMemoMappingsNewVb> genrateLiist(HttpServletRequest request, FinAdjOffsetsNewVb vObjMain){
		List<FrlMemoMappingsNewVb> list = new ArrayList<FrlMemoMappingsNewVb>();
		FrlMemoMappingsNewVb vObject;
		if(request.getParameter("htxtoffset")!=null){
			int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
			for(int i = 0; i<recordCount; i++){
				vObject = new FrlMemoMappingsNewVb();
				vObject.setCountry(vObjMain.getCountry());
				vObject.setLeBook(vObjMain.getLeBook());
				vObject.setAdjReference(vObjMain.getAdjReference());
				vObject.setOffsetType(vObjMain.getOffsetType());
				
				if(request.getParameter("lstRecordIndicator"+i) != null)
					if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
						vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
				if(request.getParameter("lstFrlMemoMapStatus"+i) != null)
					if(!"-1".equalsIgnoreCase(request.getParameter("lstFrlMemoMapStatus"+i)))
						vObject.setFinFrmFilterStatus(Integer.parseInt(request.getParameter("lstFrlMemoMapStatus"+i)));
				if(request.getParameter("lstConditionOperation"+i) != null)
					if(!"-1".equalsIgnoreCase(request.getParameter("lstConditionOperation"+i)))
						vObject.setConditionOperation(request.getParameter("lstConditionOperation"+i));
				if(request.getParameter("txtFilterSequence"+i) != null)
						vObject.setFilterSequence(request.getParameter("txtFilterSequence"+i));
				if(request.getParameter("lstFilterTable"+i) != null)
					if(!"-1".equalsIgnoreCase(request.getParameter("lstFilterTable"+i)))
						vObject.setFilterTable(request.getParameter("lstFilterTable"+i));
				if(request.getParameter("txtFilterColumn"+i) != null)
					vObject.setFilterColumn(request.getParameter("txtFilterColumn"+i));
				if(request.getParameter("txtConditionValue1"+i) != null)
					vObject.setConditionValue1(request.getParameter("txtConditionValue1"+i));
				if(request.getParameter("txtDailyOracleHint") != null)
					vObject.setDailyOracleHint(request.getParameter("txtDailyOracleHint"));
				if(request.getParameter("txtConditionValue2"+i) != null)
					vObject.setConditionValue2(request.getParameter("txtConditionValue2"+i));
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
		}
		return list;
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb = new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			finAdjFilterRemapsList = genrateLiist(request, finAdjOffsetsNewVb);
			finAdjOffsetsNewVb.setFrlMemoMappingsNewList(finAdjFilterRemapsList);
			ExceptionCode exceptionCode = getFinAdjOffsetsNewWb().reject(finAdjOffsetsNewVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FinAdjOffsetsNew");
			FinAdjOffsetsNewVb finAdjOffsetsNewVb = new FinAdjOffsetsNewVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsNewVb);
			binder.bind(request);
			finAdjFilterRemapsList = genrateLiist(request, finAdjOffsetsNewVb);
			finAdjOffsetsNewVb.setFrlMemoMappingsNewList(finAdjFilterRemapsList);
			ExceptionCode exceptionCode = getFinAdjOffsetsNewWb().approve(finAdjOffsetsNewVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	
}
