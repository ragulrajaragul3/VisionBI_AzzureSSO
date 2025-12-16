package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.BudgetGrowthRatesDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.BudgetGrowthRatesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.BudgetGrowthRatesWb;


public class BudgetGrowthRatesController extends MultiActionController {
	private BudgetGrowthRatesWb budgetGrowthRatesWb; 
	private BudgetGrowthRatesDao budgetGrowthRatesDao; 

	 
	public BudgetGrowthRatesWb getBudgetGrowthRatesWb() {
		return budgetGrowthRatesWb;
	}
	public void setBudgetGrowthRatesWb(BudgetGrowthRatesWb budgetGrowthRatesWb) {
		this.budgetGrowthRatesWb = budgetGrowthRatesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("BudgetGrowthRates");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().insertRecord(budgetGrowthRatesVb);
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
			modelAndView = new ModelAndView("BudgetGrowthRates");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().modifyRecord(budgetGrowthRatesVb);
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
			modelAndView = new ModelAndView("BudgetGrowthRates");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().deleteRecord(budgetGrowthRatesVb);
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
			modelAndView = new ModelAndView("BudgetGrowthRates");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().reject(budgetGrowthRatesVb);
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
			modelAndView = new ModelAndView("BudgetGrowthRates");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().approve(budgetGrowthRatesVb);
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
			modelAndView = new ModelAndView("BudgetGrowthRatesPop1");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",budgetGrowthRatesVb);
			List<BudgetGrowthRatesVb> queryList = getBudgetGrowthRatesWb().getQueryPopupResults(budgetGrowthRatesVb);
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
		try{
			modelAndView = new ModelAndView("BudgetGrowthRates");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().getQueryResults(budgetGrowthRatesVb);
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
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getBudgetGrowthRatesWb().reviewRecord(budgetGrowthRatesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<BudgetGrowthRatesVb> list = null;
		try{
			modelAndView = new ModelAndView("BudgetGrowthRatesPop1");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().bulkReject(genrateLiistbulk(request), budgetGrowthRatesVb);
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
		List<BudgetGrowthRatesVb> list = null;
		try{
			modelAndView = new ModelAndView("BudgetGrowthRatesPop1");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBudgetGrowthRatesWb().bulkApprove(genrateLiistbulk(request), budgetGrowthRatesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<BudgetGrowthRatesVb> genrateLiist(HttpServletRequest request){
		List<BudgetGrowthRatesVb> list = new ArrayList<BudgetGrowthRatesVb>();
		BudgetGrowthRatesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new BudgetGrowthRatesVb();
			if(request.getParameter("txtYear"+i) != null)
				vObject.setYear(request.getParameter("txtYear"+i));
			if(request.getParameter("lstDataSource"+i) != null)
				vObject.setDataSource(request.getParameter("lstDataSource"+i));
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtBaltype"+i) != null)
				vObject.setBalType(Integer.parseInt(request.getParameter("txtBaltype"+i)));
			if(request.getParameter("txtMgtline"+i) != null)
				vObject.setMgtLine(request.getParameter("txtMgtline"+i));
			if(request.getParameter("txtVisionOuc"+i) != null)
				vObject.setVisionOuc(request.getParameter("txtVisionOuc"+i));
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
	public List<BudgetGrowthRatesVb> genrateLiistbulk(HttpServletRequest request){
		List<BudgetGrowthRatesVb> list = new ArrayList<BudgetGrowthRatesVb>();
		BudgetGrowthRatesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new BudgetGrowthRatesVb();
			if(request.getParameter("txtYear"+i) != null)
				vObject.setYear(request.getParameter("txtYear"+i));
			if(request.getParameter("lstDataSource"+i) != null)
				vObject.setDataSource(request.getParameter("lstDataSource"+i));
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtBaltype"+i) != null)
				vObject.setBalType(Integer.parseInt(request.getParameter("txtBaltype"+i)));
			if(request.getParameter("txtMgtline"+i) != null)
				vObject.setMgtLine(request.getParameter("txtMgtline"+i));
			if(request.getParameter("txtVisionOuc"+i) != null)
				vObject.setVisionOuc(request.getParameter("txtVisionOuc"+i));
			if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			if(request.getParameter("txtMrlLine"+i) == null || request.getParameter("txtMrlLine"+i) == "" ||request.getParameter("txtMrlLine"+i) != null||request.getParameter("txtMrlLine"+i) != "")
			{
			String mrlLine = getBudgetGrowthRatesDao().getMrlLineByMgtLine(vObject);
			if(!ValidationUtil.isValid(mrlLine)){
				    ExceptionCode exceptionCode = new ExceptionCode();
					String msg ="MRL Line does not exists for the MGT Line["+vObject.getMgtLine()+"] in MGT_EXPAND table.";			
					exceptionCode.setErrorMsg(msg);
					exceptionCode.setOtherInfo(vObject);
					return list;
			}
			vObject.setMrlLine(mrlLine); 
			}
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
			modelAndView = new ModelAndView("BudgetGrowthRates");
			ArrayList arrayList = getBudgetGrowthRatesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("BudgetGrowthRates");
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			BudgetGrowthRatesVb budgetGrowthRatesVb=new BudgetGrowthRatesVb();
			ServletRequestDataBinder binder = createBinder(request, budgetGrowthRatesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("BudgetGrowthRates");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
	public BudgetGrowthRatesDao getBudgetGrowthRatesDao() {
		return budgetGrowthRatesDao;
	}
	public void setBudgetGrowthRatesDao(BudgetGrowthRatesDao budgetGrowthRatesDao) {
		this.budgetGrowthRatesDao = budgetGrowthRatesDao;
	}
}
