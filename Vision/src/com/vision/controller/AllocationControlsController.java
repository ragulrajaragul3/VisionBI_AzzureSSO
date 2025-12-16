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
import com.vision.vb.AllocationDataSetsVb;
import com.vision.vb.AllocationKeyIdsVb;
import com.vision.vb.AllocationLinesVb;
import com.vision.vb.AllocationOucsVb;
import com.vision.vb.AllocationProdcutsVb;
import com.vision.vb.AllocationSbusVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.FrlAttributesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AllocationControlsWb;
import com.vision.wb.AllocationFixedAmountsWb;
import com.vision.wb.AllocationKeyIdsWb;
import com.vision.wb.AllocationKeysWb;
import com.vision.wb.AllocationUnitCostsWb;
import com.vision.wb.AllocationVarKeysWb;

public class AllocationControlsController extends MultiActionController{
	private AllocationControlsWb allocationControlsWb;
	private AllocationKeyIdsWb allocationKeyIdsWb;
	private AllocationVarKeysWb allocationVarKeysWb;
	private AllocationFixedAmountsWb allocationFixedAmountsWb;
	private AllocationKeysWb allocationKeysWb;
	private AllocationUnitCostsWb allocationUnitCostsWb;
	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControls");
			ArrayList arrayList = getAllocationControlsWb().getPageLoadValues();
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
			logger.error("Exception in redirect method.", e);
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			getAllocationControlsWb().clearSessionValues();
			getAllocationFixedAmountsWb().clearFaSessionValues();
			getAllocationKeysWb().clearKeySessionValues();
			getAllocationUnitCostsWb().clearUcChangeSessionValues();
			getAllocationVarKeysWb().clearVarKeySessionValues();
			session.removeAttribute("AllTabsQueryResult");
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in clear method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControlsPop1");
			AllocationControlsVb allocationControlsVb=new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			List<AllocationControlsVb> queryList = getAllocationControlsWb().getQueryPopupResults(allocationControlsVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in queryPopup method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs.add(new AllocationOucsVb());
			arrayListProducts.add(new AllocationProdcutsVb());
			arrayListLines.add(new AllocationLinesVb());
			arrayListSbus.add(new AllocationSbusVb());
			arrayListDataSets.add(new AllocationDataSetsVb());
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			allocationControlsVb.setAllocationDatSetList(arrayListDataSets);
			ExceptionCode exceptionCode = getAllocationControlsWb().getQueryResults(allocationControlsVb);
			session.setAttribute("AllTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView oucPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs.add(new AllocationOucsVb());
			arrayListProducts.add(new AllocationProdcutsVb());
			arrayListLines.add(new AllocationLinesVb());
			arrayListSbus.add(new AllocationSbusVb());
			arrayListDataSets.add(new AllocationDataSetsVb());
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			
			arrayListOucs = (ArrayList<AllocationOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationDatSetList(arrayListDataSets);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationLineList((List<AllocationLinesVb>) sessionListData.get(1));
				allocationControlsVb.setAllocationProdList((List<AllocationProdcutsVb>) sessionListData.get(2));
				allocationControlsVb.setAllocationSbuList((List<AllocationSbusVb>) sessionListData.get(3));
			}
			exceptionCodeTemp.setRequest(arrayListOucs);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationControlsWb().getOucPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView sbuPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs.add(new AllocationOucsVb());
			arrayListProducts.add(new AllocationProdcutsVb());
			arrayListLines.add(new AllocationLinesVb());
			arrayListSbus.add(new AllocationSbusVb());
			arrayListDataSets.add(new AllocationDataSetsVb());
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			
			arrayListSbus = (ArrayList<AllocationSbusVb>) creatSbuListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			allocationControlsVb.setAllocationDatSetList(arrayListDataSets);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationOucList((List<AllocationOucsVb>) sessionListData.get(0));
				allocationControlsVb.setAllocationLineList((List<AllocationLinesVb>) sessionListData.get(1));
				allocationControlsVb.setAllocationProdList((List<AllocationProdcutsVb>) sessionListData.get(2));
			}
			exceptionCodeTemp.setRequest(arrayListSbus);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationControlsWb().getSbuPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView productPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs.add(new AllocationOucsVb());
			arrayListProducts.add(new AllocationProdcutsVb());
			arrayListLines.add(new AllocationLinesVb());
			arrayListSbus.add(new AllocationSbusVb());
			arrayListDataSets.add(new AllocationDataSetsVb());
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			
			arrayListProducts = (ArrayList<AllocationProdcutsVb>) creatProductListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationDatSetList(arrayListDataSets);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationOucList((List<AllocationOucsVb>) sessionListData.get(0));
				allocationControlsVb.setAllocationLineList((List<AllocationLinesVb>) sessionListData.get(1));
				allocationControlsVb.setAllocationSbuList((List<AllocationSbusVb>) sessionListData.get(3));
			}
			exceptionCodeTemp.setRequest(arrayListProducts);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationControlsWb().getProductPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView linePgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs.add(new AllocationOucsVb());
			arrayListProducts.add(new AllocationProdcutsVb());
			arrayListLines.add(new AllocationLinesVb());
			arrayListSbus.add(new AllocationSbusVb());
			arrayListDataSets.add(new AllocationDataSetsVb());
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			
			arrayListLines = (ArrayList<AllocationLinesVb>) creatLineListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationDatSetList(arrayListDataSets);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationOucList((List<AllocationOucsVb>) sessionListData.get(0));
				allocationControlsVb.setAllocationProdList((List<AllocationProdcutsVb>) sessionListData.get(2));
				allocationControlsVb.setAllocationSbuList((List<AllocationSbusVb>) sessionListData.get(3));
			}
			exceptionCodeTemp.setRequest(arrayListLines);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationControlsWb().getLinePaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllTabsQueryResult", exceptionCode.getResponse());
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
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		try{
			ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs = (ArrayList<AllocationOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListProducts = (ArrayList<AllocationProdcutsVb>) creatProductListData(request, allocationControlsVb);
			arrayListLines = (ArrayList<AllocationLinesVb>) creatLineListData(request, allocationControlsVb);
			arrayListSbus = (ArrayList<AllocationSbusVb>) creatSbuListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			fnValidateDataSets(allocationControlsVb, alphaSubTabList, arrayListDataSets);
			
			exceptionCode = getAllocationControlsWb().insertRecord(allocationControlsVb);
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
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		try{
			ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs = (ArrayList<AllocationOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListProducts = (ArrayList<AllocationProdcutsVb>) creatProductListData(request, allocationControlsVb);
			arrayListLines = (ArrayList<AllocationLinesVb>) creatLineListData(request, allocationControlsVb);
			arrayListSbus = (ArrayList<AllocationSbusVb>) creatSbuListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			fnValidateDataSets(allocationControlsVb, alphaSubTabList, arrayListDataSets);
			
			exceptionCode = getAllocationControlsWb().modifyRecord(allocationControlsVb);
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
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		try{
			//ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs = (ArrayList<AllocationOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListProducts = (ArrayList<AllocationProdcutsVb>) creatProductListData(request, allocationControlsVb);
			arrayListLines = (ArrayList<AllocationLinesVb>) creatLineListData(request, allocationControlsVb);
			arrayListSbus = (ArrayList<AllocationSbusVb>) creatSbuListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			//fnValidateDataSets(allocationControlsVb, alphaSubTabList, arrayListDataSets);
			
			exceptionCode = getAllocationControlsWb().deleteRecord(allocationControlsVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		try{
			//ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs = (ArrayList<AllocationOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListProducts = (ArrayList<AllocationProdcutsVb>) creatProductListData(request, allocationControlsVb);
			arrayListLines = (ArrayList<AllocationLinesVb>) creatLineListData(request, allocationControlsVb);
			arrayListSbus = (ArrayList<AllocationSbusVb>) creatSbuListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			//fnValidateDataSets(allocationControlsVb, alphaSubTabList, arrayListDataSets);
			
			exceptionCode = getAllocationControlsWb().reject(allocationControlsVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationOucsVb> arrayListOucs = new ArrayList<AllocationOucsVb>();
		ArrayList<AllocationProdcutsVb> arrayListProducts = new ArrayList<AllocationProdcutsVb>();
		ArrayList<AllocationLinesVb> arrayListLines = new ArrayList<AllocationLinesVb>();
		ArrayList<AllocationSbusVb> arrayListSbus = new ArrayList<AllocationSbusVb>();
		ArrayList<AllocationDataSetsVb> arrayListDataSets = new ArrayList<AllocationDataSetsVb>();
		try{
			//ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationControls");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListOucs = (ArrayList<AllocationOucsVb>) creatOucListData(request, allocationControlsVb);
			arrayListProducts = (ArrayList<AllocationProdcutsVb>) creatProductListData(request, allocationControlsVb);
			arrayListLines = (ArrayList<AllocationLinesVb>) creatLineListData(request, allocationControlsVb);
			arrayListSbus = (ArrayList<AllocationSbusVb>) creatSbuListData(request, allocationControlsVb);
			arrayListDataSets = (ArrayList<AllocationDataSetsVb>) creatDataSetsListData(request, allocationControlsVb);
			
			allocationControlsVb.setAllocationOucList(arrayListOucs);
			allocationControlsVb.setAllocationProdList(arrayListProducts);
			allocationControlsVb.setAllocationLineList(arrayListLines);
			allocationControlsVb.setAllocationSbuList(arrayListSbus);
			//fnValidateDataSets(allocationControlsVb, alphaSubTabList, arrayListDataSets);
			
			exceptionCode = getAllocationControlsWb().approve(allocationControlsVb);
			exceptionCode.setActionType("Reject");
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
			List<ReviewResultVb> reviewList = getAllocationControlsWb().reviewRecord(allocationControlsVb);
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
			AllocationOucsVb allocationOucsVb = new AllocationOucsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationOucsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationControlsWb().reviewRecordOuc(allocationOucsVb);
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
			AllocationSbusVb allocationSbusVb = new AllocationSbusVb();
			ServletRequestDataBinder binder = createBinder(request, allocationSbusVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationControlsWb().reviewRecordSbu(allocationSbusVb);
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
			AllocationProdcutsVb allocationProdcutsVb = new AllocationProdcutsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationProdcutsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationControlsWb().reviewRecordProd(allocationProdcutsVb);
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
			AllocationLinesVb allocationLinesVb = new AllocationLinesVb();
			ServletRequestDataBinder binder = createBinder(request, allocationLinesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationControlsWb().reviewRecordLine(allocationLinesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	private void setPaginationValues(HttpServletRequest request, AllocationControlsVb allocationControlsVb){
		AllocationOucsVb oucPngVb =  allocationControlsVb.getAllocationOucList().get(0);
		AllocationLinesVb linesPngVb =  allocationControlsVb.getAllocationLineList().get(0);
		AllocationProdcutsVb productPngVb =  allocationControlsVb.getAllocationProdList().get(0);
		AllocationSbusVb sbuPngVb =  allocationControlsVb.getAllocationSbuList().get(0);
		
		if(request.getParameter("OucInternalStatus")!=null)
			oucPngVb.setInternalStatus(Integer.parseInt(request.getParameter("OucInternalStatus")));
		
		if(request.getParameter("OucCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("OucCurrentPage"))!=0)
				oucPngVb.setCurrentPage(Integer.parseInt(request.getParameter("OucCurrentPage")));
		
		if(request.getParameter("OucTotalRows") != null)
			oucPngVb.setTotalRows(Long.parseLong(request.getParameter("OucTotalRows")));
		
		if(request.getParameter("LineInternalStatus")!=null)
			linesPngVb.setInternalStatus(Integer.parseInt(request.getParameter("LineInternalStatus")));
		
		if(request.getParameter("LineCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("LineCurrentPage"))!=0)
				linesPngVb.setCurrentPage(Integer.parseInt(request.getParameter("LineCurrentPage")));
		
		if(request.getParameter("LineTotalRows") != null)
			linesPngVb.setTotalRows(Long.parseLong(request.getParameter("LineTotalRows")));

		if(request.getParameter("SbuInternalStatus")!=null)
			sbuPngVb.setInternalStatus(Integer.parseInt(request.getParameter("SbuInternalStatus")));
		
		if(request.getParameter("SbuCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("SbuCurrentPage"))!=0)
				sbuPngVb.setCurrentPage(Integer.parseInt(request.getParameter("SbuCurrentPage")));
		
		if(request.getParameter("SbuTotalRows") != null)
			sbuPngVb.setTotalRows(Long.parseLong(request.getParameter("SbuTotalRows")));

		if(request.getParameter("ProductInternalStatus")!=null)
			productPngVb.setInternalStatus(Integer.parseInt(request.getParameter("ProductInternalStatus")));
		
		if(request.getParameter("ProductCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("ProductCurrentPage"))!=0)
				productPngVb.setCurrentPage(Integer.parseInt(request.getParameter("ProductCurrentPage")));
		
		if(request.getParameter("ProductTotalRows") != null)
			productPngVb.setTotalRows(Long.parseLong(request.getParameter("ProductTotalRows")));
		
	}
	public List<AllocationOucsVb> creatOucListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationOucsVb> list = new ArrayList<AllocationOucsVb>();
		AllocationOucsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationOucs"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationOucsVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstOucRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOucRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstOucRecordIndicator"+i)));

			if(request.getParameter("lstAllocationOucStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationOucStatus"+i)))
					vObject.setAllocationOucStatus(Integer.parseInt(request.getParameter("lstAllocationOucStatus"+i)));

			if(request.getParameter("txtOucSequence"+i) != null)
				vObject.setOucSequence(request.getParameter("txtOucSequence"+i));
			
			if(request.getParameter("lstOucAttributeLevel"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOucAttributeLevel"+i)))
					vObject.setOucAttributeLevel(request.getParameter("lstOucAttributeLevel"+i));

			if(request.getParameter("txtStartOuc"+i) != null)
				vObject.setStartOuc(request.getParameter("txtStartOuc"+i));

			if(request.getParameter("txtEndOuc"+i) != null)
				vObject.setEndOuc(request.getParameter("txtEndOuc"+i));
			
			if(request.getParameter("htxtOucDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtOucDateCreated"+i));
			
			if(request.getParameter("chkOuc"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkOuc"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtOucNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtOucNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtOucMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtOucMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtOucVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtOucVerifier"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtOucTotalRows"+i)))
				vObject.setTotalRows(Long.parseLong(request.getParameter("htxtOucTotalRows"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtOucCurrentPage"+i)))
				vObject.setCurrentPage(Integer.parseInt(request.getParameter("htxtOucCurrentPage"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationProdcutsVb> creatProductListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationProdcutsVb> list = new ArrayList<AllocationProdcutsVb>();
		AllocationProdcutsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationProducts"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationProdcutsVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstProductRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstProductRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstProductRecordIndicator"+i)));

			if(request.getParameter("lstAllocationProductStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationProductStatus"+i)))
					vObject.setAllocationProductStatus(Integer.parseInt(request.getParameter("lstAllocationProductStatus"+i)));

			if(request.getParameter("txtProductSequence"+i) != null)
				vObject.setProductSequence(request.getParameter("txtProductSequence"+i));
			
			if(request.getParameter("lstProductAttributeLevel"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstProductAttributeLevel"+i)))
					vObject.setProductAttributeLevel(request.getParameter("lstProductAttributeLevel"+i));

			if(request.getParameter("txtStartProduct"+i) != null)
				vObject.setStartProduct(request.getParameter("txtStartProduct"+i));

			if(request.getParameter("txtEndProduct"+i) != null)
				vObject.setEndProduct(request.getParameter("txtEndProduct"+i));
			
			if(request.getParameter("htxtProductDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtProductDateCreated"+i));
			
			if(request.getParameter("chkProduct"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkProduct"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtProductNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtProductNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtProductMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtProductMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtProductVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtProductVerifier"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtProductTotalRows"+i)))
				vObject.setTotalRows(Long.parseLong(request.getParameter("htxtProductTotalRows"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtProductCurrentPage"+i)))
				vObject.setCurrentPage(Integer.parseInt(request.getParameter("htxtProductCurrentPage"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationSbusVb> creatSbuListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationSbusVb> list = new ArrayList<AllocationSbusVb>();
		AllocationSbusVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationSbus"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationSbusVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstSbuRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstSbuRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstSbuRecordIndicator"+i)));

			if(request.getParameter("lstAllocationSbuStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationSbuStatus"+i)))
					vObject.setAllocationSbuStatus(Integer.parseInt(request.getParameter("lstAllocationSbuStatus"+i)));

			if(request.getParameter("txtSbuSequence"+i) != null)
				vObject.setSbuSequence(request.getParameter("txtSbuSequence"+i));
			
			if(request.getParameter("lstVisionSbu"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVisionSbu"+i)))
					vObject.setVisionSbu(request.getParameter("lstVisionSbu"+i));

			if(request.getParameter("htxtSbuDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtSbuDateCreated"+i));
			
			if(request.getParameter("chkSbu"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkSbu"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtSbuNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtSbuNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtSbuMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtSbuMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtSbuVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtSbuVerifier"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtSbuTotalRows"+i)))
				vObject.setTotalRows(Long.parseLong(request.getParameter("htxtSbuTotalRows"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtSbuCurrentPage"+i)))
				vObject.setCurrentPage(Integer.parseInt(request.getParameter("htxtSbuCurrentPage"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationLinesVb> creatLineListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationLinesVb> list = new ArrayList<AllocationLinesVb>();
		AllocationLinesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationLines"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationLinesVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("lstLineRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstLineRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstLineRecordIndicator"+i)));

			if(request.getParameter("lstAllocationLineStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationLineStatus"+i)))
					vObject.setAllocationMrlStatus(Integer.parseInt(request.getParameter("lstAllocationLineStatus"+i)));

			if(request.getParameter("txtLineSequence"+i) != null)
				vObject.setLineSequence(request.getParameter("txtLineSequence"+i));
			
			if(request.getParameter("lstMrlAttributeLevel"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlAttributeLevel"+i)))
					vObject.setMrlAttributeLevel(request.getParameter("lstMrlAttributeLevel"+i));

			if(request.getParameter("txtMrlAttribute"+i) != null)
				vObject.setMrlAttribute(request.getParameter("txtMrlAttribute"+i));

			if(request.getParameter("lstOperand"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOperand"+i)))
					vObject.setOperand(request.getParameter("lstOperand"+i));
			
			if(request.getParameter("lstBalType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstBalType"+i)))
					vObject.setBalType(Integer.parseInt(request.getParameter("lstBalType"+i)));			

			if(request.getParameter("htxtLineDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtLineDateCreated"+i));
			
			if(request.getParameter("chkLine"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkLine"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtLineNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtLineNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtLineMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtLineMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtLineTotalRows"+i)))
				vObject.setTotalRows(Long.parseLong(request.getParameter("htxtLineTotalRows"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtLineCurrentPage"+i)))
				vObject.setCurrentPage(Integer.parseInt(request.getParameter("htxtLineCurrentPage"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtLineVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtLineVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationDataSetsVb> creatDataSetsListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationDataSetsVb> list = new ArrayList<AllocationDataSetsVb>();
		AllocationDataSetsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationDataSets"));
		for(int i = 1; i<=recordCount; i++){
			vObject = new AllocationDataSetsVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setAllocationSequence(vObjMain.getAllocationSequence());
			if(request.getParameter("checkDataSource"+i)!=null)
				if("on".equalsIgnoreCase(request.getParameter("checkDataSource"+i)))
					vObject.setChecked(true);
				
			if(request.getParameter("lstRecordIndicator"+i) != null){
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			}
			if(request.getParameter("lstDataSource"+i) != null){
				vObject.setDataSource(request.getParameter("lstDataSource"+i));
				list.add(vObject);
			}
		}
		return list;
	}
	public void fnValidateDataSets(AllocationControlsVb allocationControlsVb, List<AlphaSubTabVb> allocationDateSetsAC, List<AllocationDataSetsVb> dataSetsArrayLiest){
		List<AllocationDataSetsVb>dataSetsAC = new ArrayList<AllocationDataSetsVb>();
		AllocationDataSetsVb displayObj;
		for (AlphaSubTabVb alphaSubTabVb : allocationDateSetsAC){
			displayObj = getChkBokByName(dataSetsArrayLiest, alphaSubTabVb.getAlphaSubTab());
			AllocationDataSetsVb allocationDataSetsVb = new AllocationDataSetsVb();
			allocationDataSetsVb.setYear(allocationControlsVb.getYear());
			allocationDataSetsVb.setAllocationSequence(allocationControlsVb.getAllocationSequence());
			allocationDataSetsVb.setDataSource(alphaSubTabVb.getAlphaSubTab());
			allocationDataSetsVb.setDataSetsStatus(0);
			boolean isExists = isExistsInDataSets(dataSetsArrayLiest, alphaSubTabVb.getAlphaSubTab());
			boolean isModifyPending = isModPendingReord(dataSetsArrayLiest, alphaSubTabVb.getAlphaSubTab());
			boolean isAddPending = isAddPendingReord(dataSetsArrayLiest, alphaSubTabVb.getAlphaSubTab());
			if((displayObj != null && displayObj.isChecked()) && !isExists){
				allocationDataSetsVb.setNewRecord(true);
				dataSetsAC.add(allocationDataSetsVb);
			}else if((displayObj != null && displayObj.isChecked()) && isExists){
				allocationDataSetsVb.setModifyed(true);
				allocationDataSetsVb.setRecordIndicator(0);
				dataSetsAC.add(allocationDataSetsVb);
			}else if((displayObj != null && !displayObj.isChecked()) && isExists && !allocationControlsVb.isVerificationRequired()){
				allocationDataSetsVb.setRecordForDel(true);
				allocationDataSetsVb.setApproveRecord(true);
				dataSetsAC.add(allocationDataSetsVb);
			}else if((displayObj != null && !displayObj.isChecked()) && isExists && isModifyPending){
				allocationDataSetsVb.setRecordForDel(true);
				allocationDataSetsVb.setApproveRecord(true);
				dataSetsAC.add(allocationDataSetsVb);
			}else if((displayObj != null && !displayObj.isChecked()) && isAddPending){
				allocationDataSetsVb.setRecordForDel(true);
				dataSetsAC.add(allocationDataSetsVb);
			}
		}
		allocationControlsVb.setAllocationDatSetList(dataSetsAC);
	}
	private AllocationDataSetsVb getChkBokByName(List<AllocationDataSetsVb> allocationDataSetsArrayC, String alphaTab){
		for (AllocationDataSetsVb allocationDataSetVb : allocationDataSetsArrayC){
			if(allocationDataSetVb.getDataSource().equalsIgnoreCase(alphaTab))
				return allocationDataSetVb;
		}
		return null;
	}
	private boolean isExistsInDataSets(List<AllocationDataSetsVb> allocationDataSetsArrayC, String alphaTab){
		if(allocationDataSetsArrayC == null || allocationDataSetsArrayC.size() <=0){return false;}
		for (AllocationDataSetsVb allocationDataSetVb : allocationDataSetsArrayC){
			if(allocationDataSetVb.getDataSource().equalsIgnoreCase(alphaTab) && allocationDataSetVb.getRecordIndicator() != -1){return true;}
		}
		return false;
	}
	private boolean isModPendingReord(List<AllocationDataSetsVb> allocationDataSetsArrayC, String alphaTab){
		if(allocationDataSetsArrayC == null || allocationDataSetsArrayC.size() <=0){return false;}
		for(AllocationDataSetsVb allocationDataSetVb : allocationDataSetsArrayC){
			if(allocationDataSetVb.getDataSource().equalsIgnoreCase(alphaTab) && allocationDataSetVb.getRecordIndicator() != -1 && allocationDataSetVb.getRecordIndicator() == 1){return true;}
		}
		return false;
	}
	private boolean isAddPendingReord(List<AllocationDataSetsVb> allocationDataSetsArrayC, String alphaTab){
		if(allocationDataSetsArrayC == null || allocationDataSetsArrayC.size() <=0){return false;}
		for (AllocationDataSetsVb allocationDataSetVb : allocationDataSetsArrayC){
			if(allocationDataSetVb.getDataSource().equalsIgnoreCase(alphaTab) && allocationDataSetVb.getRecordIndicator() != -1 && allocationDataSetVb.getRecordIndicator() == 2){return true;}
		}
		return false;
	}	
	
	public AllocationControlsWb getAllocationControlsWb() {
		return allocationControlsWb;
	}
	public void setAllocationControlsWb(AllocationControlsWb allocationControlsWb) {
		this.allocationControlsWb = allocationControlsWb;
	}
	public AllocationKeyIdsWb getAllocationKeyIdsWb() {
		return allocationKeyIdsWb;
	}
	public void setAllocationKeyIdsWb(AllocationKeyIdsWb allocationKeyIdsWb) {
		this.allocationKeyIdsWb = allocationKeyIdsWb;
	}
	public ModelAndView allocationKeyIdAddMod(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AllocatoinKeyIdAddModify");
			AllocationKeyIdsVb allocationKeyIdsVb = new AllocationKeyIdsVb(); 
			ServletRequestDataBinder binder = createBinder(request, allocationKeyIdsVb);
			binder.bind(request);
			List<AllocationKeyIdsVb> queryList = getAllocationKeyIdsWb().getPageLoadValues(allocationKeyIdsVb);
			queryList.add(allocationKeyIdsVb);
			modelAndView.addObject("childPageLoadValues", queryList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView addModAllocationKeyId(HttpServletRequest request,HttpServletResponse response)  {
		  ModelAndView modelAndView = null;
		  ArrayList<FrlAttributesVb> frlAttrList = new ArrayList<FrlAttributesVb>();
		  ExceptionCode exceptionCode = null;
		  try{
			   modelAndView = new ModelAndView("AllocatoinKeyIdAddModify");
			   AllocationKeyIdsVb allocationKeyIdsVb = new AllocationKeyIdsVb(); 
			   ServletRequestDataBinder binder = createBinder(request, allocationKeyIdsVb);
			   binder.bind(request);
			   if(allocationKeyIdsVb.isNewRecord()){
				   exceptionCode = getAllocationKeyIdsWb().insertRecord(allocationKeyIdsVb);
				   exceptionCode.setActionType("Add");
			   }else{
				   exceptionCode = getAllocationKeyIdsWb().modifyRecord(allocationKeyIdsVb);
				   exceptionCode.setActionType("Modify");
			   }
			   modelAndView.addObject("ExceptionCode", exceptionCode);
			   return modelAndView;
		  }catch (Exception e) {
			  e.printStackTrace();
			  return modelAndView;
		  }
	}
	public AllocationVarKeysWb getAllocationVarKeysWb() {
		return allocationVarKeysWb;
	}
	public AllocationFixedAmountsWb getAllocationFixedAmountsWb() {
		return allocationFixedAmountsWb;
	}
	public AllocationKeysWb getAllocationKeysWb() {
		return allocationKeysWb;
	}
	public AllocationUnitCostsWb getAllocationUnitCostsWb() {
		return allocationUnitCostsWb;
	}
	public void setAllocationVarKeysWb(AllocationVarKeysWb allocationVarKeysWb) {
		this.allocationVarKeysWb = allocationVarKeysWb;
	}
	public void setAllocationFixedAmountsWb(
			AllocationFixedAmountsWb allocationFixedAmountsWb) {
		this.allocationFixedAmountsWb = allocationFixedAmountsWb;
	}
	public void setAllocationKeysWb(AllocationKeysWb allocationKeysWb) {
		this.allocationKeysWb = allocationKeysWb;
	}
	public void setAllocationUnitCostsWb(AllocationUnitCostsWb allocationUnitCostsWb) {
		this.allocationUnitCostsWb = allocationUnitCostsWb;
	}	
}
