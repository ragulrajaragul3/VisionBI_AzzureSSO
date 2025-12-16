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
import com.vision.util.Constants;
import com.vision.vb.FrlMemoMappingsNewVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FrlMemoMappingsNewWb;

public class FrlMemoMappingsNewController extends MultiActionController{
private FrlMemoMappingsNewWb frlMemoMappingsNewWb;
	String owner;	
	List<FrlMemoMappingsNewVb> frlMemoMappingsList = new ArrayList<FrlMemoMappingsNewVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			frlMemoMappingsList = genrateList(request, frlMemoMappingsNewVb);
			exceptionCode.setOtherInfo(frlMemoMappingsNewVb);
			ExceptionCode exceptionCode1 = getFrlMemoMappingsNewWb().insertRecord(exceptionCode, frlMemoMappingsList);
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
		try{
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			frlMemoMappingsList = genrateList(request, frlMemoMappingsNewVb);
			exceptionCode.setOtherInfo(frlMemoMappingsNewVb);
			ExceptionCode exceptionCode1 = getFrlMemoMappingsNewWb().modifyRecord(exceptionCode, frlMemoMappingsList);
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
		try{
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			frlMemoMappingsList = genrateList(request, frlMemoMappingsNewVb);
			exceptionCode.setOtherInfo(frlMemoMappingsNewVb);
			ExceptionCode exceptionCode1 = getFrlMemoMappingsNewWb().deleteRecord(exceptionCode, frlMemoMappingsList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			frlMemoMappingsList = genrateList(request, frlMemoMappingsNewVb);
			ExceptionCode exceptionCode = getFrlMemoMappingsNewWb().bulkReject(frlMemoMappingsList, frlMemoMappingsNewVb);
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
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			frlMemoMappingsList = genrateList(request, frlMemoMappingsNewVb);
			ExceptionCode exceptionCode = getFrlMemoMappingsNewWb().bulkApprove(frlMemoMappingsList, frlMemoMappingsNewVb);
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
			modelAndView = new ModelAndView("FrlMemoMappingsNewPop1");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			List<FrlMemoMappingsNewVb> queryList = getFrlMemoMappingsNewWb().getQueryPopupResults(frlMemoMappingsNewVb);
			arrListLocal.add(getFrlMemoMappingsNewWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(24));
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
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				frlMemoMappingsNewVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					frlMemoMappingsNewVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				frlMemoMappingsNewVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getFrlMemoMappingsNewWb().getQueryResults(frlMemoMappingsNewVb);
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
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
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
			FrlMemoMappingsNewVb frlMemoMappingsNewVb=new FrlMemoMappingsNewVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsNewVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFrlMemoMappingsNewWb().reviewRecord(frlMemoMappingsNewVb);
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
			modelAndView = new ModelAndView("FrlMemoMappingsNew");
			ArrayList arrayList = getFrlMemoMappingsNewWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);			
			
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
			session.setAttribute("owner", getOwner());
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<FrlMemoMappingsNewVb> genrateList(HttpServletRequest request, FrlMemoMappingsNewVb vObjMain){
		List<FrlMemoMappingsNewVb> list = new ArrayList<FrlMemoMappingsNewVb>();
		FrlMemoMappingsNewVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FrlMemoMappingsNewVb();
			vObject.setFrlLine(vObjMain.getFrlLine());
			vObject.setBalType(vObjMain.getBalType());
			vObject.setMappingSequence(vObjMain.getMappingSequence());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstFrlMemoMapStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFrlMemoMapStatus"+i)))
					vObject.setFrlMemoMapStatus(Integer.parseInt(request.getParameter("lstFrlMemoMapStatus"+i)));

			if(request.getParameter("lstConditionOperation"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstConditionOperation"+i)))
					vObject.setConditionOperation(request.getParameter("lstConditionOperation"+i));

			
			if(request.getParameter("txtFilterSequence"+i) != null)
					vObject.setFilterSequence(request.getParameter("txtFilterSequence"+i));
			
			if(request.getParameter("txtMappingSequence"+i) != null)
				vObject.setMappingSequence(request.getParameter("txtMappingSequence"+i));
			
			if(request.getParameter("lstFilterTable"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFilterTable"+i)))
					vObject.setFilterTable(request.getParameter("lstFilterTable"+i));

			if(request.getParameter("txtFilterColumn"+i) != null)
				vObject.setFilterColumn(request.getParameter("txtFilterColumn"+i));

			if(request.getParameter("txtConditionValue1"+i) != null)
				vObject.setConditionValue1(request.getParameter("txtConditionValue1"+i));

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
		return list;
	}
	public FrlMemoMappingsNewWb getFrlMemoMappingsNewWb() {
		return frlMemoMappingsNewWb;
	}
	public void setFrlMemoMappingsNewWb(FrlMemoMappingsNewWb frlMemoMappingsNewWb) {
		this.frlMemoMappingsNewWb = frlMemoMappingsNewWb;
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	
	public ModelAndView addFtpTuning(HttpServletRequest request,HttpServletResponse response)  {
		  ModelAndView modelAndView = null;
		  ExceptionCode exceptionCode = new ExceptionCode();
		  try{
			   modelAndView = new ModelAndView("FRLSourceTuning");
			   FrlMemoMappingsNewVb ftpSourceConfigVb=new FrlMemoMappingsNewVb();
			   ServletRequestDataBinder binder = createBinder(request, ftpSourceConfigVb);
			   binder.bind(request);
			   ArrayList colTemp = (ArrayList)getFrlMemoMappingsNewWb().getFrlMemoMappingsNewDao().getQueryResultTuning(ftpSourceConfigVb);
			   if(colTemp != null && colTemp.size() > 0){
				   ftpSourceConfigVb = (FrlMemoMappingsNewVb)colTemp.get(0);
			   }
			   exceptionCode.setOtherInfo(ftpSourceConfigVb);
			   exceptionCode.setActionType("Query");
			   modelAndView.addObject("QueryResults", exceptionCode);
			   return modelAndView;
		  }catch (Exception e) {
			  e.printStackTrace();
			  return modelAndView;
		  }
	}
	public ModelAndView modifyFtpTuning(HttpServletRequest request,HttpServletResponse response)  {
		  ModelAndView modelAndView = null;
		  ExceptionCode exceptionCode = new ExceptionCode();
		  FrlMemoMappingsNewVb ftpSourceConfigVb=new FrlMemoMappingsNewVb();
		  try{
			   modelAndView = new ModelAndView("FRLSourceTuning");
			   ServletRequestDataBinder binder = createBinder(request, ftpSourceConfigVb);
			   binder.bind(request);
			   ftpSourceConfigVb.setVerificationRequired(false);
			   exceptionCode = getFrlMemoMappingsNewWb().modifyTuneRecord(ftpSourceConfigVb);
			   exceptionCode.setOtherInfo(ftpSourceConfigVb);
			   exceptionCode.setActionType("Save");
			   modelAndView.addObject("ExceptionCodeChild", exceptionCode);
			   return modelAndView;
		  }catch (Exception e) {
			  e.printStackTrace();
			  exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			  exceptionCode.setErrorMsg(e.getMessage());
			  exceptionCode.setOtherInfo(ftpSourceConfigVb);
			  exceptionCode.setActionType("Save");
			  modelAndView.addObject("ExceptionCodeChild", exceptionCode);
			  return modelAndView;
		  }
	}
}