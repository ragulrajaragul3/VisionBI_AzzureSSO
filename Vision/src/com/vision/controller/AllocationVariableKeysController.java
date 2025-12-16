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
import com.vision.vb.AllocationVarKeyOucsVb;
import com.vision.vb.AllocationVarKeyProductVb;
import com.vision.vb.AllocationVarKeySbusVb;
import com.vision.vb.AllocationVariableKeysVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AllocationVarKeysWb;

public class AllocationVariableKeysController extends MultiActionController{
	private AllocationVarKeysWb allocationVarKeysWb;
	
	public AllocationVarKeysWb getAllocationVarKeysWb() {
		return allocationVarKeysWb;
	}
	public void setAllocationVarKeysWb(AllocationVarKeysWb allocationVarKeysWb) {
		this.allocationVarKeysWb = allocationVarKeysWb;
	}
	public ModelAndView allocationVariableKeys(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationVarKeyOucsVb> arrayListVarOucs = new ArrayList<AllocationVarKeyOucsVb>();
		ArrayList<AllocationVarKeyProductVb> arrayListVarProducts = new ArrayList<AllocationVarKeyProductVb>();
		ArrayList<AllocationVariableKeysVb> arrayListVarLines = new ArrayList<AllocationVariableKeysVb>();
		ArrayList<AllocationVarKeySbusVb> arrayListVarSbus = new ArrayList<AllocationVarKeySbusVb>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationVarKeys");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListVarOucs.add(new AllocationVarKeyOucsVb());
			arrayListVarProducts.add(new AllocationVarKeyProductVb());
			arrayListVarLines.add(new AllocationVariableKeysVb());
			arrayListVarSbus.add(new AllocationVarKeySbusVb());
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			ExceptionCode exceptionCode = getAllocationVarKeysWb().getQueryResults(allocationControlsVb);
			session.setAttribute("AllVarkeyTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView varOucPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationVarKeyOucsVb> arrayListVarOucs = new ArrayList<AllocationVarKeyOucsVb>();
		ArrayList<AllocationVarKeyProductVb> arrayListVarProducts = new ArrayList<AllocationVarKeyProductVb>();
		ArrayList<AllocationVariableKeysVb> arrayListVarLines = new ArrayList<AllocationVariableKeysVb>();
		ArrayList<AllocationVarKeySbusVb> arrayListVarSbus = new ArrayList<AllocationVarKeySbusVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationVarKeys");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListVarOucs.add(new AllocationVarKeyOucsVb());
			arrayListVarProducts.add(new AllocationVarKeyProductVb());
			arrayListVarLines.add(new AllocationVariableKeysVb());
			arrayListVarSbus.add(new AllocationVarKeySbusVb());
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			
			arrayListVarOucs = (ArrayList<AllocationVarKeyOucsVb>) creatOucListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllVarkeyTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllVarkeyTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationVarKeyLineList((List<AllocationVariableKeysVb>) sessionListData.get(1));
				allocationControlsVb.setAllocationVarKeyProdList((List<AllocationVarKeyProductVb>) sessionListData.get(2));
				allocationControlsVb.setAllocationVarKeySbuList((List<AllocationVarKeySbusVb>) sessionListData.get(3));
			}
			exceptionCodeTemp.setRequest(arrayListVarOucs);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationVarKeysWb().getOucPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllVarkeyTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView varSbuPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationVarKeyOucsVb> arrayListVarOucs = new ArrayList<AllocationVarKeyOucsVb>();
		ArrayList<AllocationVarKeyProductVb> arrayListVarProducts = new ArrayList<AllocationVarKeyProductVb>();
		ArrayList<AllocationVariableKeysVb> arrayListVarLines = new ArrayList<AllocationVariableKeysVb>();
		ArrayList<AllocationVarKeySbusVb> arrayListVarSbus = new ArrayList<AllocationVarKeySbusVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationVarKeys");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListVarOucs.add(new AllocationVarKeyOucsVb());
			arrayListVarProducts.add(new AllocationVarKeyProductVb());
			arrayListVarLines.add(new AllocationVariableKeysVb());
			arrayListVarSbus.add(new AllocationVarKeySbusVb());
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			
			arrayListVarSbus = (ArrayList<AllocationVarKeySbusVb>) creatSbuListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllVarkeyTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllVarkeyTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationVarKeyOucList((List<AllocationVarKeyOucsVb>) sessionListData.get(0));
				allocationControlsVb.setAllocationVarKeyLineList((List<AllocationVariableKeysVb>) sessionListData.get(1));
				allocationControlsVb.setAllocationVarKeyProdList((List<AllocationVarKeyProductVb>) sessionListData.get(2));
			}
			exceptionCodeTemp.setRequest(arrayListVarSbus);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationVarKeysWb().getSbuPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllVarkeyTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView varProductPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationVarKeyOucsVb> arrayListVarOucs = new ArrayList<AllocationVarKeyOucsVb>();
		ArrayList<AllocationVarKeyProductVb> arrayListVarProducts = new ArrayList<AllocationVarKeyProductVb>();
		ArrayList<AllocationVariableKeysVb> arrayListVarLines = new ArrayList<AllocationVariableKeysVb>();
		ArrayList<AllocationVarKeySbusVb> arrayListVarSbus = new ArrayList<AllocationVarKeySbusVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationVarKeys");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListVarOucs.add(new AllocationVarKeyOucsVb());
			arrayListVarProducts.add(new AllocationVarKeyProductVb());
			arrayListVarLines.add(new AllocationVariableKeysVb());
			arrayListVarSbus.add(new AllocationVarKeySbusVb());
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			
			arrayListVarProducts = (ArrayList<AllocationVarKeyProductVb>) creatProductListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllVarkeyTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllVarkeyTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationVarKeyOucList((List<AllocationVarKeyOucsVb>) sessionListData.get(0));
				allocationControlsVb.setAllocationVarKeyLineList((List<AllocationVariableKeysVb>) sessionListData.get(1));
				allocationControlsVb.setAllocationVarKeySbuList((List<AllocationVarKeySbusVb>) sessionListData.get(3));
			}
			exceptionCodeTemp.setRequest(arrayListVarProducts);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationVarKeysWb().getProductPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllVarkeyTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView varLinePgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationVarKeyOucsVb> arrayListVarOucs = new ArrayList<AllocationVarKeyOucsVb>();
		ArrayList<AllocationVarKeyProductVb> arrayListVarProducts = new ArrayList<AllocationVarKeyProductVb>();
		ArrayList<AllocationVariableKeysVb> arrayListVarLines = new ArrayList<AllocationVariableKeysVb>();
		ArrayList<AllocationVarKeySbusVb> arrayListVarSbus = new ArrayList<AllocationVarKeySbusVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationVarKeys");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListVarOucs.add(new AllocationVarKeyOucsVb());
			arrayListVarProducts.add(new AllocationVarKeyProductVb());
			arrayListVarLines.add(new AllocationVariableKeysVb());
			arrayListVarSbus.add(new AllocationVarKeySbusVb());
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			
			arrayListVarLines = (ArrayList<AllocationVariableKeysVb>) creatLineListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllVarkeyTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllVarkeyTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationVarKeyOucList((List<AllocationVarKeyOucsVb>) sessionListData.get(0));
				allocationControlsVb.setAllocationVarKeyProdList((List<AllocationVarKeyProductVb>) sessionListData.get(2));
				allocationControlsVb.setAllocationVarKeySbuList((List<AllocationVarKeySbusVb>) sessionListData.get(3));
			}
			exceptionCodeTemp.setRequest(arrayListVarLines);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationVarKeysWb().getLinePaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllVarkeyTabsQueryResult", exceptionCode.getResponse());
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
		ArrayList<AllocationVarKeyOucsVb> arrayListVarOucs = new ArrayList<AllocationVarKeyOucsVb>();
		ArrayList<AllocationVarKeyProductVb> arrayListVarProducts = new ArrayList<AllocationVarKeyProductVb>();
		ArrayList<AllocationVariableKeysVb> arrayListVarLines = new ArrayList<AllocationVariableKeysVb>();
		ArrayList<AllocationVarKeySbusVb> arrayListVarSbus = new ArrayList<AllocationVarKeySbusVb>();
		try{
			ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationVarKeysWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationVarKeys");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListVarOucs = (ArrayList<AllocationVarKeyOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListVarProducts = (ArrayList<AllocationVarKeyProductVb>) creatProductListData(request, allocationControlsVb);
			arrayListVarLines = (ArrayList<AllocationVariableKeysVb>) creatLineListData(request, allocationControlsVb);
			arrayListVarSbus = (ArrayList<AllocationVarKeySbusVb>) creatSbuListData(request, allocationControlsVb);
			
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			
			exceptionCode = getAllocationVarKeysWb().modifyRecord(allocationControlsVb);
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
		ArrayList<AllocationVarKeyOucsVb> arrayListVarOucs = new ArrayList<AllocationVarKeyOucsVb>();
		ArrayList<AllocationVarKeyProductVb> arrayListVarProducts = new ArrayList<AllocationVarKeyProductVb>();
		ArrayList<AllocationVariableKeysVb> arrayListVarLines = new ArrayList<AllocationVariableKeysVb>();
		ArrayList<AllocationVarKeySbusVb> arrayListVarSbus = new ArrayList<AllocationVarKeySbusVb>();
		try{
			//ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationVarKeysWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationVarKeys");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListVarOucs = (ArrayList<AllocationVarKeyOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListVarProducts = (ArrayList<AllocationVarKeyProductVb>) creatProductListData(request, allocationControlsVb);
			arrayListVarLines = (ArrayList<AllocationVariableKeysVb>) creatLineListData(request, allocationControlsVb);
			arrayListVarSbus = (ArrayList<AllocationVarKeySbusVb>) creatSbuListData(request, allocationControlsVb);
			
			allocationControlsVb.setAllocationVarKeyOucList(arrayListVarOucs);
			allocationControlsVb.setAllocationVarKeyProdList(arrayListVarProducts);
			allocationControlsVb.setAllocationVarKeyLineList(arrayListVarLines);
			allocationControlsVb.setAllocationVarKeySbuList(arrayListVarSbus);
			
			exceptionCode = getAllocationVarKeysWb().deleteRecord(allocationControlsVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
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
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationVarKeysWb().reviewRecord(allocationControlsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewOuc(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationVarKeyOucsVb allocationOucsVb = new AllocationVarKeyOucsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationOucsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationVarKeysWb().reviewRecordOuc(allocationOucsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewSbu(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationVarKeySbusVb allocationSbusVb = new AllocationVarKeySbusVb();
			ServletRequestDataBinder binder = createBinder(request, allocationSbusVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationVarKeysWb().reviewRecordSbu(allocationSbusVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewProduct(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationVarKeyProductVb allocationProdcutsVb = new AllocationVarKeyProductVb();
			ServletRequestDataBinder binder = createBinder(request, allocationProdcutsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationVarKeysWb().reviewRecordProd(allocationProdcutsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewLine(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationVariableKeysVb allocationLinesVb = new AllocationVariableKeysVb();
			ServletRequestDataBinder binder = createBinder(request, allocationLinesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationVarKeysWb().reviewRecordLine(allocationLinesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	private void setPaginationValues(HttpServletRequest request, AllocationControlsVb allocationControlsVb){
		AllocationVarKeyOucsVb oucPngVb =  allocationControlsVb.getAllocationVarKeyOucList().get(0);
		AllocationVariableKeysVb linesPngVb =  allocationControlsVb.getAllocationVarKeyLineList().get(0);
		AllocationVarKeyProductVb productPngVb =  allocationControlsVb.getAllocationVarKeyProdList().get(0);
		AllocationVarKeySbusVb sbuPngVb =  allocationControlsVb.getAllocationVarKeySbuList().get(0);
		
		if(request.getParameter("VarOucInternalStatus")!=null)
			oucPngVb.setInternalStatus(Integer.parseInt(request.getParameter("VarOucInternalStatus")));
		
		if(request.getParameter("VarOucCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("VarOucCurrentPage"))!=0)
				oucPngVb.setCurrentPage(Integer.parseInt(request.getParameter("VarOucCurrentPage")));
		
		if(request.getParameter("VarOucTotalRows") != null)
			oucPngVb.setTotalRows(Long.parseLong(request.getParameter("VarOucTotalRows")));
		
		if(request.getParameter("VarLineInternalStatus")!=null)
			linesPngVb.setInternalStatus(Integer.parseInt(request.getParameter("VarLineInternalStatus")));
		
		if(request.getParameter("VarLineCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("VarLineCurrentPage"))!=0)
				linesPngVb.setCurrentPage(Integer.parseInt(request.getParameter("VarLineCurrentPage")));
		
		if(request.getParameter("VarLineTotalRows") != null)
			linesPngVb.setTotalRows(Long.parseLong(request.getParameter("VarLineTotalRows")));

		if(request.getParameter("VarSbuInternalStatus")!=null)
			sbuPngVb.setInternalStatus(Integer.parseInt(request.getParameter("VarSbuInternalStatus")));
		
		if(request.getParameter("VarSbuCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("VarSbuCurrentPage"))!=0)
				sbuPngVb.setCurrentPage(Integer.parseInt(request.getParameter("VarSbuCurrentPage")));
		
		if(request.getParameter("VarSbuTotalRows") != null)
			sbuPngVb.setTotalRows(Long.parseLong(request.getParameter("VarSbuTotalRows")));

		if(request.getParameter("VarProductInternalStatus")!=null)
			productPngVb.setInternalStatus(Integer.parseInt(request.getParameter("VarProductInternalStatus")));
		
		if(request.getParameter("VarProductCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("VarProductCurrentPage"))!=0)
				productPngVb.setCurrentPage(Integer.parseInt(request.getParameter("VarProductCurrentPage")));
		
		if(request.getParameter("VarProductTotalRows") != null)
			productPngVb.setTotalRows(Long.parseLong(request.getParameter("VarProductTotalRows")));
		
	}
	public List<AllocationVarKeyOucsVb> creatOucListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationVarKeyOucsVb> list = new ArrayList<AllocationVarKeyOucsVb>();
		AllocationVarKeyOucsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationVarOucs"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationVarKeyOucsVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstVarOucRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarOucRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstVarOucRecordIndicator"+i)));

			if(request.getParameter("lstAllocationVarOucStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationVarOucStatus"+i)))
					vObject.setVkOucStatus(Integer.parseInt(request.getParameter("lstAllocationVarOucStatus"+i)));

			if(request.getParameter("txtVarOucSequence"+i) != null)
				vObject.setVkOucSequence(request.getParameter("txtVarOucSequence"+i));
			
			if(request.getParameter("lstVarOucAttributeLevel"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarOucAttributeLevel"+i)))
					vObject.setOucAttributeLevel(request.getParameter("lstVarOucAttributeLevel"+i));

			if(request.getParameter("txtVarStartOuc"+i) != null)
				vObject.setStartVkOuc(request.getParameter("txtVarStartOuc"+i));

			if(request.getParameter("txtVarEndOuc"+i) != null)
				vObject.setEndVkOuc(request.getParameter("txtVarEndOuc"+i));
			
			if(request.getParameter("htxtVarOucDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtVarOucDateCreated"+i));
			
			if(request.getParameter("chkVarOuc"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkVarOuc"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtVarOucNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtVarOucNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtVarOucMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtVarOucMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtVarOucVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtVarOucVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationVarKeyProductVb> creatProductListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationVarKeyProductVb> list = new ArrayList<AllocationVarKeyProductVb>();
		AllocationVarKeyProductVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationVarProducts"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationVarKeyProductVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstVarProductRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarProductRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstVarProductRecordIndicator"+i)));

			if(request.getParameter("lstVarAllocationProductStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarAllocationProductStatus"+i)))
					vObject.setVkProductStatus(Integer.parseInt(request.getParameter("lstVarAllocationProductStatus"+i)));

			if(request.getParameter("txtVarProductSequence"+i) != null)
				vObject.setVkProductSequence(request.getParameter("txtVarProductSequence"+i));
			
			if(request.getParameter("lstVarProductAttributeLevel"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarProductAttributeLevel"+i)))
					vObject.setProductAttributeLevel(request.getParameter("lstVarProductAttributeLevel"+i));

			if(request.getParameter("txtVarStartProduct"+i) != null)
				vObject.setStartVkProduct(request.getParameter("txtVarStartProduct"+i));

			if(request.getParameter("txtVarEndProduct"+i) != null)
				vObject.setEndVkProduct(request.getParameter("txtVarEndProduct"+i));
			
			if(request.getParameter("htxtVarProductDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtVarProductDateCreated"+i));
			
			if(request.getParameter("chkVarProduct"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkVarProduct"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtVarProductNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtVarProductNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtVarProductMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtVarProductMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtVarProductVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtVarProductVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationVarKeySbusVb> creatSbuListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationVarKeySbusVb> list = new ArrayList<AllocationVarKeySbusVb>();
		AllocationVarKeySbusVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationVarSbus"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationVarKeySbusVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstVarSbuRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarSbuRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstVarSbuRecordIndicator"+i)));

			if(request.getParameter("lstAllocationVarSbuStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationVarSbuStatus"+i)))
					vObject.setVkSbuStatus(Integer.parseInt(request.getParameter("lstAllocationVarSbuStatus"+i)));

			if(request.getParameter("txtVarSbuSequence"+i) != null)
				vObject.setVkSbuSequence(request.getParameter("txtVarSbuSequence"+i));
			
			if(request.getParameter("lstVarVisionSbu"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarVisionSbu"+i)))
					vObject.setVisionSbu(request.getParameter("lstVarVisionSbu"+i));

			if(request.getParameter("htxtVarSbuDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtVarSbuDateCreated"+i));
			
			if(request.getParameter("chkVarSbu"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkVarSbu"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtVarSbuNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtVarSbuNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtVarSbuMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtVarSbuMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtVarSbuVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtVarSbuVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationVariableKeysVb> creatLineListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationVariableKeysVb> list = new ArrayList<AllocationVariableKeysVb>();
		AllocationVariableKeysVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationVarLines"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationVariableKeysVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstVarLineRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarLineRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstVarLineRecordIndicator"+i)));

			if(request.getParameter("lstAllocationVarLineStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationVarLineStatus"+i)))
					vObject.setAllocVkStatus(Integer.parseInt(request.getParameter("lstAllocationVarLineStatus"+i)));

			if(request.getParameter("txtVarLineSequence"+i) != null)
				vObject.setVkSequence(request.getParameter("txtVarLineSequence"+i));
			
			if(request.getParameter("lstVarMrlAttributeLevel"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarMrlAttributeLevel"+i)))
					vObject.setMrlAttributeLevel(request.getParameter("lstVarMrlAttributeLevel"+i));

			if(request.getParameter("txtVarMrlAttribute"+i) != null)
				vObject.setMrlAttribute(request.getParameter("txtVarMrlAttribute"+i));

			if(request.getParameter("lstVarOperand"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarOperand"+i)))
					vObject.setVkOperand(request.getParameter("lstVarOperand"+i));
			
			if(request.getParameter("lstVarBalType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVarBalType"+i)))
					vObject.setVkBalType(Integer.parseInt(request.getParameter("lstVarBalType"+i)));			

			if(request.getParameter("htxtVarLineDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtVarLineDateCreated"+i));
			
			if(request.getParameter("chkVarLine"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkVarLine"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtVarLineNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtVarLineNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtVarLineMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtVarLineMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtVarLineVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtVarLineVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
}