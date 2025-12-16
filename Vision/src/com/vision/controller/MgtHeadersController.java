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
import com.vision.vb.MgtBalancesVb;
import com.vision.vb.MgtDetailsVb;
import com.vision.vb.MgtHeadersVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MgtHeadersWb;

public class MgtHeadersController extends MultiActionController {
	private MgtHeadersWb mgtHeadersWb;

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MgtHeaders");
			ArrayList arrayList = getMgtHeadersWb().getPageLoadValues();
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
		String query ="QueryResults";
		HttpSession session = request.getSession();
		try{
			modelAndView = new ModelAndView("MgtHeaders");
			MgtHeadersVb mgtHeadersVb = new MgtHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
			if(session.getAttribute("SessionExceptionCode")!=null)
				session.removeAttribute("SessionExceptionCode");
			
			if(session.getAttribute("SessionExceptionCode")!=null)
				session.removeAttribute("SessionExceptionCode");
			
			if(session.getAttribute("SessionDetailsList")!=null)
				session.removeAttribute("SessionDetailsList");			
			binder.bind(request);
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
			modelAndView = new ModelAndView("MgtHeadersPop1");
			MgtHeadersVb mgtHeadersVb = new MgtHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
			binder.bind(request);
			List<MgtHeadersVb> queryList = getMgtHeadersWb().getQueryPopupResults(mgtHeadersVb);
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
		HttpSession session = request.getSession();
		try{
			modelAndView = new ModelAndView("MgtHeaders");
			MgtHeadersVb mgtHeadersVb = new MgtHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				mgtHeadersVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					mgtHeadersVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				mgtHeadersVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			ExceptionCode tempExceptionCode = new ExceptionCode();
			tempExceptionCode.setOtherInfo(mgtHeadersVb);
			ExceptionCode exceptionCode = getMgtHeadersWb().getQueryResults(tempExceptionCode);
			getMgtHeadersWb().doDownload(mgtHeadersVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			if(session.getAttribute("SessionExceptionCode")!=null)
				session.removeAttribute("SessionExceptionCode");			
			session.setAttribute("SessionDetailsList", exceptionCode.getResponse());
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtHeaders");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(!ValidationUtil.isValid(mgtHeadersVb.getUploadAllowed())){
					mgtHeadersVb.setUploadAllowed("N");
				}
				if(session.getAttribute("SessionDetailsList")!=null){
					sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
				}else{
					sessionMgtDetailsList = new ArrayList<MgtDetailsVb>();
				}
				String fileName = mgtHeadersVb.getFileName();
				if(ValidationUtil.isValid(fileName)){
					fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
					if(!fileName.contains(mgtHeadersVb.getYear()))
						if(!fileName.contains(mgtHeadersVb.getMgtReference()))
							fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
					mgtHeadersVb.setFileName(fileName);	
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
				mgtHeadersVb.setMgtDetails(mgtDetailsList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().insertRecord(exceptionCodeTemp);
				exceptionCode.setActionType("Add");
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtHeaders");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(session.getAttribute("SessionDetailsList")!=null){
					sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
				}else{
					sessionMgtDetailsList = new ArrayList<MgtDetailsVb>();
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				String fileName = mgtHeadersVb.getFileName();
				if(ValidationUtil.isValid(fileName)){
					fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
					if(!fileName.contains(mgtHeadersVb.getYear()))
						if(!fileName.contains(mgtHeadersVb.getMgtReference()))
							fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
					mgtHeadersVb.setFileName(fileName);
				}
				List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
				mgtHeadersVb.setMgtDetails(mgtDetailsList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().modifyRecord(exceptionCodeTemp);
				exceptionCode.setActionType("Modify");
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtHeaders");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(session.getAttribute("SessionDetailsList")!=null){
					sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
				}else{
					sessionMgtDetailsList = new ArrayList<MgtDetailsVb>();
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				String fileName = mgtHeadersVb.getFileName();
				if(ValidationUtil.isValid(fileName)){
					fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
					if(!fileName.contains(mgtHeadersVb.getYear()))
						if(!fileName.contains(mgtHeadersVb.getMgtReference()))
							fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
					mgtHeadersVb.setFileName(fileName);
				}
				List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
				mgtHeadersVb.setMgtDetails(mgtDetailsList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().deleteRecord(exceptionCodeTemp);
				exceptionCode.setActionType("Delete");
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtHeaders");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(session.getAttribute("SessionDetailsList")!=null){
					sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
				}else{
					sessionMgtDetailsList = new ArrayList<MgtDetailsVb>();
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				String fileName = mgtHeadersVb.getFileName();
				if(ValidationUtil.isValid(fileName)){
					fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
					if(!fileName.contains(mgtHeadersVb.getYear()))
						if(!fileName.contains(mgtHeadersVb.getMgtReference()))
							fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
					mgtHeadersVb.setFileName(fileName);
				}
				List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
				mgtHeadersVb.setMgtDetails(mgtDetailsList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().reject(exceptionCodeTemp);
				exceptionCode.setActionType("Reject");
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtHeaders");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(session.getAttribute("SessionDetailsList")!=null){
					sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
				}else{
					sessionMgtDetailsList = new ArrayList<MgtDetailsVb>();
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				String fileName = mgtHeadersVb.getFileName();
				if(ValidationUtil.isValid(fileName)){
					fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
					if(!fileName.contains(mgtHeadersVb.getYear()))
						if(!fileName.contains(mgtHeadersVb.getMgtReference()))
							fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
					mgtHeadersVb.setFileName(fileName);
				}
				List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
				mgtHeadersVb.setMgtDetails(mgtDetailsList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().authorizeRecord(exceptionCodeTemp);
				exceptionCode.setActionType("Approve");
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView approveByMonth(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtHeaders");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(session.getAttribute("SessionDetailsList")!=null){
					sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
				}else{
					sessionMgtDetailsList = new ArrayList<MgtDetailsVb>();
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				String fileName = mgtHeadersVb.getFileName();
				if(ValidationUtil.isValid(fileName)){
					fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
					if(!fileName.contains(mgtHeadersVb.getYear()))
						if(!fileName.contains(mgtHeadersVb.getMgtReference()))
							fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
					mgtHeadersVb.setFileName(fileName);
				}
				List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
				mgtHeadersVb.setMgtDetails(mgtDetailsList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().authorizeByMonth(exceptionCodeTemp);
				exceptionCode.setActionType("Approve");
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView validate(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtHeaders");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(session.getAttribute("SessionDetailsList")!=null){
					sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
				}else{
					sessionMgtDetailsList = new ArrayList<MgtDetailsVb>();
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
				mgtHeadersVb.setMgtDetails(mgtDetailsList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().validateRecord(exceptionCodeTemp);
				exceptionCode.setActionType("Validate");
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView openNotesAndAttachments(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtNotes");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				MgtHeadersVb mgtHeadersVb2 = getMgtHeadersWb().doDownload(mgtHeadersVb);
				modelAndView.addObject("MgtNotesAndAttachments", mgtHeadersVb2);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView uploadFile(HttpServletRequest request,HttpServletResponse response){
		  MgtHeadersVb mgtHeadersVb = null;
		  ModelAndView modelAndView = null;
		  MgtHeadersVb mgtHeadersVb2 = null;
		  try{
			  	modelAndView = new ModelAndView("MgtNotes");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				if(request.getParameter("maNotesLocal") != null)
					mgtHeadersVb.setMaNotes(request.getParameter("maNotesLocal"));
				
				if(mgtHeadersVb.isProilePictureChange()){
					if(mgtHeadersVb.getFileName() != null)
						mgtHeadersVb2 = getMgtHeadersWb().witeTofile(mgtHeadersVb);
				}else{
					if(request.getParameter("fileNanmeLocal") != null)
						mgtHeadersVb.setFileName(request.getParameter("fileNanmeLocal"));
				}
				mgtHeadersVb.setPreviousActionType("Save");
				modelAndView.addObject("MgtNotesAndAttachments", mgtHeadersVb);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView validationErrors(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
				modelAndView = new ModelAndView("MgtValiationErrors");
				mgtHeadersVb = new MgtHeadersVb();
				ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
				binder.bind(request);
				ArrayList arrayList = getMgtHeadersWb().getErrorPageLoadValues(mgtHeadersVb);
				modelAndView.addObject("ValidatiionArrayList", arrayList);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}	
	public ModelAndView showMgtBalances(HttpServletRequest request,HttpServletResponse response)  {
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
			   modelAndView = new ModelAndView("MgtBalances");
				if(session.getAttribute("SessionExceptionCode")!=null && request.getParameter("isBalancesPagination") != null){
						exceptionCodeSession= (ExceptionCode) session.getAttribute("SessionExceptionCode");
						mgtHeadersVb = (MgtHeadersVb)exceptionCodeSession.getOtherInfo();
						sessionMgtDetailsList = mgtHeadersVb.getMgtDetails();
					}else{
						mgtHeadersVb = new MgtHeadersVb();
						ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
						binder.bind(request);
					if(session.getAttribute("SessionDetailsList")!=null){
						sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
					}
				}
				if(request.getParameter("BalancesInternalStatus")!=null)
					mgtHeadersVb.setInternalStatus(Integer.parseInt(request.getParameter("BalancesInternalStatus")));
				
				if(request.getParameter("BalancesCurrentPage") != null){
					if(Integer.parseInt(request.getParameter("BalancesCurrentPage"))!=0)
						mgtHeadersVb.setCurrentPage(Integer.parseInt(request.getParameter("BalancesCurrentPage")));
				}
				if(request.getParameter("BalancesTotalRows") != null)
					mgtHeadersVb.setTotalRows(Long.parseLong(request.getParameter("BalancesTotalRows")));
			   
				ExceptionCode exceptionCodeTemp = new ExceptionCode();

				if(request.getParameter("isBalancesPagination") == null){
					exceptionCodeTemp.setErrorSevr("viewBalances");
					List<MgtDetailsVb> mgtDetailsList = genrateDetailsList(request, mgtHeadersVb);
					mgtHeadersVb.setMgtDetails(mgtDetailsList);					
				}
				List<List<MgtBalancesVb>> mgtBalancesList = genrateBalancesList(request, mgtHeadersVb);
				exceptionCodeTemp.setResponse(mgtBalancesList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
			   
				ExceptionCode exceptionCode = getMgtHeadersWb().getResultsForBalances(exceptionCodeTemp);
				session.setAttribute("SessionExceptionCode", exceptionCode);
				modelAndView.addObject("MgtBalancesRequest", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView saveMgtBalances(HttpServletRequest request,HttpServletResponse response)  {
		  ModelAndView modelAndView = null;
		  HttpSession session = request.getSession();
		  ExceptionCode exceptionCodeSession = null;
		  List<MgtDetailsVb> sessionMgtDetailsList = null;
		  MgtHeadersVb mgtHeadersVb = null;
		  try{
			   modelAndView = new ModelAndView("MgtBalances");
				if(session.getAttribute("SessionExceptionCode")!=null && request.getParameter("isBalancesPagination") != null){
						exceptionCodeSession= (ExceptionCode) session.getAttribute("SessionExceptionCode");
						mgtHeadersVb = (MgtHeadersVb)exceptionCodeSession.getOtherInfo();
						sessionMgtDetailsList = mgtHeadersVb.getMgtDetails();
					}else{
						mgtHeadersVb = new MgtHeadersVb();
						ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
						binder.bind(request);
					if(session.getAttribute("SessionDetailsList")!=null){
						sessionMgtDetailsList = (List<MgtDetailsVb>) session.getAttribute("SessionDetailsList");
					}
				}
				ExceptionCode exceptionCodeTemp = new ExceptionCode();
				List<List<MgtBalancesVb>> mgtBalancesList = genrateBalancesList(request, mgtHeadersVb);
				exceptionCodeTemp.setResponse(mgtBalancesList);
				exceptionCodeTemp.setRequest(sessionMgtDetailsList);
				exceptionCodeTemp.setOtherInfo(mgtHeadersVb);
				ExceptionCode exceptionCode = getMgtHeadersWb().saveBalances(exceptionCodeTemp);
				exceptionCode.setActionType("Modify");
				modelAndView.addObject("MgtBalancesExceptionCode", exceptionCode);
				return modelAndView;
		  	}catch (Exception e) {
		  		return modelAndView;
		  	}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			MgtHeadersVb mgtHeadersVb = new MgtHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, mgtHeadersVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMgtHeadersWb().reviewRecord(mgtHeadersVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewDetails(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			MgtDetailsVb mgtDetailsVb = new MgtDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtDetailsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMgtHeadersWb().reviewDetails(mgtDetailsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewBalances(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			MgtBalancesVb mgtBalancesVb = new MgtBalancesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtBalancesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMgtHeadersWb().reviewBalances(mgtBalancesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<MgtDetailsVb> genrateDetailsList(HttpServletRequest request, MgtHeadersVb vObjMain){
		List<MgtDetailsVb> list = new ArrayList<MgtDetailsVb>();
		MgtDetailsVb vObject;
		int recordCount = 0;
		if(request.getParameter("htxtDetails")!=null)
			recordCount = Integer.parseInt(request.getParameter("htxtDetails"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MgtDetailsVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setMgtReference(vObjMain.getMgtReference());
			
			if(request.getParameter("txtMaSequence"+i) != null)
				vObject.setMaSequence(request.getParameter("txtMaSequence"+i));
			
			if(request.getParameter("txtContractId"+i) != null)
				vObject.setContractId(request.getParameter("txtContractId"+i));
			
			if(request.getParameter("txtCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtCustomerId"+i));

			if(request.getParameter("txtVisionOuc"+i) != null)
				vObject.setVisionOuc(request.getParameter("txtVisionOuc"+i));
			
			if(request.getParameter("lstVisionSbu"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVisionSbu"+i)))
					vObject.setVisionSbu(request.getParameter("lstVisionSbu"+i));
			
			if(request.getParameter("txtMrlLine"+i) != null)
				vObject.setMrlLine(request.getParameter("txtMrlLine"+i));
			
			if(request.getParameter("txtProduct"+i) != null)
				vObject.setProduct(request.getParameter("txtProduct"+i));
			
			if(request.getParameter("txtMisCurrency"+i) != null)
				vObject.setMisCurrency(request.getParameter("txtMisCurrency"+i));

			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));

			if(request.getParameter("txtMaInputType"+i) != null)
				vObject.setMaInputType(request.getParameter("txtMaInputType"+i));

			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));

			if(request.getParameter("txtAccountOfficer"+i) != null)
				vObject.setAccountOfficer(request.getParameter("txtAccountOfficer"+i));

			if(request.getParameter("txtOffsetSequence"+i) != null)
				vObject.setOffsetSequence(request.getParameter("txtOffsetSequence"+i));

			if(request.getParameter("htxtDateLastModified"+i) != null)
				vObject.setDateLastModified(request.getParameter("htxtDateLastModified"+i));
			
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
	public List<List<MgtBalancesVb>> genrateBalancesList(HttpServletRequest request, MgtHeadersVb vObjMain){
		List<List<MgtBalancesVb>> mainList = new ArrayList<List<MgtBalancesVb>>();
		MgtBalancesVb mgtBalancesVb;
		int recordCount = 0;
		if(request.getParameter("txtBalancesCount")!=null)
			recordCount = Integer.parseInt(request.getParameter("txtBalancesCount"));
		for(int idx = 0; idx<recordCount; idx++){
			List<MgtBalancesVb> subList = new ArrayList<MgtBalancesVb>();
			for(int month = 0; month < 12; month++){
				mgtBalancesVb = new MgtBalancesVb();
				mgtBalancesVb.setYear(vObjMain.getYear());
				mgtBalancesVb.setMgtReference(vObjMain.getMgtReference());
				
				String index = (idx+""+(month+1));
				
				if(request.getParameter("txtMaSequenceBalances"+index) != null)
					mgtBalancesVb.setMaSequence(request.getParameter("txtMaSequenceBalances"+index));
				
				
				if(request.getParameter("txtEopAmount"+index) != null)
					mgtBalancesVb.setEopAmount(request.getParameter("txtEopAmount"+index));
	
				if(request.getParameter("txtAvgAmount"+index) != null)
					mgtBalancesVb.setAvgAmount(request.getParameter("txtAvgAmount"+index));

				if(request.getParameter("txtPlAmount"+index) != null)
					mgtBalancesVb.setPlAmount(request.getParameter("txtPlAmount"+index));

				if(request.getParameter("txtPoolAmount"+index) != null)
					mgtBalancesVb.setPoolAmount(request.getParameter("txtPoolAmount"+index));

				if(request.getParameter("txtTaxAmount"+index) != null)
					mgtBalancesVb.setTaxAmount(request.getParameter("txtTaxAmount"+index));

				if(request.getParameter("txtEopAmountLcy"+index) != null)
					mgtBalancesVb.setEopAmountLcy(request.getParameter("txtEopAmountLcy"+index));
	
				if(request.getParameter("txtAvgAmountLcy"+index) != null)
					mgtBalancesVb.setAvgAmountLcy(request.getParameter("txtAvgAmountLcy"+index));

				if(request.getParameter("txtPlAmountLcy"+index) != null)
					mgtBalancesVb.setPlAmountLcy(request.getParameter("txtPlAmountLcy"+index));

				if(request.getParameter("txtPoolAmountLcy"+index) != null)
					mgtBalancesVb.setPoolAmountLcy(request.getParameter("txtPoolAmountLcy"+index));

				if(request.getParameter("txtTaxAmountLcy"+index) != null)
					mgtBalancesVb.setTaxAmountLcy(request.getParameter("txtTaxAmountLcy"+index));
				
				if(request.getParameter("htxtDateCreatedBalances"+index) != null)
					mgtBalancesVb.setDateCreation(request.getParameter("htxtDateCreatedBalances"+index));
				
				if(request.getParameter("htxtDateLastModifiedBalances"+index) != null)
					mgtBalancesVb.setDateLastModified(request.getParameter("htxtDateLastModifiedBalances"+index));

				mgtBalancesVb.setMonth(""+(month+1));				

				if(request.getParameter("txtmkr"+index) != null)
					if(!"".equalsIgnoreCase(request.getParameter("txtmkr"+index)))
						mgtBalancesVb.setMaker(Long.parseLong(request.getParameter("txtmkr"+index)));
				subList.add(mgtBalancesVb);
			}
			mainList.add(subList);
		}
		return mainList;
	}
	
	
	
	public MgtHeadersWb getMgtHeadersWb() {
		return mgtHeadersWb;
	}
	public void setMgtHeadersWb(MgtHeadersWb mgtHeadersWb) {
		this.mgtHeadersWb = mgtHeadersWb;
	}
}