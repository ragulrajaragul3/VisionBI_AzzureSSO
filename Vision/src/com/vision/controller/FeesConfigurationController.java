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
import com.vision.vb.FeesConfigurationDetVb;
import com.vision.vb.FeesConfigurationVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FeesConfigurationWb;

public class FeesConfigurationController extends MultiActionController{
	private FeesConfigurationWb feesConfigurationWb; 
	
	public FeesConfigurationWb getFeesConfigurationWb() {
		return feesConfigurationWb;
	}
	public void setFeesConfigurationWb(FeesConfigurationWb feesConfigurationWb) {
		this.feesConfigurationWb = feesConfigurationWb;
	}
	List<FeesConfigurationDetVb> feesConfigurationDetList = new ArrayList<FeesConfigurationDetVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FeesConfiguration");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			if("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType()) || "R".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){
				feesConfigurationDetList = genrateList(request, feesConfigurationVb);
				feesConfigurationVb.setFeesConfigurationDetList(feesConfigurationDetList);
			}
			exceptionCode = getFeesConfigurationWb().insertRecord(feesConfigurationVb);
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
			modelAndView = new ModelAndView("FeesConfiguration");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			if("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType()) || "R".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){
				feesConfigurationDetList = genrateList(request, feesConfigurationVb);
				feesConfigurationVb.setFeesConfigurationDetList(feesConfigurationDetList);
			}
			exceptionCode = getFeesConfigurationWb().modifyRecord(feesConfigurationVb);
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
			modelAndView = new ModelAndView("FeesConfiguration");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			if("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType()) || "R".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){
				feesConfigurationDetList = genrateList(request, feesConfigurationVb);
				feesConfigurationVb.setFeesConfigurationDetList(feesConfigurationDetList);
			}
			exceptionCode = getFeesConfigurationWb().deleteRecord(feesConfigurationVb);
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
			
			modelAndView = new ModelAndView("FeesConfiguration");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			if("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType()) || "R".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){
				feesConfigurationDetList = genrateList(request, feesConfigurationVb);
				feesConfigurationVb.setFeesConfigurationDetList(feesConfigurationDetList);
			}
			ExceptionCode exceptionCode = getFeesConfigurationWb().reject(feesConfigurationVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FeesConfiguration");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			if("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType()) || "R".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){
				feesConfigurationDetList = genrateList(request, feesConfigurationVb);
				feesConfigurationVb.setFeesConfigurationDetList(feesConfigurationDetList);
			}
			ExceptionCode exceptionCode = getFeesConfigurationWb().approve(feesConfigurationVb);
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
			modelAndView = new ModelAndView("FeesConfigurationPop1");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			List<FeesConfigurationVb> queryList = getFeesConfigurationWb().getQueryPopupResults(feesConfigurationVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FeesConfiguration");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				feesConfigurationVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					feesConfigurationVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				feesConfigurationVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getFeesConfigurationWb().getQueryResults(feesConfigurationVb);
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
			modelAndView = new ModelAndView("FeesConfiguration");
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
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
			FeesConfigurationVb feesConfigurationVb=new FeesConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, feesConfigurationVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFeesConfigurationWb().reviewRecord(feesConfigurationVb);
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
			FeesConfigurationDetVb offsetVb=new FeesConfigurationDetVb();
			ServletRequestDataBinder binder = createBinder(request, offsetVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFeesConfigurationWb().reviewRecordChild(offsetVb);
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
			modelAndView = new ModelAndView("FeesConfiguration");
			ArrayList arrayList = getFeesConfigurationWb().getPageLoadValues();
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
	public List<FeesConfigurationDetVb> genrateList(HttpServletRequest request, FeesConfigurationVb vObjMain){
		List<FeesConfigurationDetVb> list = new ArrayList<FeesConfigurationDetVb>();
		FeesConfigurationDetVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FeesConfigurationDetVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setChargeID(vObjMain.getChargeID());
			vObject.setBusinessLineId(vObjMain.getBusinessLineId());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstFeesConfigDetStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFeesConfigDetStatus"+i)))
					vObject.setFeesConfigDetStatus(Integer.parseInt(request.getParameter("lstFeesConfigDetStatus"+i)));

			if(ValidationUtil.isValid(request.getParameter("txtBandSequence"+i)))
				vObject.setBandSequence(request.getParameter("txtBandSequence"+i));
			
			if("R".equalsIgnoreCase(vObjMain.getCalculationType())){
				vObject.setFromAmount("1");
			}else{
				if(ValidationUtil.isValid(request.getParameter("txtFromAmount"+i)))
					vObject.setFromAmount(request.getParameter("txtFromAmount"+i));
			}
			if(ValidationUtil.isValid(request.getParameter("txtToAmount"+i)))
				vObject.setToAmount(request.getParameter("txtToAmount"+i));
			
			if(ValidationUtil.isValid(request.getParameter("txtUnitcharge"+i)))
				vObject.setUnitcharge(request.getParameter("txtUnitcharge"+i));

			if(ValidationUtil.isValid(request.getParameter("txtPercentage"+i)))
				vObject.setPercentage(request.getParameter("txtPercentage"+i));

			if(ValidationUtil.isValid(request.getParameter("txtMinAmt"+i)))
				vObject.setMinAmt(request.getParameter("txtMinAmt"+i));

			if(ValidationUtil.isValid(request.getParameter("txtMaxAmt"+i)))
				vObject.setMaxAmt(request.getParameter("txtMaxAmt"+i));

			if(ValidationUtil.isValid(request.getParameter("htxtDateCreated"+i)))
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
}

