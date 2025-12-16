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
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ProductAttributesVb;
import com.vision.vb.ProfileData;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TabVb;
import com.vision.wb.AlphaNumTabWb;
import com.vision.wb.AlphaSubTabWb;
import com.vision.wb.NumSubTabWb;


public class NumAlphaTabController extends MultiActionController {
	private AlphaNumTabWb alphaNumTabWb;
	private AlphaSubTabWb alphaSubTabWb;
	private NumSubTabWb numSubTabWb;
	
	public NumSubTabWb getNumSubTabWb() {
		return numSubTabWb;
	}
	public void setNumSubTabWb(NumSubTabWb numSubTabWb) {
		this.numSubTabWb = numSubTabWb;
	}
	public AlphaSubTabWb getAlphaSubTabWb() {
		return alphaSubTabWb;
	}
	public void setAlphaSubTabWb(AlphaSubTabWb alphaSubTabWb) {
		this.alphaSubTabWb = alphaSubTabWb;
	}
	public AlphaNumTabWb getAlphaNumTabWb() {
		return alphaNumTabWb;
	}
	public void setAlphaNumTabWb(AlphaNumTabWb alphaNumTabWb) {
		this.alphaNumTabWb = alphaNumTabWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb = new TabVb();
			ArrayList arrayList = getAlphaNumTabWb().getPageLoadValues(tabVb);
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
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AlphaSubTabVb> listAlphaSubTab = new ArrayList<AlphaSubTabVb>();
		List<NumSubTabVb> listNumSubTab = new ArrayList<NumSubTabVb>();
		AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
		NumSubTabVb numSubTabVb = new NumSubTabVb();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("NumAlphaTabPop1");
			TabVb tabVb =new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			if(request.getParameter("PopupPageInternalStatus")!=null)
				tabVb.setInternalStatus(Integer.parseInt(request.getParameter("PopupPageInternalStatus")));
			if(request.getParameter("PopupPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("PopupPageCurrentPage"))!=0)
					tabVb.setCurrentPage(Integer.parseInt(request.getParameter("PopupPageCurrentPage")));
			}
			if(request.getParameter("PopupPageTotalRows") != null)
				tabVb.setTotalRows(Long.parseLong(request.getParameter("PopupPageTotalRows")));			
			
			ServletRequestDataBinder binder1 = createBinder(request, alphaSubTabVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, numSubTabVb);
			binder2.bind(request);
			if(request.getParameter("subRecordIndicator") != null){
				alphaSubTabVb.setRecordIndicator(Integer.parseInt(request.getParameter("subRecordIndicator")));
				numSubTabVb.setRecordIndicator(Integer.parseInt(request.getParameter("subRecordIndicator")));
			}
			listAlphaSubTab.add(alphaSubTabVb);
			listNumSubTab.add(numSubTabVb);
			tabVb.setAlphaSubTabs(listAlphaSubTab);
			tabVb.setNumSubTabs(listNumSubTab);
			List<TabVb> queryList = getAlphaNumTabWb().getQueryPopupResults(tabVb);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);			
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
		List<AlphaSubTabVb> listAlphaSubTab = new ArrayList<AlphaSubTabVb>();
		List<NumSubTabVb> listNumSubTab = new ArrayList<NumSubTabVb>();
		AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
		NumSubTabVb numSubTabVb = new NumSubTabVb();
		try{
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb=new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, alphaSubTabVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, numSubTabVb);
			binder2.bind(request);
			
			if(request.getParameter("MainPageInternalStatus")!=null)
				tabVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					tabVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				tabVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			tabVb.setMaxRecords(20);
			
			if(request.getParameter("subRecordIndicator") != null){
				alphaSubTabVb.setRecordIndicator(Integer.parseInt(request.getParameter("subRecordIndicator")));
				numSubTabVb.setRecordIndicator(Integer.parseInt(request.getParameter("subRecordIndicator")));
			}
			listAlphaSubTab.add(alphaSubTabVb);
			listNumSubTab.add(numSubTabVb);
			tabVb.setAlphaSubTabs(listAlphaSubTab);
			tabVb.setNumSubTabs(listNumSubTab);			
			
			ExceptionCode exceptionCode = getAlphaNumTabWb().getQueryResults(tabVb);
			request.getSession().setAttribute("AlphaSubTabObject", alphaSubTabVb);
			request.getSession().setAttribute("NumSubTabObject", numSubTabVb);
			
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
		try{
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb=new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			tabVb.setTabDescription("");
			tabVb.setTab(0);
			tabVb.setRecordIndicator(-1);
			modelAndView.addObject("ClearForm", tabVb);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb = new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			if("numTab".equalsIgnoreCase(tabVb.getRequestType())){
				tabVb.setNumSubTabs(getNumSubTabList(request, tabVb));
			}else{
				tabVb.setAlphaSubTabs(getAlphaSubTabList(request, tabVb));
			}
			ExceptionCode exceptionCode = getAlphaNumTabWb().modifyRecord(tabVb);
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
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb = new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			if("numTab".equalsIgnoreCase(tabVb.getRequestType())){
				tabVb.setNumSubTabs(getNumSubTabList(request, tabVb));
			}else{
				tabVb.setAlphaSubTabs(getAlphaSubTabList(request, tabVb));
			}
			ExceptionCode exceptionCode = getAlphaNumTabWb().deleteRecord(tabVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb = new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			if("numTab".equalsIgnoreCase(tabVb.getRequestType())){
				tabVb.setNumSubTabs(getNumSubTabList(request, tabVb));
			}else{
				tabVb.setAlphaSubTabs(getAlphaSubTabList(request, tabVb));
			}
			ExceptionCode exceptionCode = getAlphaNumTabWb().insertRecord(tabVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb = new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			if("numTab".equalsIgnoreCase(tabVb.getRequestType())){
				tabVb.setNumSubTabs(getNumSubTabList(request, tabVb));
			}else{
				tabVb.setAlphaSubTabs(getAlphaSubTabList(request, tabVb));
			}
			ExceptionCode exceptionCode = getAlphaNumTabWb().reject(tabVb);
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
			modelAndView = new ModelAndView("NumAlphaTab");
			TabVb tabVb = new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			if("numTab".equalsIgnoreCase(tabVb.getRequestType())){
				tabVb.setNumSubTabs(getNumSubTabList(request, tabVb));
			}else{
				tabVb.setAlphaSubTabs(getAlphaSubTabList(request, tabVb));
			}
			ExceptionCode exceptionCode = getAlphaNumTabWb().approve(tabVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView reviewSubTab(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<ReviewResultVb> reviewList = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			TabVb tabVb=new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			if("numTab".equalsIgnoreCase(tabVb.getRequestType())){
				NumSubTabVb numSubTabVb = new NumSubTabVb();
				numSubTabVb.setNumTab(tabVb.getTab());
				if(request.getParameter("subTab") != null)
					numSubTabVb.setNumSubTab(Integer.parseInt(request.getParameter("subTab")));
				reviewList = getNumSubTabWb().reviewRecord(numSubTabVb);
			}else{
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				alphaSubTabVb.setAlphaTab(tabVb.getTab());
				if(request.getParameter("subTab") != null)
					alphaSubTabVb.setAlphaSubTab(request.getParameter("subTab"));
				reviewList = getAlphaSubTabWb().reviewRecord(alphaSubTabVb);
			}
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			TabVb tabVb = new TabVb();
			ServletRequestDataBinder binder = createBinder(request, tabVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAlphaNumTabWb().reviewRecord(tabVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	
	public List<NumSubTabVb> getNumSubTabList(HttpServletRequest request, TabVb numTabVb){
		List<NumSubTabVb> list = new ArrayList<NumSubTabVb>();
		NumSubTabVb numSubTabVb;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			numSubTabVb = new NumSubTabVb();
			numSubTabVb.setNumTab(numTabVb.getTab());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					numSubTabVb.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstStatus"+i)))
					numSubTabVb.setNumSubTabStatus(Integer.parseInt(request.getParameter("lstStatus"+i)));

			if(request.getParameter("txtSubTab"+i) != null)
				numSubTabVb.setNumSubTab(Integer.parseInt(request.getParameter("txtSubTab"+i)));

			if(request.getParameter("txtSubDesc"+i) != null)
				numSubTabVb.setDescription(request.getParameter("txtSubDesc"+i));

			if(request.getParameter("htxtDateCreated"+i) != null)
				numSubTabVb.setDateCreation(request.getParameter("htxtDateCreated"+i));

			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					numSubTabVb.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					numSubTabVb.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));			
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					numSubTabVb.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("Y".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					numSubTabVb.setNewRecord(true);
			}
			list.add(numSubTabVb);
		}
		return list;
	}
	
	public List<AlphaSubTabVb> getAlphaSubTabList(HttpServletRequest request, TabVb numTabVb){
		List<AlphaSubTabVb> list = new ArrayList<AlphaSubTabVb>();
		AlphaSubTabVb alphaSubTabVb;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setAlphaTab(numTabVb.getTab());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					alphaSubTabVb.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstStatus"+i)))
					alphaSubTabVb.setAlphaSubTabStatus(Integer.parseInt(request.getParameter("lstStatus"+i)));

			if(request.getParameter("txtSubTab"+i) != null)
				alphaSubTabVb.setAlphaSubTab(request.getParameter("txtSubTab"+i));

			if(request.getParameter("txtSubDesc"+i) != null)
				alphaSubTabVb.setDescription(request.getParameter("txtSubDesc"+i));

			if(request.getParameter("htxtDateCreated"+i) != null)
				alphaSubTabVb.setDateCreation(request.getParameter("htxtDateCreated"+i));

			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					alphaSubTabVb.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					alphaSubTabVb.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					alphaSubTabVb.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("Y".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					alphaSubTabVb.setNewRecord(true);
			}
			list.add(alphaSubTabVb);
		}
		return list;
	}
	
}
