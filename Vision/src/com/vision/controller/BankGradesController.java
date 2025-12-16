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
import com.vision.vb.BankGradesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.BankGradesWb;

public class BankGradesController extends MultiActionController{
	
	private BankGradesWb bankGradesWb;
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<BankGradesVb> menuDataList = new ArrayList<BankGradesVb>();
		try{
			modelAndView = new ModelAndView("BankGrades");
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, bankGradesVb);
			exceptionCode.setOtherInfo(bankGradesVb);
			ExceptionCode exceptionCode1 = getBankGradesWb().insertRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<BankGradesVb> menuDataList = new ArrayList<BankGradesVb>();
		try{
			modelAndView = new ModelAndView("BankGrades");
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, bankGradesVb);
			exceptionCode.setOtherInfo(bankGradesVb);
			ExceptionCode exceptionCode1 = getBankGradesWb().modifyRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<BankGradesVb> menuDataList = new ArrayList<BankGradesVb>();
		try{
			modelAndView = new ModelAndView("BankGrades");
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, bankGradesVb);
			exceptionCode.setOtherInfo(bankGradesVb);
			ExceptionCode exceptionCode1 = getBankGradesWb().deleteRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<BankGradesVb> menuDataList = new ArrayList<BankGradesVb>();
		try{
			
			modelAndView = new ModelAndView("BankGrades");
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, bankGradesVb);
			ExceptionCode exceptionCode = getBankGradesWb().bulkReject(menuDataList, bankGradesVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<BankGradesVb> menuDataList = new ArrayList<BankGradesVb>();
		try{
			modelAndView = new ModelAndView("BankGrades");
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, bankGradesVb);
			ExceptionCode exceptionCode = getBankGradesWb().bulkApprove(menuDataList, bankGradesVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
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
			modelAndView = new ModelAndView("BankGrades");
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBankGradesWb().getQueryResults(bankGradesVb);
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
			modelAndView = new ModelAndView("BankGrades");
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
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
			BankGradesVb bankGradesVb=new BankGradesVb();
			ServletRequestDataBinder binder = createBinder(request, bankGradesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getBankGradesWb().reviewRecord(bankGradesVb);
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
			modelAndView = new ModelAndView("BankGrades");
			ArrayList arrayList = getBankGradesWb().getPageLoadValues();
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
	public List<BankGradesVb> genrateLiist(HttpServletRequest request, BankGradesVb vObjMain){
		List<BankGradesVb> list = new ArrayList<BankGradesVb>();
		BankGradesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new BankGradesVb();
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstBankGradeStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstBankGradeStatus"+i)))
					vObject.setGradeStatus(Integer.parseInt(request.getParameter("lstBankGradeStatus"+i)));

			if(request.getParameter("txtBankGrade"+i) != null)
				vObject.setGradeCode(request.getParameter("txtBankGrade"+i));
			
			if(request.getParameter("txtBankGradeDescription"+i) != null)
				vObject.setGradeDescription(request.getParameter("txtBankGradeDescription"+i));
			
			if(request.getParameter("txtBankGradeSequence"+i) != null)
				vObject.setGradeSequence(request.getParameter("txtBankGradeSequence"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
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
	public BankGradesWb getBankGradesWb() {
		return bankGradesWb;
	}
	public void setBankGradesWb(BankGradesWb bankGradesWb) {
		this.bankGradesWb = bankGradesWb;
	}
	
}
