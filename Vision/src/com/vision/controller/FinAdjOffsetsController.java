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
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FinAdjOffsetsWb;
import com.vision.wb.MrlAttributeLevelsWb;
import com.vision.wb.FrlAttributeLevelsWb;

public class FinAdjOffsetsController extends MultiActionController {
	private FinAdjOffsetsWb finAdjOffsetsWb; 
	private MrlAttributeLevelsWb mrlAttributeLevelsWb;
	private FrlAttributeLevelsWb frlAttributeLevelsWb;
	public FinAdjOffsetsWb getFinAdjOffsetsWb() {
		return finAdjOffsetsWb;
	}
	public MrlAttributeLevelsWb getMrlAttributeLevelsWb() {
		return mrlAttributeLevelsWb;
	}
	public void setMrlAttributeLevelsWb(MrlAttributeLevelsWb mrlAttributeLevelsWb) {
		this.mrlAttributeLevelsWb = mrlAttributeLevelsWb;
	}
	public FrlAttributeLevelsWb getFrlAttributeLevelsWb() {
		return frlAttributeLevelsWb;
	}
	public void setFrlAttributeLevelsWb(FrlAttributeLevelsWb frlAttributeLevelsWb) {
		this.frlAttributeLevelsWb = frlAttributeLevelsWb;
	}
	public void setFinAdjOffsetsWb(FinAdjOffsetsWb finAdjOffsetsWb) {
		this.finAdjOffsetsWb = finAdjOffsetsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getFinancialDly())){
				finAdjOffsetsVb.setFinancialDly("N");
			}else{
				finAdjOffsetsVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getElemintationAdj())){
				finAdjOffsetsVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getMinorityInterestFlag())){
				finAdjOffsetsVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsVb.setMinorityInterestFlag("Y");
			}
			ExceptionCode exceptionCode = getFinAdjOffsetsWb().insertRecord(finAdjOffsetsVb);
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
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			int makerTmp = Integer.parseInt(request.getParameter("maker"));
			int verfierTmp = Integer.parseInt(request.getParameter("verifier"));
			finAdjOffsetsVb.setMaker(makerTmp);
			finAdjOffsetsVb.setVerifier(verfierTmp);
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getFinancialDly())){
				finAdjOffsetsVb.setFinancialDly("N");
			}else{
				finAdjOffsetsVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getElemintationAdj())){
				finAdjOffsetsVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getMinorityInterestFlag())){
				finAdjOffsetsVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsVb.setMinorityInterestFlag("Y");
			}
			ExceptionCode exceptionCode = getFinAdjOffsetsWb().modifyRecord(finAdjOffsetsVb);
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
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			int makerTmp = Integer.parseInt(request.getParameter("maker"));
			int verfierTmp = Integer.parseInt(request.getParameter("verifier"));
			finAdjOffsetsVb.setMaker(makerTmp);
			finAdjOffsetsVb.setVerifier(verfierTmp);
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getFinancialDly())){
				finAdjOffsetsVb.setFinancialDly("N");
			}else{
				finAdjOffsetsVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getElemintationAdj())){
				finAdjOffsetsVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getMinorityInterestFlag())){
				finAdjOffsetsVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsVb.setMinorityInterestFlag("Y");
			}
			ExceptionCode exceptionCode = getFinAdjOffsetsWb().deleteRecord(finAdjOffsetsVb);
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
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getFinancialDly())){
				finAdjOffsetsVb.setFinancialDly("N");
			}else{
				finAdjOffsetsVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getElemintationAdj())){
				finAdjOffsetsVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getMinorityInterestFlag())){
				finAdjOffsetsVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsVb.setMinorityInterestFlag("Y");
			}
			ExceptionCode exceptionCode = getFinAdjOffsetsWb().reject(finAdjOffsetsVb);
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
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			int makerTmp = Integer.parseInt(request.getParameter("maker"));
			int verfierTmp = Integer.parseInt(request.getParameter("verifier"));
			finAdjOffsetsVb.setMaker(makerTmp);
			finAdjOffsetsVb.setVerifier(verfierTmp);
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getFinancialDly())){
				finAdjOffsetsVb.setFinancialDly("N");
			}else{
				finAdjOffsetsVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getElemintationAdj())){
				finAdjOffsetsVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getMinorityInterestFlag())){
				finAdjOffsetsVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsVb.setMinorityInterestFlag("Y");
			}
			ExceptionCode exceptionCode = getFinAdjOffsetsWb().approve(finAdjOffsetsVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView validate(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			String revEnable = "";
			if(request.getParameter("reviewEnableVal") != null){
				revEnable = request.getParameter("reviewEnableVal");
			}
			if(revEnable.equalsIgnoreCase("true")){
				finAdjOffsetsVb.setReviewEnable(true);
			}else{
				finAdjOffsetsVb.setReviewEnable(false);
			}
			int makerTmp = Integer.parseInt(request.getParameter("maker"));
			int verfierTmp = Integer.parseInt(request.getParameter("verifier"));
			finAdjOffsetsVb.setMaker(makerTmp);
			finAdjOffsetsVb.setVerifier(verfierTmp);
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getFinancialDly())){
				finAdjOffsetsVb.setFinancialDly("N");
			}else{
				finAdjOffsetsVb.setFinancialDly("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getElemintationAdj())){
				finAdjOffsetsVb.setElemintationAdj("N");
			}else{
				finAdjOffsetsVb.setElemintationAdj("Y");
			}
			if(!ValidationUtil.isValid(finAdjOffsetsVb.getMinorityInterestFlag())){
				finAdjOffsetsVb.setMinorityInterestFlag("N");
			}else{
				finAdjOffsetsVb.setMinorityInterestFlag("Y");
			}
			ExceptionCode exceptionCode = getFinAdjOffsetsWb().validate(finAdjOffsetsVb);
			exceptionCode.setActionType("Validate");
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
			modelAndView = new ModelAndView("FinAdjOffsetsPop1");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			List<FinAdjOffsetsVb> queryList = getFinAdjOffsetsWb().getQueryPopupResults(finAdjOffsetsVb);
			arrListLocal.add(getFinAdjOffsetsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(32));
			arrListLocal.add(queryList);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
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
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFinAdjOffsetsWb().getQueryResults(finAdjOffsetsVb);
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
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFinAdjOffsetsWb().reviewRecord(finAdjOffsetsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<FinAdjOffsetsVb> genrateLiist(HttpServletRequest request){
		List<FinAdjOffsetsVb> list = new ArrayList<FinAdjOffsetsVb>();
		FinAdjOffsetsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new FinAdjOffsetsVb();
			if(request.getParameter("txtAdjReference"+i) != null)
				vObject.setAdjReference(request.getParameter("txtAdjReference"+i));
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("lstOffsetType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOffsetType"+i)))
					vObject.setOffsetType(Integer.parseInt(request.getParameter("lstOffsetType"+i)));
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
			modelAndView = new ModelAndView("FinAdjOffsets");
			ArrayList arrayList = getFinAdjOffsetsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("FinAdjOffsets");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView error(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjOffsetsValidationErrors");
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			List<FinAdjOffsetsVb> queryList = getFinAdjOffsetsWb().getErrorPageLoadValues(finAdjOffsetsVb);
			int length = queryList.size();
			modelAndView.addObject("errorList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			FinAdjOffsetsVb finAdjOffsetsVb=new FinAdjOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjOffsetsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("FinAdjOffsets");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
